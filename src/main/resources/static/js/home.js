/* ==========================================================================
   主页面逻辑
   - 我的：GET /user?userId=xx + GET /book，展示姓名 / ID / 账号 / 当前书籍
   - 切换书籍：PUT /book?userId=xx&bookId=xx
   - 下拉框为自定义组件（原生 select 在 Windows 下选项面板无法改样式）
   ========================================================================== */

(function () {
  'use strict';

  var state = {
    user: null,
    books: [],
    currentBookId: ''
  };

  var els = {
    nav: document.getElementById('sideNav'),
    logoutBtn: document.getElementById('logoutBtn'),
    pageTitle: document.getElementById('pageTitle'),
    pageSub: document.getElementById('pageSub'),
    topbarUser: document.getElementById('topbarUser'),
    topAvatar: document.getElementById('topAvatar'),
    topName: document.getElementById('topName'),

    profileAvatar: document.getElementById('profileAvatar'),
    profileName: document.getElementById('profileName'),
    profileAccount: document.getElementById('profileAccount'),
    metaId: document.getElementById('metaId'),
    metaUsername: document.getElementById('metaUsername'),
    metaName: document.getElementById('metaName'),

    dropdown: document.getElementById('bookDropdown'),
    trigger: document.getElementById('bookTrigger'),
    value: document.getElementById('bookValue'),
    menu: document.getElementById('bookMenu'),
    bookHint: document.getElementById('bookHint')
  };

  // 未登录直接回登录页
  if (!Api.getToken()) {
    location.replace('login.html');
    return;
  }

  /* ---------------------------------------------------------------- 视图切换 */

  els.nav.addEventListener('click', function (event) {
    var button = event.target.closest('.nav-item[data-view]');
    if (!button) return;
    switchView(button.dataset.view, button);
  });

  function switchView(view, button) {
    Array.prototype.forEach.call(document.querySelectorAll('.nav-item[data-view]'), function (item) {
      item.classList.toggle('is-active', item === button);
    });

    Array.prototype.forEach.call(document.querySelectorAll('.view'), function (section) {
      section.hidden = section.id !== 'view-' + view;
    });

    els.pageTitle.textContent = button.dataset.title;
    els.pageSub.textContent = button.dataset.sub;

    closeMenu();

    if (view === 'profile') {
      loadProfile();
    }
  }

  /* -------------------------------------------------------------- 数据加载 */

  function resolveUserId() {
    var payload = Api.decodePayload(Api.getToken()) || {};
    var cached = Api.getUser() || {};
    if (payload.userId !== undefined && payload.userId !== null) return payload.userId;
    return cached.userId;
  }

  function setProfileLoading() {
    els.profileName.textContent = '加载中…';
    els.profileAccount.textContent = '正在读取账号信息';
    els.metaId.textContent = '—';
    els.metaUsername.textContent = '—';
    els.metaName.textContent = '—';

    els.trigger.disabled = true;
    setTriggerText('加载中…', true);
    els.menu.innerHTML = '';
    setHint('—');
  }

  async function loadProfile() {
    var userId = resolveUserId();
    if (userId === undefined || userId === null || userId === '') {
      Api.clearAuth();
      location.replace('login.html');
      return;
    }

    setProfileLoading();
    try {
      var results = await Promise.all([
        Api.request('/user', { params: { userId: userId } }),
        Api.request('/book')
      ]);
      renderUser(results[0]);
      renderBooks(results[1] || []);
    } catch (err) {
      var message = err.message || '加载失败';
      if (message.indexOf('令牌') !== -1) {
        Api.clearAuth();
        location.replace('login.html');
        return;
      }
      els.profileName.textContent = '加载失败';
      els.profileAccount.textContent = message;
      els.trigger.disabled = true;
      setTriggerText('加载失败', true);
      els.menu.innerHTML = '';
      setHint(message, 'error');
      Api.toast(message, true);
    }
  }

  function renderUser(user) {
    if (!user) {
      els.profileName.textContent = '未找到用户信息';
      els.profileAccount.textContent = '请检查 /user 接口返回';
      return;
    }

    state.user = user;
    var displayName = user.name || user.username || '未命名用户';
    var initial = String(displayName).trim().charAt(0).toUpperCase() || 'W';

    els.profileAvatar.textContent = initial;
    els.profileName.textContent = displayName;
    els.profileAccount.textContent = '@' + (user.username || '—');
    els.metaId.textContent = user.userId !== undefined && user.userId !== null ? user.userId : '—';
    els.metaUsername.textContent = user.username || '—';
    els.metaName.textContent = user.name || '—';

    els.topbarUser.hidden = false;
    els.topAvatar.textContent = initial;
    els.topName.textContent = displayName;
  }

  function renderBooks(books) {
    state.books = books;
    els.menu.innerHTML = '';

    if (!books.length) {
      setTriggerText('暂无单词书', true);
      els.trigger.disabled = true;
      setHint('系统中还没有单词书数据', 'error');
      return;
    }

    books.forEach(function (book) {
      els.menu.appendChild(buildOption(book));
    });

    var matched = matchCurrentBook(books, state.user);

    if (matched) {
      state.currentBookId = String(matched.bookId);
      markSelected(state.currentBookId);
      setTriggerText(matched.bookName, false);
      setHint('当前使用：' + matched.bookName, 'ok');
    } else {
      state.currentBookId = '';
      setTriggerText('请选择单词书', true);
      setHint('还没有选择单词书，选一本开始学习吧');
    }

    els.trigger.disabled = false;
  }

  /** user.target 可能是 bookId（数字）也可能是书名（字符串），两种都兼容 */
  function matchCurrentBook(books, user) {
    if (!user) return null;
    var target = user.target;
    if (target === undefined || target === null || target === '') return null;

    for (var i = 0; i < books.length; i++) {
      if (String(books[i].bookId) === String(target)) return books[i];
      if (books[i].bookName === target) return books[i];
    }
    return null;
  }

  /* ------------------------------------------------------------ 自定义下拉框 */

  function buildOption(book) {
    var option = document.createElement('button');
    option.type = 'button';
    option.className = 'dropdown-option';
    option.setAttribute('role', 'option');
    option.setAttribute('aria-selected', 'false');
    option.dataset.value = String(book.bookId);

    var name = document.createElement('span');
    name.className = 'option-name';
    name.textContent = book.bookName;
    option.appendChild(name);

    if (book.target) {
      var tag = document.createElement('span');
      tag.className = 'option-tag';
      tag.textContent = book.target;
      option.appendChild(tag);
    }

    var check = document.createElement('span');
    check.className = 'option-check';
    check.innerHTML =
      '<svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor"' +
      ' stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><path d="m5 12.5 4.5 4.5L19 7"/></svg>';
    option.appendChild(check);

    option.addEventListener('click', function () {
      chooseBook(book);
    });

    return option;
  }

  function getOptions() {
    return Array.prototype.slice.call(els.menu.querySelectorAll('.dropdown-option'));
  }

  function markSelected(bookId) {
    getOptions().forEach(function (option) {
      var selected = option.dataset.value === String(bookId);
      option.classList.toggle('is-selected', selected);
      option.setAttribute('aria-selected', selected ? 'true' : 'false');
    });
  }

  function setTriggerText(text, isPlaceholder) {
    els.value.textContent = text;
    els.value.classList.toggle('is-placeholder', !!isPlaceholder);
  }

  function openMenu() {
    if (els.trigger.disabled || !state.books.length) return;
    els.dropdown.classList.add('is-open');
    els.trigger.setAttribute('aria-expanded', 'true');

    var target = els.menu.querySelector('.dropdown-option.is-selected') || getOptions()[0];
    if (target) {
      target.focus({ preventScroll: true });
      target.scrollIntoView({ block: 'nearest' });
    }
  }

  function closeMenu() {
    if (!els.dropdown.classList.contains('is-open')) return;
    els.dropdown.classList.remove('is-open');
    els.trigger.setAttribute('aria-expanded', 'false');
  }

  els.trigger.addEventListener('click', function () {
    if (els.dropdown.classList.contains('is-open')) {
      closeMenu();
    } else {
      openMenu();
    }
  });

  els.trigger.addEventListener('keydown', function (event) {
    if (event.key === 'ArrowDown' || event.key === 'ArrowUp' || event.key === 'Enter' || event.key === ' ') {
      event.preventDefault();
      openMenu();
    }
  });

  els.menu.addEventListener('keydown', function (event) {
    var options = getOptions();
    var index = options.indexOf(document.activeElement);

    if (event.key === 'ArrowDown') {
      event.preventDefault();
      options[Math.min(index + 1, options.length - 1)].focus();
    } else if (event.key === 'ArrowUp') {
      event.preventDefault();
      options[Math.max(index - 1, 0)].focus();
    } else if (event.key === 'Home') {
      event.preventDefault();
      options[0].focus();
    } else if (event.key === 'End') {
      event.preventDefault();
      options[options.length - 1].focus();
    } else if (event.key === 'Escape') {
      event.preventDefault();
      closeMenu();
      els.trigger.focus();
    } else if (event.key === 'Tab') {
      closeMenu();
    }
  });

  document.addEventListener('click', function (event) {
    if (!els.dropdown.contains(event.target)) {
      closeMenu();
    }
  });

  /* ------------------------------------------------------------ 切换当前书籍 */

  async function chooseBook(book) {
    var bookId = String(book.bookId);
    closeMenu();

    if (bookId === state.currentBookId) return;

    els.trigger.disabled = true;
    setHint('正在保存…');

    try {
      await Api.request('/book', {
        method: 'PUT',
        params: { userId: resolveUserId(), bookId: bookId }
      });

      state.currentBookId = bookId;
      if (state.user) state.user.target = Number(bookId);

      markSelected(bookId);
      setTriggerText(book.bookName, false);
      setHint('已切换为：' + book.bookName, 'ok');
      Api.toast('已切换当前书籍：' + book.bookName);
    } catch (err) {
      setHint('保存失败：' + err.message, 'error');
      Api.toast(err.message, true);
    } finally {
      els.trigger.disabled = false;
      els.trigger.focus();
    }
  }

  els.logoutBtn.addEventListener('click', function () {
    Api.clearAuth();
    location.replace('login.html');
  });

  function setHint(text, type) {
    els.bookHint.textContent = text;
    els.bookHint.className = 'hint' + (type ? ' is-' + type : '');
  }

  /* ------------------------------------------------------------------ 启动 */

  loadProfile();
})();

/* ==========================================================================
   登录页逻辑
   请求：GET /login?username=xxx&password=xxx
   成功：data 是 token 字符串（后端 Result.success(token)）
   ========================================================================== */

(function () {
  'use strict';

  var form = document.getElementById('loginForm');
  var usernameInput = document.getElementById('username');
  var passwordInput = document.getElementById('password');
  var loginBtn = document.getElementById('loginBtn');
  var registerBtn = document.getElementById('registerBtn');
  var errorBox = document.getElementById('formError');

  function showError(message) {
    errorBox.textContent = message;
    errorBox.hidden = false;
  }

  function hideError() {
    errorBox.hidden = true;
    errorBox.textContent = '';
  }

  function setLoading(loading) {
    loginBtn.disabled = loading;
    loginBtn.textContent = loading ? '登录中…' : '登录';
  }

  form.addEventListener('submit', async function (event) {
    event.preventDefault();
    hideError();

    var username = usernameInput.value.trim();
    var password = passwordInput.value;

    if (!username) { showError('请输入账号'); usernameInput.focus(); return; }
    if (!password) { showError('请输入密码'); passwordInput.focus(); return; }

    setLoading(true);
    try {
      var data = await Api.request('/login', {
        method: 'GET',
        params: { username: username, password: password },
        auth: false
      });

      var token = typeof data === 'string' ? data : (data && data.token);
      if (!token) throw new Error('服务端未返回 token');

      Api.setToken(token);

      // token 里带了 userId / username，解出来存一份，主页面直接用
      var payload = Api.decodePayload(token) || {};
      Api.setUser({
        userId: payload.userId !== undefined ? payload.userId : null,
        username: payload.username || username
      });

      location.replace('home.html');
    } catch (err) {
      showError(err.message || '登录失败，请稍后重试');
      setLoading(false);
    }
  });

  // 注册按钮：功能暂未开放，只给提示，不绑定接口
  registerBtn.addEventListener('click', function () {
    Api.toast('注册功能正在开发中，敬请期待');
  });

  // 登录页不留旧凭证，避免带着过期 token 进主页面
  Api.clearAuth();
  usernameInput.focus();
})();

-- ============================================================
-- word-mark 初始词库数据
-- 2 本书 × 50 词，共 100 条单词记录
-- 执行前提：book、word 表已建好（当前均为空表，可安全指定 book_id）
-- ============================================================

USE word_mark;

-- ------------------------------------------------------------
-- 1. 两本书
-- book.target 存的是「适用考试 / 目标人群」
-- ------------------------------------------------------------
INSERT INTO book (book_id, book_name, book_info, target) VALUES
(1, '高中必备50词', '高中英语高频核心词汇，覆盖高考阅读、完形与写作的常考词义', '高考'),
(2, '期末必备50词', '大学英语期末复习核心词汇，侧重四六级过渡阶段的学术与议论文用词', '大学期末');


-- ------------------------------------------------------------
-- 2.《高中必备50词》
-- ------------------------------------------------------------
INSERT INTO word (word, chinese, book_id) VALUES
('abandon',     '放弃；抛弃', 1),
('absorb',      '吸收；吸引', 1),
('accompany',   '陪伴；伴随', 1),
('achieve',     '实现；达到', 1),
('admire',      '钦佩；欣赏', 1),
('advantage',   '优势；有利条件', 1),
('advocate',    '提倡；拥护', 1),
('affect',      '影响', 1),
('ambitious',   '有雄心的；野心勃勃的', 1),
('analyze',     '分析', 1),
('ancient',     '古代的；古老的', 1),
('announce',    '宣布；通告', 1),
('anxious',     '焦虑的；渴望的', 1),
('appreciate',  '感激；欣赏', 1),
('approach',    '接近；方法', 1),
('appropriate', '恰当的；合适的', 1),
('argue',       '争论；主张', 1),
('assume',      '假设；认为', 1),
('attitude',    '态度；看法', 1),
('available',   '可获得的；可用的', 1),
('aware',       '意识到的；知道的', 1),
('balance',     '平衡；使平衡', 1),
('benefit',     '益处；受益', 1),
('brief',       '简短的；简要的', 1),
('capable',     '有能力的；能干的', 1),
('cautious',    '谨慎的；小心的', 1),
('challenge',   '挑战；质疑', 1),
('circumstance','情况；环境；境遇', 1),
('combine',     '结合；联合', 1),
('comment',     '评论；意见', 1),
('communicate', '交流；传达', 1),
('compare',     '比较；对照', 1),
('compete',     '竞争；比赛', 1),
('complex',     '复杂的；综合体', 1),
('concentrate', '集中（注意力）；专注', 1),
('conclude',    '得出结论；推断', 1),
('confident',   '自信的；确信的', 1),
('confirm',     '确认；证实', 1),
('conflict',    '冲突；矛盾', 1),
('consider',    '考虑；认为', 1),
('constant',    '持续的；不变的', 1),
('contain',     '包含；容纳', 1),
('contribute',  '贡献；促成', 1),
('convince',    '使信服；说服', 1),
('cooperate',   '合作；配合', 1),
('curious',     '好奇的；求知欲强的', 1),
('decline',     '下降；拒绝', 1),
('define',      '定义；界定', 1),
('demand',      '要求；需求', 1),
('determine',   '决定；确定', 1);


-- ------------------------------------------------------------
-- 3.《期末必备50词》
-- ------------------------------------------------------------
INSERT INTO word (word, chinese, book_id) VALUES
('abolish',       '废除；取消', 2),
('accumulate',    '积累；积聚', 2),
('adequate',      '充足的；适当的', 2),
('adjust',        '调整；适应', 2),
('administration','管理；行政', 2),
('adopt',         '采用；收养', 2),
('alternative',   '可替代的；替代方案', 2),
('annual',        '每年的；年度的', 2),
('anxiety',       '焦虑；忧虑', 2),
('apparent',      '明显的；表面上的', 2),
('apply',         '申请；应用', 2),
('assess',        '评估；评定', 2),
('assist',        '协助；帮助', 2),
('attribute',     '归因于；属性', 2),
('authority',     '权威；当局', 2),
('budget',        '预算', 2),
('capacity',      '容量；能力', 2),
('category',      '类别；范畴', 2),
('civil',         '公民的；民用的', 2),
('commit',        '承诺；犯（错误、罪行）', 2),
('compensate',    '补偿；弥补', 2),
('comprehensive', '综合的；全面的', 2),
('compromise',    '妥协；折中', 2),
('conscious',     '有意识的；神志清醒的', 2),
('consequence',   '后果；结果', 2),
('conservative',  '保守的；保守派', 2),
('considerable',  '相当大的；可观的', 2),
('consist',       '组成；在于', 2),
('constitute',    '构成；组成', 2),
('consume',       '消耗；消费', 2),
('contemporary',  '当代的；同时代的', 2),
('context',       '语境；背景', 2),
('contract',      '合同；收缩', 2),
('contrast',      '对比；反差', 2),
('controversy',   '争议；争论', 2),
('convert',       '转换；改变（信仰）', 2),
('critical',      '关键的；批判性的', 2),
('currency',      '货币；通货', 2),
('demonstrate',   '证明；演示', 2),
('derive',        '源自；取得', 2),
('distinguish',   '区分；辨别', 2),
('distribute',    '分配；分发', 2),
('domestic',      '国内的；家庭的', 2),
('dominate',      '支配；主导', 2),
('efficient',     '高效的；有效率的', 2),
('eliminate',     '消除；淘汰', 2),
('emerge',        '出现；浮现', 2),
('emphasize',     '强调；重视', 2),
('enable',        '使能够；使可行', 2),
('encounter',     '遭遇；偶遇', 2);


-- ------------------------------------------------------------
-- 校验（可选执行）
-- ------------------------------------------------------------
-- SELECT b.book_id, b.book_name, COUNT(w.word_id) AS word_count
-- FROM book b LEFT JOIN word w ON w.book_id = b.book_id
-- GROUP BY b.book_id, b.book_name;
-- 期望结果：1 → 50，2 → 50

-- ============================================================================
-- word-mark 课堂演示用小词库：1 本词汇书 + 15 个单词
--
-- 目的：把“可抽词的数量”压到 15 个，使背单词页面的抽词结果可预期，
--       便于演示「点不记得 → 遗忘次数 +1」与掌握状态的变化。
--
-- 说明：
--   1. book_id = 6，word_id = 801~815，接在现有数据之后，不覆盖任何已有记录。
--   2. 全部使用 INSERT IGNORE，可重复执行；重复执行不会产生重复数据。
--   3. 这 15 个单词在现有 600 词中均不存在（已查重）。
--   4. 15 个词都是日常高频词，演示时观众能立即判断“记得 / 不记得”。
-- ============================================================================

SET NAMES utf8mb4;

-- ---------------------------------------------------------------- 词汇书
INSERT IGNORE INTO book (book_id, book_name, book_info, target)
VALUES (6, '演示词库15词',
        '课堂演示专用小词库，固定 15 个日常单词，词量可控，便于演示记忆状态与遗忘次数的变化',
        '课堂演示');

-- ---------------------------------------------------------------- 单词
INSERT IGNORE INTO word (word_id, word, chinese, book_id) VALUES
(801, 'apple',    '苹果',        6),
(802, 'banana',   '香蕉',        6),
(803, 'coffee',   '咖啡',        6),
(804, 'garden',   '花园',        6),
(805, 'library',  '图书馆',      6),
(806, 'pencil',   '铅笔',        6),
(807, 'window',   '窗户',        6),
(808, 'bridge',   '桥',          6),
(809, 'market',   '市场；集市',   6),
(810, 'doctor',   '医生',        6),
(811, 'winter',   '冬天；冬季',   6),
(812, 'morning',  '早晨；上午',   6),
(813, 'dinner',   '晚餐；正餐',   6),
(814, 'bicycle',  '自行车',      6),
(815, 'umbrella', '雨伞',        6);

-- ---------------------------------------------------------------- 校验
-- 期望：1 行、15 行
SELECT b.book_id, b.book_name, b.target, COUNT(w.word_id) AS word_count
FROM book b
LEFT JOIN word w ON w.book_id = b.book_id
WHERE b.book_id = 6
GROUP BY b.book_id, b.book_name, b.target;

-- 演示前把某人的这本书记录清空，使其回到“15 个全部未学”（把 1 换成对应的 user_id）：
--   DELETE uw FROM user_word uw JOIN word w ON uw.word_id = w.word_id
--   WHERE w.book_id = 6 AND uw.user_id = 1;

-- 需要清掉这本演示书时，按此顺序执行（先删子表 user_word，再删 word，最后删 book）：
--   DELETE uw FROM user_word uw JOIN word w ON uw.word_id = w.word_id WHERE w.book_id = 6;
--   DELETE FROM word WHERE book_id = 6;
--   DELETE FROM book WHERE book_id = 6;

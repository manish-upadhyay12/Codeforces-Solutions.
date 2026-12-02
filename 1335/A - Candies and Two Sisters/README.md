<h2><a href="https://codeforces.com/contest/1335/problem/A" target="_blank" rel="noopener noreferrer">1335A — Candies and Two Sisters</a></h2>

| | |
|---|---|
| **Difficulty** | 800 |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 1335A](https://codeforces.com/contest/1335/problem/A) |

## Topics
`math`

---

## Problem Statement

<div class="header"><div class="title">A. Конфеты и две сестры</div><div class="time-limit"><div class="property-title">ограничение по времени на тест</div>1 секунда</div><div class="memory-limit"><div class="property-title">ограничение по памяти на тест</div>256 мегабайт</div><div class="input-file input-standard"><div class="property-title">ввод</div>стандартный ввод</div><div class="output-file output-standard"><div class="property-title">вывод</div>стандартный вывод</div></div><div><p>В задаче речь пойдет о двух сёстрах — Алисе и Бетти. У вас есть $$$n$$$ конфет. Вам хочется распределить все эти $$$n$$$ конфет между сёстрами так, что:</p><ul> <li> Алиса получит $$$a$$$ ($$$a  \gt  0$$$) конфет; </li><li> Бетти получит $$$b$$$ ($$$b  \gt  0$$$) конфет; </li><li> каждая сестра получит некоторое <span class="tex-font-style-bf">целое</span> количество конфет; </li><li> Алиса получит больше конфет, чем Бетти (то есть $$$a  \gt  b$$$); </li><li> все конфеты будут отданы одной из двух сестёр (то есть $$$a+b=n$$$). </li></ul><p>Ваша задача — посчитать количество способов распределить $$$n$$$ конфет между девочками так, как описано выше. Учтите, что конфеты неразличимы между собой.</p><p>Формально, найдите количество способов представить $$$n$$$ как сумму $$$n=a+b$$$, где $$$a$$$ и $$$b$$$ — положительные целые числа и $$$a \gt b$$$.</p><p>Вам нужно ответить на $$$t$$$ независимых наборов тестовых данных.</p></div><div class="input-specification"><div class="section-title">Входные данные</div><p>Первая строка теста содержит одно целое число $$$t$$$ ($$$1 \le t \le 10^4$$$) — количество наборов тестовых данных. Затем следуют $$$t$$$ наборов тестовых данных.</p><p>Единственная строка набора содержит одно целое число $$$n$$$ ($$$1 \le n \le 2 \cdot 10^9$$$) — количество конфет, которое у вас есть.</p></div><div class="output-specification"><div class="section-title">Выходные данные</div><p>Для каждого набора тестовых данных выведите ответ на него — количество способов распределить ровно $$$n$$$ конфет между девочками так, как описано в условии задачи. Если не существует способа, удовлетворяющего всем условиям, выведите $$$0$$$.</p></div><div class="sample-tests"><div class="section-title">Пример</div><div class="sample-test"><div class="input"><div class="title">Входные данные<div title="Скопировать" data-clipboard-target="#id00758871355717711" id="id005644197558348295" class="input-output-copier">Скопировать</div></div><pre id="id00758871355717711">6
7
1
2
3
2000000000
763243547
</pre></div><div class="output"><div class="title">Выходные данные<div title="Скопировать" data-clipboard-target="#id00632348371616544" id="id00990607762397176" class="input-output-copier">Скопировать</div></div><pre id="id00632348371616544">3
0
0
1
999999999
381621773
</pre></div></div></div><div class="note"><div class="section-title">Примечание</div><p>Для первого набора тестовых данных возможные $$$3$$$ способа распределения конфет — это:</p><ul> <li> $$$a=6$$$, $$$b=1$$$; </li><li> $$$a=5$$$, $$$b=2$$$; </li><li> $$$a=4$$$, $$$b=3$$$. </li></ul></div>
<h2><a href="https://codeforces.com/contest/1328/problem/A" target="_blank" rel="noopener noreferrer">1328A — Divisibility Problem</a></h2>

| | |
|---|---|
| **Difficulty** | 800 |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 1328A](https://codeforces.com/contest/1328/problem/A) |

## Topics
`math`

---

## Problem Statement

<div class="header"><div class="title">A. Задача о делимости</div><div class="time-limit"><div class="property-title">ограничение по времени на тест</div>1 секунда</div><div class="memory-limit"><div class="property-title">ограничение по памяти на тест</div>256 мегабайт</div><div class="input-file input-standard"><div class="property-title">ввод</div>стандартный ввод</div><div class="output-file output-standard"><div class="property-title">вывод</div>стандартный вывод</div></div><div><p>Вам даны два целых положительных числа $$$a$$$ и $$$b$$$. За один ход вы можете увеличить $$$a$$$ на $$$1$$$ (заменить $$$a$$$ на $$$a+1$$$). Ваша задача — найти минимальное количество ходов, которое необходимо сделать, чтобы получить значение $$$a$$$, которое делится на $$$b$$$ без остатка. Возможно, вам придётся сделать $$$0$$$ ходов, так как $$$a$$$ уже делится на $$$b$$$.</p><p>Вам нужно ответить на $$$t$$$ независимых наборов входных данных.</p></div><div class="input-specification"><div class="section-title">Входные данные</div><p>Первая строка теста содержит одно целое число $$$t$$$ ($$$1 \le t \le 10^4$$$) — количество наборов входных данных. Затем следуют $$$t$$$ наборов входных данных. Единственная строка каждого набора содержит два целых числа $$$a$$$ и $$$b$$$ ($$$1 \le a, b \le 10^9$$$).</p></div><div class="output-specification"><div class="section-title">Выходные данные</div><p>Для каждого набора входных данных выведите ответ — минимальное количество ходов, которое нужно сделать, чтобы получить значение $$$a$$$, которое без остатка делилось бы на $$$b$$$.</p></div><div class="sample-tests"><div class="section-title">Пример</div><div class="sample-test"><div class="input"><div class="title">Входные данные<div title="Скопировать" data-clipboard-target="#id005740110455919607" id="id0030595637330814474" class="input-output-copier">Скопировать</div></div><pre id="id005740110455919607">5
10 4
13 9
100 13
123 456
92 46
</pre></div><div class="output"><div class="title">Выходные данные<div title="Скопировать" data-clipboard-target="#id0008281407769693283" id="id00006627716782685478" class="input-output-copier">Скопировать</div></div><pre id="id0008281407769693283">2
5
4
333
0
</pre></div></div></div>
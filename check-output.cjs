const assert = require("node:assert/strict");
const { execFileSync } = require("node:child_process");

const expected = [
  "Набор стикеров | подытог: 1000 | доставка: 0 | срочность: 0 | итого: 1000",
  "Футболка | подытог: 2400 | доставка: 300 | срочность: 500 | итого: 3200",
  "Ошибка заказа «Значок»: количество должно быть целым числом больше 0",
  "Ошибка заказа «Плакат»: цена должна быть неотрицательным конечным числом",
];

const output = execFileSync(process.execPath, ["index.js"], { encoding: "utf8" });
assert.equal(output.replace(/\r\n/g, "\n"), expected.join("\n") + "\n");
console.log("All 4 order scenarios passed.");

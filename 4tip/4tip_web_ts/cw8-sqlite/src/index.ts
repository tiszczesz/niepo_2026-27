import {
  deleteUser,
  getUserById,
  getUsers,
  openDb,
  type User,
} from "./SqliteRepo.js";
import * as readline from "node:readline/promises";

using rl = readline.createInterface({
  input: process.stdin,
  output: process.stdout,
});

const db = openDb();
// console.log(db);
const users: User[] = getUsers(db);
console.log(users);
const id = parseInt(await rl.question("Podaj id: "));
const user = getUserById(db, id);

console.log(user ? user : "Brak użytkownika");
const toDeleteId = parseInt(
  await rl.question("Podaj id do usunięcia: (-1) koniec"),
);
if (id !== -1) {
  deleteUser(db, toDeleteId);
  console.log("usunięto usera o id: " + toDeleteId);
}
// rl.close();
db.close();

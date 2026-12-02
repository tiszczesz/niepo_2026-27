import Database from "better-sqlite3";

export interface User {
  id: number;
  email: string;
  description: string;
  date: string;
}

export const openDb = (): Database.Database => {
  const db = new Database("app.db", { verbose: console.log });
  return db;
};


export const getUsers = (db:Database.Database):User[] => {
    const stmt = db.prepare("SELECT * FROM Users");
    const users = stmt.all() as User[];
    return users;
}

export const getUserById = (db:Database.Database,id:number)
      :User | undefined =>{
    const stmt = db.prepare("SELECT * FROM Users WHERE id = ?");
    const user = stmt.get(id) as User | undefined
    return user;
}
export const deleteUser = (db:Database.Database,id:number) =>{
  const stmt = db.prepare("DELETE FROM Users WHERE id = ?");
  stmt.run(id);
}

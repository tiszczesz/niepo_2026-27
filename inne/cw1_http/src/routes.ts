import type { IncomingMessage,ServerResponse } from "http";
import fs from "fs";

async function sendBooks(res: ServerResponse): Promise<void> {
    let data: string;
    try {
        data = await fs.promises.readFile(new URL("../books.json", import.meta.url), "utf8");
        JSON.parse(data);
    } catch (error) {
        console.error("Could not read books.json:", error);
        res.statusCode = 500;
        res.setHeader("Content-Type", "text/plain");
        res.end("Could not load books\n");
        return;
    }

    res.statusCode = 200;
    res.setHeader("Content-Type", "application/json");
    res.end(data);
}

export const handleRoutes = (req: IncomingMessage, res: ServerResponse) => {
    if (req.url === "/") {
        res.statusCode = 200;
        res.setHeader("Content-Type", "text/plain");
        return res.end("Hello, World!\n");
        
    } else if (req.url === "/about") {
        res.statusCode = 200;
        res.setHeader("Content-Type", "text/plain");
        return res.end("About Page\n");
    } else if (req.url === "/books") {
        return sendBooks(res);
    }
};
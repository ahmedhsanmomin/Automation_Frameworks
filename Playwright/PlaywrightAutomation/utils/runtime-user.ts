import fs from "node:fs";
import path from "node:path";
import { fileURLToPath } from "node:url";

import type { RuntimeUser } from "../types/user.types.js";

const dirname = path.dirname(fileURLToPath(import.meta.url));
const runtimeUserFilePath = path.resolve(dirname, "..", "test-data", "runtime-user.json");

export function saveRuntimeUser(user: RuntimeUser): void {
  fs.writeFileSync(runtimeUserFilePath, JSON.stringify(user, null, 2));
}

export function getRuntimeUser(): RuntimeUser | null {
  if (!fs.existsSync(runtimeUserFilePath)) {
    return null;
  }

  return JSON.parse(fs.readFileSync(runtimeUserFilePath, "utf-8")) as RuntimeUser;
}

export function deleteRuntimeUser(): void {
  if (fs.existsSync(runtimeUserFilePath)) {
    fs.unlinkSync(runtimeUserFilePath);
  }
}

export function createRuntimeUser(name: string, password: string): RuntimeUser {
  return {
    name,
    email: `${name.toLowerCase()}.${Date.now()}@yopmail.com`,
    password,
  };
}

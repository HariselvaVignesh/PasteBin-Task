# Pastebin-Lite

A small **Pastebin-like web application** built with **Spring Boot**, where users can create and share text pastes via a link. Pastes can optionally expire based on **time (TTL)** or **view count**.

---

## Features

- Create a paste with arbitrary text.
- Optional constraints:
  - Time-based expiry (`ttl_seconds`)
  - View-count limit (`max_views`)
- Fetch a paste via API (`/api/pastes/:id`) or view as HTML (`/p/:id`)
- Safe HTML rendering to prevent XSS.
- Deterministic expiry testing (`TEST_MODE=1` with `x-test-now-ms` header).

---

## REST API

### Health Check

# 🌤️ Weather API (Spring Boot + Redis)

A Spring Boot REST API that fetches real-time weather data from the **Visual Crossing Weather API** and caches responses in **Redis** to reduce latency and external API calls.

Built to demonstrate backend fundamentals: REST APIs, caching, external integrations, and environment-based configuration.

---

## 🚀 Features

* Fetch weather data by city name
* Redis caching with 12-hour TTL
* Cache hit/miss handling
* Secure API key management (no secrets in repo)
* Clean controller/service architecture

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Redis
* Visual Crossing Weather API
* Maven

---

## 📡 Endpoint

```
GET /api/weather?city=Boston
```

Returns weather data from Visual Crossing (cached after first request).

---

## ⚡ Caching Logic

* City names normalized to lowercase
* **Cache hit** → return Redis data
* **Cache miss** → call external API and cache result for 12 hours

---

## 🔐 API Key Setup

This repository does **not** include an API key.

### macOS / Linux

```
export WEATHER_API_KEY=your_api_key_here
```

### Windows (PowerShell)

```
setx WEATHER_API_KEY "your_api_key_here"
```

`application.properties`:

```
weather.api.key=${WEATHER_API_KEY}
```

---

## ▶️ Run Locally

### Requirements

* Java 17+
* Redis (localhost:6379)
* Maven

### Start Redis (Docker)

```
docker run -p 6379:6379 redis
```

### Start App

```
mvn spring-boot:run
```



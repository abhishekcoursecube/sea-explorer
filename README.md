# Sea Explorer API

Sea Explorer is a RESTful API to navigate a probe on a grid representing the ocean floor. The probe tracks its position, direction, and visited points.

---

## Table of Contents
1. [Base URL](#base-url)
2. [Endpoints](#endpoints)
3. [Data Models](#data-models)
4. [Example Requests](#example-requests)
5. [Notes](#notes)

---

## Base URL

http://localhost:8080/probe


---

## Endpoints

| Endpoint          | Method | Description                                | Request Body                                   | Response Body                                  |
|------------------|--------|--------------------------------------------|-----------------------------------------------|-----------------------------------------------|
| `/init`           | POST   | Initialize the probe                        | `InitRequest`                                 | `ProbeStatus`                                  |
| `/commands`       | POST   | Execute movement commands (`M`, `L`, `R`)  | `CommandRequest`                              | `ProbeStatus`                                  |
| `/status`         | GET    | Get current status of the probe             | None                                          | `ProbeStatus`                                  |
| `/visited`        | GET    | Get all visited points                       | None                                          | List of `Point`                                |

---

## Data Models

### `Point`
Represents a grid coordinate.
```json
{
  "x": 1,
  "y": 2
}

```

### ProbeStatus

Represents the probe's current state.
```agsl

{
"position": {"x": 1, "y": 2},
"direction": "NORTH",
"visited": [{"x": 1, "y": 2}]
}

```

### InitRequest

```agsl

{
  "gridWidth": 10,
  "gridHeight": 10,
  "obstacles": [
    { "x": 2, "y": 3 },
    { "x": 5, "y": 5 },
    { "x": 7, "y": 2 }
  ],
  "start": { "x": 0, "y": 0 },
  "direction": "NORTH"
}


```

### CommandRequest

```agsl

{
  "commands": "F"
}

```

### Example Request

```agsl

curl -X POST http://localhost:8080/probe/init \
-H "Content-Type: application/json" \
-d '{
  "gridWidth": 10,
  "gridHeight": 10,
  "obstacles": [
    { "x": 2, "y": 3 },
    { "x": 5, "y": 5 },
    { "x": 7, "y": 2 }
  ],
  "start": { "x": 0, "y": 0 },
  "direction": "NORTH"
}'


```

### Send Commands

```agsl

curl -X POST http://localhost:8080/probe/commands \
-H "Content-Type: application/json" \
-d '{"commands":"F"}'

```

### Visited Nodes

```agsl
curl -X GET http://localhost:8080/probe/visited

```

### PROBE COMMANDS 

```agsl

# Probe Commands

| Command | Action        | Description                                                                   | Example                                 |
| ------- | ------------- | ----------------------------------------------------------------------------- | --------------------------------------- |
| `F`     | Move Forward  | Moves the probe **one unit forward** in the direction it is currently facing. | Facing NORTH at `(2,3)` → `F` → `(2,4)` |
| `B`     | Move Backward | Moves the probe **one unit backward** opposite to its current direction.      | Facing EAST at `(2,3)` → `B` → `(1,3)`  |
| `L`     | Turn Left     | Rotates the probe **90° counterclockwise**, changing its facing direction.    | Facing NORTH → `L` → now facing WEST    |
| `R`     | Turn Right    | Rotates the probe **90° clockwise**, changing its facing direction.           | Facing NORTH → `R` → now facing EAST    |

```

# ERD
```
ERD URL: https://www.erdcloud.com/d/Wymrn7BpJG8Yt5JTF
```

# 일정 관리 앱 API 명세서

**프로젝트명:** 일정 관리 앱 

일정을 생성, 조회, 수정, 삭제할 수 있습니다. 

```
BaseURL: https://c99bd01f-86d4-4697-8202-296b7a7be69a.mock.pstmn.io
```

# 일정 관리 API

- 일정 생성
- 일정 조회 (전체 일정)
- 일정 조회 (선택 일정)
- 일정 수정
- 일정 삭제


---

## **일정 생성**

- 최초 생성 시, 수정일(updated_at)과 작성일(created_at)이 동일합니다.

### [Request]
#### Parameter & Querystring
- Query Parameter를 사용하지 않습니다.

```
POST /schedules
```

#### Request header
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 보내는 Body의 형식이 JSON임을 명시합니다. |

<br>

#### **Request Body**
| 이름  | 타입 | 필수 | **설명** |
| --- | --- | --- | --- |
| title | string | YES | 일정 제목 |
| description | string  | YES | 일정 내용 |
| name | string | YES | 작성자명  |
| password | string | YES | 비밀번호  |

<br>

**예시:**

```json
{
  "title": "한화 VS SSG 경기",
  "description": "4/9(목) 18:30 인천 문학경기장",
  "name": "홍길동",
  "password": "hong12345"
}
```
 <br>

### [Response]
#### **Response header**
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 돌려주는 Body의 형식이 JSON임을 명시합니다. |

<br>

#### Response body
| 이름  | **타입** | **설명** |
| --- | --- | --- |
| id | long | 생성된 일정의 고유 ID  |
| title | string | 일정 제목 |
| description | string  | 일정 내용 |
| name | string | 작성자명  |
| created_at | string (date-time) | 작성일 (날짜/시간 모두 포함) |
| updated_at | string (date-time) | 수정일 (날짜/시간 모두 포함) |

<br>

**HTTP 상태 코드**
| 코드 | **설명** |
| --- | --- |
| **201 Created** | 일정 생성 성공 |
| **400 Bad Request** | 필수 필드 값 누락 |
| **500 Internal Server Error** | 서버 내부 오류 |

<br>

**예시:** 

**`201 Created`**
```json
{
  "id": 1,
  "title": "한화 VS SSG 경기",
  "description": "4/9(목) 18:30 인천 문학경기장",
  "name": "홍길동",
	"created_at": "2026-04-09T18:30:00+09:00", 
  "updated_at": "2026-04-09T18:30:00+09:00"
}
```

**`400 Bad Request`**
```json
{
  "message": "일정 제목, 설명, 작성자명을 입력해주세요."
}
```

**`500 Internal Server Error`**
```json
{
  "message": "요청을 처리하는 중 서버에서 오류가 발생했습니다."
}
```

---

## **일정 조회 (전체 일정 조회)**
- 수정일(updated_at) 기준 내림차순으로 정렬됩니다.

### [Request]
#### Parameter & Querystring
```
GET /schedules

GET /schedules?name=홍길동 (optional)
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| name | string | 작성자명으로 등록된 일정 목록을 전부 조회할 수 있습니다 (optional) |

<br>

#### Request header
- 없음
 <br>
 
#### Request body
- 없음

<br>

### [Response]
#### **Response header**
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 돌려주는 Body의 형식이 JSON임을 명시합니다. |

<br>

#### Response body
| 이름  | **타입** | **설명** |
| --- | --- | --- |
| id | long | 생성된 일정의 고유 ID  |
| title | string | 일정 제목 |
| description | string  | 일정 내용 |
| name | string | 작성자명  |
| created_at | string (date-time) | 작성일 (날짜/시간 모두 포함) |
| updated_at | string (date-time) | 수정일 (날짜/시간 모두 포함) |

<br>

**[HTTP 상태 코드]**
| 코드 | **설명** |
| --- | --- |
| **200 OK** | 조회 성공  |
| **500 Internal Server Error** | 서버 내부 오류 |

<br>

**예시:**

**`200 OK`** 
```json
[
{
  "id": 1,
  "title": "한화 VS SSG 경기",
  "description": "4/9(목) 18:30 인천 문학경기장",
  "name": "홍길동",
	"created_at": "2026-04-09T18:30:00+09:00", 
  "updated_at": "2026-04-09T18:30:00+09:00"
}, {
	"id": 2,
  "title": "한화 VS KIA 경기",
  "description": "4/10(금) 18:30 인천 문학경기장",
  "name": "홍길동",
	"created_at": "2026-04-09T18:30:00+09:00", 
  "updated_at": "2026-04-09T18:30:00+09:00"
  }, {
  ...
  }
]
```

**`200 OK (결과 없음)`**
- 조건에 맞는 데이터가 없더라도 null이 아닌 빈 배열 **[ ]** 에 담아 반환합니다.
```json
[]
```

**`500 Internal Server Error`**
```json
{
  "message": "요청을 처리하는 중 서버에서 오류가 발생했습니다."
}
```

---

## **일정 조회 (선택 일정 조회)**
- 선택한 일정 단건의 정보를 조회할 수 있습니다.


### [Request]
#### Parameter & Querystring
- Query parameter를 사용하지 않습니다.
- 생성된 일정의 고유 ID(id) 를 사용하여 조회합니다.
```
GET /schedules/{id}
```
<br>

#### Request header
- 없음
<br>

#### Request body
- 없음

<br>

### [Response]
#### **Response header**
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 돌려주는 Body의 형식이 JSON임을 명시합니다. |

<br>


#### **Response body**
| 이름  | **타입** | 필수 | **설명** |
| --- | --- | --- | --- |
| id | long | YES | 생성된 일정의 고유 ID  |
| title | string |  | 일정 제목 |
| description | string  |  | 일정 내용 |
| name | string |  | 작성자명  |
| created_at | string (date-time) |  | 작성일 (날짜/시간 모두 포함) |
| updated_at | string (date-time) |  | 수정일 (날짜/시간 모두 포함) |

<br>


**[HTTP 상태 코드]**
| 코드 | **설명** |
| --- | --- |
| **200 OK** | 조회 성공  |
| **404 Not Found** | 해당 ID의 일정이 존재하지 않음 (리소스 없음) |
| **500 Internal Server Error** | 서버 내부 오류 |

<br>

**예시:**

**`200 OK`** 
```json

{
  "id": 1,
  "title": "한화 VS SSG 경기",
  "description": "4/9(목) 18:30 인천 문학경기장",
  "name": "홍길동",
	"created_at": "2026-04-09T18:30:00+09:00", 
  "updated_at": "2026-04-09T18:30:00+09:00"
}

```

**`404 Not Found`**
- 해당 ID의 일정이 존재하지 않습니다.
```json
{
  "message": "일정이 존재하지 않습니다."
}
```

**`500 Internal Server Error`**
```json
{
  "message": "요청을 처리하는 중 서버에서 오류가 발생했습니다."
}
```

---

## **일정 수정**
- 일정 제목(title), 작성자명(name)만 수정이 가능합니다.
- 작성일(created_at)은 수정할 수 없습니다.
- 수정일(updated_at)은 수정 완료 시, 수정된 시점으로 변경됩니다.
- 서버에 일정 수정을 요청할 때 비밀번호(password)를 함께 전달합니다.


### [Request]
#### Parameter & Querystring
- Query parameter를 사용하지 않습니다.
- 생성된 일정의 고유 ID(id) 를 사용하여 수정합니다.
```
PATCH /schedules/{id}
```
<br>

#### Request header
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 보내는 Body의 형식이 JSON임을 명시합니다. |

<br>


#### Request body
| 이름 | **타입** | 필수 | **설명** |
| --- | --- | --- | --- |
| title | string | optional | 수정할 일정 제목 |
| name | string | optional | 수정할 작성자명 |
| password | string | YES | 비밀번호 |

<br>

**예시:**

```json
{
  "title": "변경된 title",
  "name": "변경된 name",
  "password": "hong12345"
}
```

<br>

### [Response]
#### Response header
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 돌려주는 Body의 형식이 JSON임을 명시합니다. |

<br>

#### Response body
| 이름 | **타입** | 필수 | **설명** |
| --- | --- | --- | --- |
| id | long |  | 생성된 일정의 고유 ID |
| title | string | YES | 일정 제목 |
| description | string | YES | 일정 내용 (수정 대상은 아니지만 응답에 포함) |
| name | string | YES | 작성자명 |
| created_at | string (date-time) |  | 작성일 (날짜/시간 모두 포함) |
| updated_at | string (date-time) |  | 수정일 (날짜/시간 모두 포함) |

<br>

**[HTTP 상태 코드]**
| 코드 | **설명** |
| --- | --- |
| **200 OK** | 수정 성공  |
| **400 Bad Request** | 필수 필드 값 누락 |
| **403 Forbidden** | 비밀번호 불일치로 해당 일정에 수정 권한 없음 |
| **404 Not Found** | 해당 ID의 일정이 존재하지 않음 (리소스 없음) |
| **500 Internal Server Error** | 서버 내부 오류 |


<br>


**예시:**

**`200 OK`** 
```json

{
 "id": 1,
  "title": "변경된 title",
  "description": "4/9(목) 18:30 인천 문학경기장",
  "name": "변경된 name",
	"created_at": "2026-04-09T18:30:00+09:00", 
  "updated_at": "2026-04-09T18:30:00+09:00"
}

```

**`400 Bad Request`**
- 필수 필드 값 누락
```json
{
  "message": "일정 제목, 내용, 작성자명을 입력해주세요."
}
```

**`403 Forbidden`**
- 비밀번호가 일치하지 않아 수정 권한이 없습니다.
```json
{
  "message": "비밀번호를 다시 확인해주세요. 해당 일정을 수정할 권한이 없습니다."
}
```

**`404 Not Found`**
- 해당 id를 가진 일정이 존재하지 않습니다.
```json
{
  "message": "해당 일정이 존재하지 않습니다."
}
```

**`500 Internal Server Error`**
```json
{
  "message": "요청을 처리하는 중 서버에서 오류가 발생했습니다."
}
```

---

## **일정 삭제**
- 선택한 일정을 삭제할 수 있습니다.
- 서버에 일정 삭제를 요청할 때 비밀번호(password)를 함께 전달합니다.


### [Request]
#### Parameter & Querystring
- Query parameter를 사용하지 않습니다.
- 생성된 일정의 고유 ID(id) 를 사용하여 삭제합니다.
```
DELETE /schedules/{id}
```

<br>


#### Request header
```
Content-Type: application/json
```
| 이름 | 데이터타입 | 설명 |
| --- | --- | --- |
| Content-Type | string | 보내는 Body의 형식이 JSON임을 명시합니다. |

<br>


#### **Request body**
| 이름 | **타입** | 필수 | **설명** |
| --- | --- | --- | --- |
| password | string | YES | 비밀번호 |

<br>


### [Response]
#### Response header
- 없음 (204 No Content 응답 시, response body 없음)

<br>

#### Response body
- 204 No Content 응답 시, response body는 없습니다.

<br>

**[HTTP 상태 코드]**
| 코드 | **설명** |
| --- | --- |
| **204 No Content** | 삭제 성공 |
| **403 Forbidden** | 비밀번호 불일치로 해당 일정에 삭제 권한 없음 |
| **404 Not Found** | 해당 ID의 일정이 존재하지 않음 (리소스 없음) |
| **500 Internal Server Error** | 서버 내부 오류 **** |

<br>

**예시:**

**`204 No Content`**
- 삭제 요청이 성공하였으며 반환할 본문(Body)이 없습니다.

**`403 Forbidden`**
- 비밀번호가 일치하지 않아 삭제 권한이 없습니다.
```json
{
  "message": "비밀번호를 다시 확인해주세요. 해당 일정을 삭제할 권한이 없습니다."
}
```

**`404 Not Found`**
- 해당 id를 가진 일정이 존재하지 않습니다.
```json
{
  "message": "해당 일정이 존재하지 않습니다."
}
```

**`500 Internal Server Error`**
```json
{
  "message": "요청을 처리하는 중 서버에서 오류가 발생했습니다."
}
```


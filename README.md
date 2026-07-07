# backend section
if you need you can run the backend on your local machine or use the host but notify me first so i run the host eather way if you want to use your local machine you need to know the end points 

## http://localhost:8080/api/auth/register 
### http function POST 
### require body for this request like this 
``` json
{ 
"username":"hDev", 
"password":"12345678", 
"role":"user" 
}
```
### Response 
User registered successfully!
## http://localhost:8080/api/auth/login 
### http function POST 
### require body for this request like this 
```json
{ 
"username":" hDev", 
"password":"12345678" 
}
```
### Response
```json
{ 
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJobWEiLCJyb2xlIjoiVVNFUiIsImlhdCI6MTc3ODMzNzU4MSwiZXhwIjoxNzc4NDIzOTgxfQ.gG15JCJht8hg2HUzSdcFz8J7PTP_YtOFmpj9AbNpFpM",
    "username": " hDev",
    "role": "USER",
    "id": 2 
}
```
## http://localhost:8080/api/subjects/home?studyType= سادس علمي 
### http function GET 
### this request require valid JWT token or else will return error 403 
### response: 
```json
[ 
    { 
        "id": 1, 
        "name": "فيزياء", 
        "chaptersCount": 8, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 2, 
        "name": "احياء", 
        "chaptersCount": 9, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 3, 
        "name": "رياضيات", 
        "chaptersCount": 10, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 4, 
        "name": "اسالمية", 
        "chaptersCount": 8, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 5, 
        "name": "كيمياء", 
        "chaptersCount": 9, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 6, 
        "name": "English", 
        "chaptersCount": 8, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 7, 
        "name": "قواعد", 
        "chaptersCount": 10, 
        "studyType": " علمي سادس " 
    }, 
    { 
        "id": 8, 
        "name": "ادب", 
        "chaptersCount": 6, 
        "studyType": " علمي سادس " 
    } 
]
```
## http://localhost:8080/api/teachers/all?cityName=كربالء&subjectID=2 
## http://localhost:8080/api/teachers/all?subjectID=2  
## http://localhost:8080/api/teachers/all?cityName= كربالء 
### this request require valid JWT token or else will return error 403 
### http function GET 
### if one parameters or both are ignored it will consider “all” for that parameter so when you add filter add the parameters to the url 
### response: 
```json
[ 
    { 
        "id": 1, 
        "subjects": [ 
            { 
                "id": 6, 
                "name": "English", 
                "chaptersCount": 8, 
                "studyType": " علمي سادس " 
            }, 
            { 
                "id": 2, 
                "name": "احياء", 
                "chaptersCount": 9, 
                "studyType": " علمي سادس " 
            } 
        ], 
        "name": " علي مهند حسين ", 
        "phoneNum": "078xxxxxxx", 
        "city": { 
            "id": 1, 
            "cityName": "كربالء" 
        }, 
        "cost": 100000.0, 
        "youtubeChannel": "https://www.youtube.com/", 
        "rate": { 
            "id": 3, 
            "voiceRate": 3.0, 
            "explanationRate": 1.5, 
            "cameraRate": 4.0, 
            "attitudeRate": 3.0, 
            "pepoleCount": 2 
        } 
    } 
]
```
## http://localhost:8080/api/teachers/rate?teacherId=1 
### this request require valid JWT token or else will return error 403 
### http function Post 
### require body for this request like this 
```json
{ 
    "voiceRate":2.0, 
    "explanationRate":1.0, 
    "cameraRate":4.0, 
    "attitudeRate":3.0 
}
```
### No response here 
## http://localhost:8080/api/questions/mcq?subject=2&chapterNum=1 
## http://localhost:8080/api/questions/mcq?subject=2 
### this request require valid JWT token or else will return error 403 
### http function GET 
### if chapterNum parameter ignored it will consider “all questions for that lecture” so when you add chapter filter add the parameters to the url that will get 100 question 
### response: 
```json
[ 
    { 
    "id": 1, 
    "question": "ما هو السائل الهالمي الذي يمأل الفسحة داخل النواة؟", 
            "chapterNum": 1, 
            "answers": [  "البالزما النووي"  ,"اميبيا","سدى" ,"انزيمات خلوية"  ] 
    } 
]
```
## http://localhost:8080/api/questions/qa?subject=2&chapterNum=1 
## http://localhost:8080/api/questions/qa?subject=2 
### this request require valid JWT token or else will return error 403 
### http function GET 
### if chapterNum parameter ignored it will consider “all questions for that lecture” so when you add chapter filter add the parameters to the url that will get 100 question 
### response: 
```json
[ 
    { 
        "id": 1, 
        "question": " النواة؟ داخل  الفسحة يمأل  الذي الهالمي السائل هو ما ", 
        "chapterNum": 1, 
        "answers": null 
    } 
]
```
## http://localhost:8080/api/questions/show?subject=2&chapterNum=1 
## http://localhost:8080/api/questions/show?subject=2 
### this request require valid JWT token or else will return error 403 
### http function GET 
### if chapterNum parameter ignored it will consider “all questions for that lecture” so when you add chapter filter add the parameters to the url  
### response: 
```json
[ 
    { 
        "id": 1, 
        "question": " النواة؟ داخل  الفسحة يمأل  الذي الهالمي السائل هو ما ", 
        "chapterNum": 1, 
        "answers": [  " النووي البالزما "           
 
        ] 
    } 
]
```
## http://localhost:8080/api/check/answers 
### this request require valid JWT token or else will return error 403 
### http function POST 
### require body for this request like this 
```json
[ 
    { 
        "id": 1, 
        "question": " النواة؟ داخل  الفسحة يمأل  الذي الهالمي السائل هو ما ", 
        "chapterNum": 1, 
        "answers": [  " النووي البالزما "           
 
        ] 
    } 
]
```
### And will return the degree and correct answers for test questions 
```json
{ 
"degree": 1, 
"correctAnswers": ["البلازما النووية"]
}
```

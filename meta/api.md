Бд SQLite:
Юзеры (айди, логин, почта, пароль, баланс)
Сессии(uid, ключ)

Эндпоинты:
/ GET - гланвый экран
/login POST(login: str, password: str) -> { sessionKey. id, email, balance}
/register POST(login: str, email: str, password: str, promo?: str) -> { sessionKey, id, balance }
/deposit POST(sessionKey: str, amount: int) – закинуть деньгов -> { balance }
/withdraw POST(sessionKey: str, amount: int) - снять деньгов -> { balance }
/play POST(sessionKey: str) – слоты -> { result[enum(3)], balance }
/user/{id} PATCH(sessionKey: str, login?: str, email?: str) -> { }
/user/{id}/delete POST(sessionKey: str, email: str, password: str) -> { }

if SUCCESS:
[Code]
{ ... }

If ERROR:
[Code]
{ message }

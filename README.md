# ContentProvider — Contacts Demo

**UZ** | Android demo-ilova: tizimdagi kontaktlarni `ContactsContract` (ContentProvider) orqali o‘qib, Jetpack Compose ro‘yxatida ko‘rsatadi.

**RU** | Android demo-приложение: читает контакты устройства через `ContactsContract` (ContentProvider) и показывает их в списке Jetpack Compose.

---

## Imkoniyatlar / Возможности

| UZ | RU |
|----|-----|
| `READ_CONTACTS` ruxsatini runtime so‘rash | Запрос разрешения `READ_CONTACTS` во время работы |
| Ism va telefon raqamini ro‘yxatda ko‘rsatish | Отображение имени и номера телефона в списке |
| Ism bo‘yicha alfavit tartibi (A→Z) | Сортировка по имени (A→Z) |
| Ma’lumotni fon threadda yuklash | Загрузка данных в фоновом потоке |

---

## Texnologiyalar / Технологии

- **Kotlin**
- **Jetpack Compose**, Material 3
- **ContactsContract** + `ContentResolver`
- Min SDK **24**, Target SDK **36**
- **Repository**: `ContactRepository` → UI

---

## Qanday ishlaydi / Как это работает

**UZ:** Ilova o‘z ContentProvider yozmaydi — Android tizimining Contacts provideriga ulanadi.

**RU:** Приложение не создаёт свой ContentProvider — оно обращается к системному Contacts provider.

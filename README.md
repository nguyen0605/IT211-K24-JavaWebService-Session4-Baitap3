# Bai 3 - Tim phim theo the loai

## Phan 1 - Ly thuyet

| Tieu chi | @PathVariable | @RequestParam |
| --- | --- | --- |
| Vi tri tren URL | Nam trong path, vi du `/api/v1/movies/M001` | Nam sau dau `?`, vi du `/api/v1/movies?genre=Sci-Fi` |
| Muc dich | Dinh danh mot tai nguyen cu the | Loc, tim kiem, sap xep, phan trang |
| Vi du | `movieId`, `productId`, `orderId` | `genre`, `page`, `size`, `keyword` |

Tinh huong A dung `@PathVariable` vi `M001` la dinh danh cua mot phim cu the:

```http
GET /api/v1/movies/M001
```

Tinh huong B dung `@RequestParam` vi `genre` chi la dieu kien loc danh sach phim:

```http
GET /api/v1/movies?genre=Sci-Fi
```

Khong nen hoan doi vi ID la mot phan cua dia chi tai nguyen, con bo loc chi la cach truy van danh sach. RESTful hon la dung path cho tai nguyen cu the va query param cho loc/tim kiem.

## Phan 2 - Thuc thi

Da trien khai trong cung `MovieController`:

- `GET /api/v1/movies/{movieId}`: lay chi tiet phim theo `@PathVariable`.
- `GET /api/v1/movies?genre=Sci-Fi`: loc danh sach phim theo `@RequestParam`.

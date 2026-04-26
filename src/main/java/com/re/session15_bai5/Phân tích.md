Phần 1 : phân tích

- thứ nhất Không truy cập đúng thuộc tính bên trong Category
- thứ hai Category trong đây thường là Một Object hoặc Enum , không phải một field thường và tham số đầu vào lại Là String

test case :
List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);

sẽ trả về sai kết quả

Giả sử cấu trúc entity
@Entity
class Product {
@Id
Long id;

    String name;

    Double price;

    @ManyToOne
    Category category;
}

@Entity
class Category {
@Id
Long id;

    String name;
}

Dữ liệu:

Category: (1, "Phone")
Product:
(1, "iPhone", 1000, category_id=1)
(2, "Samsung", 800, category_id=1)

Gọi method sai:

findByCategoryAndPriceLessThan("Phone", 900.0);

Kết quả thực tế:
 [] (rỗng)

Kết quả đúng phải là:
Samsung












Phần 1 – Lý thuyết

Khi xây dựng REST API, một trong những điểm cần cân nhắc kỹ là cách truyền tham số trên URL, bởi cách lựa chọn này sẽ phản ánh trực tiếp ý nghĩa và mục đích của API đó. Với bài toán liên quan đến phim, ta gặp hai kịch bản hoàn toàn khác nhau: kịch bản thứ nhất là truy xuất chi tiết của một bộ phim cụ thể, và kịch bản thứ hai là lấy danh sách phim theo điều kiện thể loại. Hai kịch bản này có bản chất khác nhau, kéo theo cách truyền tham số cũng phải khác nhau.

Xét trường hợp truy xuất chi tiết một bộ phim:

GET /api/v1/movies/M001

Ở đây nên sử dụng @PathVariable. Lý do nằm ở chỗ M001 đóng vai trò là mã định danh duy nhất cho một bộ phim. Khi client gọi đến URL này, ý định của họ rất rõ: lấy thông tin của đúng bộ phim mang mã M001. Theo nguyên tắc của REST API, những giá trị có vai trò định danh trực tiếp một tài nguyên cụ thể luôn được đưa lên thành một phần của đường dẫn URL.

Minh họa bằng code:

@GetMapping("/{movieId}")
public Movie getMovieById(@PathVariable String movieId) {
// xử lý tìm phim theo movieId
}

Sang đến trường hợp lọc phim theo thể loại:

GET /api/v1/movies?genre=Sci-Fi

Lúc này, @RequestParam mới là lựa chọn hợp lý. Khác với mã phim, genre không phải là định danh riêng của bất kỳ bộ phim nào. Một thể loại như Sci-Fi có thể tương ứng với rất nhiều bộ phim, nên nó chỉ giữ vai trò như một tiêu chí dùng để lọc dữ liệu. Theo quy ước, các thông tin phục vụ cho việc lọc, tìm kiếm, sắp xếp hay phân trang thường được truyền sau dấu ? trong URL.

Ví dụ trong code:

@GetMapping
public List<Movie> getMoviesByGenre(@RequestParam String genre) {
// xử lý lọc phim theo thể loại
}

Tóm gọn lại: @PathVariable phù hợp khi ta cần lấy đúng một tài nguyên cụ thể, còn @RequestParam phù hợp khi ta cần lọc hoặc tìm kiếm trong một tập hợp tài nguyên.

Việc dùng nhầm lẫn giữa hai cách này sẽ làm URL mất đi tính RESTful. Chẳng hạn nếu viết:

GET /api/v1/movies?movieId=M001

về mặt kỹ thuật vẫn chạy được, nhưng về mặt thiết kế thì kém chuẩn so với:

GET /api/v1/movies/M001

bởi vì movieId vốn là định danh của một tài nguyên, nên cần được nhúng trực tiếp vào path.

Ngược lại, nếu lại viết thành:

GET /api/v1/movies/genre/Sci-Fi

cũng không thật sự hợp lý, bởi Sci-Fi không hề trỏ đến một bộ phim duy nhất nào cả mà chỉ là điều kiện để lọc danh sách. Cách thể hiện rõ ràng và đúng tinh thần REST hơn là:

GET /api/v1/movies?genre=Sci-Fi

Kết lại, thiết kế chuẩn RESTful sẽ là sử dụng:

GET /api/v1/movies/{movieId}

để truy cập chi tiết một bộ phim theo ID, và dùng:

GET /api/v1/movies?genre=Sci-Fi

để lọc danh sách phim theo thể loại. Cách phân chia này giúp API trở nên trực quan, dễ sử dụng và phản ánh đúng vai trò của từng loại tham số trong REST API.

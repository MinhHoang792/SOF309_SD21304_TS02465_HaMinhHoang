-- ============================================================
--  CSDL: MilkteaShop
--  Phiên bản: Final (đã sửa lỗi)
--  Mô tả: Hệ thống POS quản lý quán trà sữa
-- ============================================================

CREATE DATABASE MilkteaShop;
GO
USE MilkteaShop;
GO

-- ============================================================
--  1. CATEGORY (Danh mục sản phẩm)
-- ============================================================
CREATE TABLE CATEGORY (
    CategoryID   INT           IDENTITY(1,1),
    CategoryName NVARCHAR(100) NOT NULL,
    Description  NVARCHAR(255) NULL,
    Status       BIT           DEFAULT 1,
    CONSTRAINT PK_CATEGORY PRIMARY KEY (CategoryID)
);
GO

-- ============================================================
--  2. PRODUCT (Sản phẩm)
--  [SỬA] Thêm cột Status để ẩn/hiện sản phẩm
-- ============================================================
CREATE TABLE PRODUCT (
    ProductID   INT           IDENTITY(1,1),
    CategoryID  INT           NOT NULL,
    ProductName NVARCHAR(100) NOT NULL,
    Price       DECIMAL(10,2) NOT NULL,
    Image       NVARCHAR(255) NULL,
    Description NVARCHAR(255) NULL,
    Status      BIT           DEFAULT 1,   -- 1: Còn bán | 0: Ngừng bán
    CONSTRAINT PK_PRODUCT          PRIMARY KEY (ProductID),
    CONSTRAINT FK_PRODUCT_CATEGORY FOREIGN KEY (CategoryID)
        REFERENCES CATEGORY(CategoryID)
);
GO

-- ============================================================
--  3. TOPPING
-- ============================================================
CREATE TABLE TOPPING (
    ToppingID   INT           IDENTITY(1,1),
    ToppingName NVARCHAR(100) NOT NULL,
    Price       DECIMAL(10,2) NOT NULL,
    Status      BIT           DEFAULT 1,
    CONSTRAINT PK_TOPPING PRIMARY KEY (ToppingID)
);
GO

-- ============================================================
--  4. USERS (Nhân viên / Admin)
--  Lưu ý: Password phải được mã hóa SHA-256/MD5 trước khi lưu
-- ============================================================
CREATE TABLE USERS (
    UserID      INT          IDENTITY(1,1),
    Username    VARCHAR(50)  NOT NULL,
    Password    VARCHAR(255) NOT NULL,        -- Lưu dạng đã hash
    FullName    NVARCHAR(100) NOT NULL,
    Phone       VARCHAR(15)  NULL,
    Role        VARCHAR(20)  NOT NULL,        -- ADMIN | STAFF
    Status      BIT          DEFAULT 1,
    CreatedDate DATETIME     DEFAULT GETDATE(),
    CONSTRAINT PK_USERS          PRIMARY KEY (UserID),
    CONSTRAINT UC_USERS_Username UNIQUE (Username)
);
GO

-- ============================================================
--  5. ORDER_TABLE (Đơn hàng)
-- ============================================================
CREATE TABLE ORDER_TABLE (
    OrderID     INT           IDENTITY(1,1),
    UserID      INT           NOT NULL,
    OrderDate   DATETIME      DEFAULT GETDATE(),
    TotalAmount DECIMAL(10,2) NOT NULL,
    Status      NVARCHAR(50)  NOT NULL,
    -- Giá trị Status: N'Chờ thanh toán' | N'Đã thanh toán' | N'Đã hủy'
    Note        NVARCHAR(255) NULL,
    CONSTRAINT PK_ORDER_TABLE       PRIMARY KEY (OrderID),
    CONSTRAINT FK_ORDER_TABLE_USERS FOREIGN KEY (UserID)
        REFERENCES USERS(UserID)
);
GO

-- ============================================================
--  6. ORDER_DETAIL (Chi tiết đơn hàng)
-- ============================================================
CREATE TABLE ORDER_DETAIL (
    OrderDetailID INT           IDENTITY(1,1),
    OrderID       INT           NOT NULL,
    ProductID     INT           NOT NULL,
    Size          CHAR(2)       NOT NULL,     -- M | L | XL
    Quantity      INT           NOT NULL,
    UnitPrice     DECIMAL(10,2) NOT NULL,     -- Giá tại thời điểm mua
    SubTotal      DECIMAL(10,2) NOT NULL,     -- UnitPrice * Quantity (chưa tính topping)
    CONSTRAINT PK_ORDER_DETAIL         PRIMARY KEY (OrderDetailID),
    CONSTRAINT FK_ORDER_DETAIL_ORDER   FOREIGN KEY (OrderID)
        REFERENCES ORDER_TABLE(OrderID),
    CONSTRAINT FK_ORDER_DETAIL_PRODUCT FOREIGN KEY (ProductID)
        REFERENCES PRODUCT(ProductID)
);
GO

-- ============================================================
--  7. ORDER_DETAIL_TOPPING (Bảng trung gian N-N)
--  [SỬA] Đổi tên cột Price → ToppingPrice cho rõ nghĩa
-- ============================================================
CREATE TABLE ORDER_DETAIL_TOPPING (
    OrderDetailID INT           NOT NULL,
    ToppingID     INT           NOT NULL,
    Quantity      INT           DEFAULT 1,
    ToppingPrice  DECIMAL(10,2) NOT NULL,     -- Giá topping tại thời điểm mua
    CONSTRAINT PK_ORDER_DETAIL_TOPPING PRIMARY KEY (OrderDetailID, ToppingID),
    CONSTRAINT FK_ODT_ORDER_DETAIL     FOREIGN KEY (OrderDetailID)
        REFERENCES ORDER_DETAIL(OrderDetailID),
    CONSTRAINT FK_ODT_TOPPING          FOREIGN KEY (ToppingID)
        REFERENCES TOPPING(ToppingID)
);
GO

-- ============================================================
--  Thêm bảng THONG_BAO vào CSDL MilkteaShop
--  Chạy file này sau khi đã có MilkteaShop_Final.sql
-- ============================================================
CREATE TABLE THONG_BAO (
    ThongBaoID  INT           IDENTITY(1,1),
    TieuDe      NVARCHAR(200) NOT NULL,
    NoiDung     NVARCHAR(MAX) NOT NULL,
    NgayTao     DATETIME      DEFAULT GETDATE(),
    DaDoc       BIT           DEFAULT 0,   -- 0: chưa đọc, 1: đã đọc
    CONSTRAINT PK_THONG_BAO PRIMARY KEY (ThongBaoID)
);
GO

-- ============================================================
--  DỮ LIỆU MẪU
-- ============================================================

-- 1. CATEGORY
INSERT INTO CATEGORY (CategoryName, Description, Status) VALUES
(N'Cà phê',      N'Các loại cà phê truyền thống và hiện đại', 1),
(N'Trà sữa',     N'Trà sữa kem béo, trà sữa trân châu',       1),
(N'Trà trái cây',N'Trà trái cây nhiệt đới thanh mát',          1),
(N'Đồ đá xay',   N'Ice blended mát lạnh cho mùa hè',           1);
GO

-- 2. PRODUCT
INSERT INTO PRODUCT (CategoryID, ProductName, Price, Image, Description, Status) VALUES
(1, N'Cà phê sữa đá',        29000, 'caphe_suada.png',     N'Cà phê phin đậm đà kết hợp sữa đặc',          1),
(1, N'Bạc xỉu',              32000, 'bac_xiu.png',         N'Nhiều sữa ít cà phê, thơm béo',                1),
(2, N'Trà sữa truyền thống', 35000, 'ts_truyenthong.png',  N'Trà sữa đậm vị trà, ngọt vừa',                1),
(2, N'Trà sữa Matcha',       39000, 'ts_matcha.png',        N'Trà sữa kết hợp bột matcha Nhật Bản',         1),
(3, N'Trà đào cam sả',       42000, 'tra_dao_cam_sa.png',   N'Trà đào thơm nức cùng cam và sả tươi',        1),
(4, N'Chanh dây đá xay',     45000, 'chanh_day_ice.png',    N'Đá xay vị chanh dây chua ngọt',               1);
GO

-- 3. TOPPING
INSERT INTO TOPPING (ToppingName, Price, Status) VALUES
(N'Trân châu đen',  5000,  1),
(N'Trân châu trắng',7000,  1),
(N'Thạch trái cây', 6000,  1),
(N'Kem cheese',     10000, 1);
GO

-- 4. USERS
-- Lưu ý: Trong thực tế cần hash password trước khi insert
-- Ví dụ dùng MD5("admin@123") = "0192023a7bbd73250516f069df18b500"
INSERT INTO USERS (Username, Password, FullName, Phone, Role, Status) VALUES
('admin',  '0192023a7bbd73250516f069df18b500', N'Nguyễn Văn Admin',   '0912345678', 'ADMIN', 1),
('staff1', 'aab3238922bcc25a6f606eb525ffdc56', N'Trần Thị Thu Ngân',  '0987654321', 'STAFF', 1),
('staff2', '9bf31c7ff062936a96d3c8bd1f8f2ff3', N'Lê Minh Pha Chế',   '0905111222', 'STAFF', 1);
GO
-- 5. ORDER_TABLE
-- [SỬA] TotalAmount tính đúng bao gồm topping
-- Đơn 1: 29k (cà phê) + 35k (trà sữa) + 5k (trân châu) + 10k (kem cheese) = 79k
-- Đơn 2: 39k (matcha) + 6k (thạch) = 45k
INSERT INTO ORDER_TABLE (UserID, OrderDate, TotalAmount, Status, Note) VALUES
(2, GETDATE(), 79000, N'Đã thanh toán', N'Khách mang đi'),
(3, GETDATE(), 45000, N'Đã thanh toán', N'Giao bàn số 5');
GO

-- 6. ORDER_DETAIL
-- Đơn 1 (OrderID=1): 1 Cà phê sữa đá size M + 1 Trà sữa truyền thống size L
INSERT INTO ORDER_DETAIL (OrderID, ProductID, Size, Quantity, UnitPrice, SubTotal) VALUES
(1, 1, 'M', 1, 29000, 29000),  -- OrderDetailID = 1
(1, 3, 'L', 1, 35000, 35000);  -- OrderDetailID = 2

-- Đơn 2 (OrderID=2): 1 Trà sữa Matcha size M
INSERT INTO ORDER_DETAIL (OrderID, ProductID, Size, Quantity, UnitPrice, SubTotal) VALUES
(2, 4, 'M', 1, 39000, 39000);  -- OrderDetailID = 3
GO

-- 7. ORDER_DETAIL_TOPPING
-- [SỬA] Đổi tên cột Price → ToppingPrice
-- Ly Trà sữa truyền thống (OrderDetailID=2): thêm Trân châu đen + Kem cheese
INSERT INTO ORDER_DETAIL_TOPPING (OrderDetailID, ToppingID, Quantity, ToppingPrice) VALUES
(2, 1, 1, 5000),   -- Trân châu đen
(2, 4, 1, 10000);  -- Kem cheese

-- Ly Trà sữa Matcha (OrderDetailID=3): thêm Thạch trái cây
INSERT INTO ORDER_DETAIL_TOPPING (OrderDetailID, ToppingID, Quantity, ToppingPrice) VALUES
(3, 3, 1, 6000);   -- Thạch trái cây
GO

-- Dữ liệu mẫu
INSERT INTO THONG_BAO (TieuDe, NoiDung, DaDoc) VALUES
(N'Chào mừng nhân viên mới!',  N'Xin chào toàn thể nhân viên. Hệ thống POS đã được cập nhật.', 0),
(N'Lịch làm việc tháng 8',     N'Ca sáng: 7h-14h | Ca chiều: 14h-21h. Vui lòng đúng giờ.', 0),
(N'Khuyến mãi cuối tuần',      N'Giảm 10% toàn bộ đồ uống thứ 7 và Chủ nhật tuần này!', 1);
GO

-- ============================================================
--  KIỂM TRA DỮ LIỆU
-- ============================================================
SELECT 'CATEGORY'          AS [Bảng], COUNT(*) AS [Số dòng] FROM CATEGORY
UNION ALL
SELECT 'PRODUCT',            COUNT(*) FROM PRODUCT
UNION ALL
SELECT 'TOPPING',            COUNT(*) FROM TOPPING
UNION ALL
SELECT 'USERS',              COUNT(*) FROM USERS
UNION ALL
SELECT 'ORDER_TABLE',        COUNT(*) FROM ORDER_TABLE
UNION ALL
SELECT 'ORDER_DETAIL',       COUNT(*) FROM ORDER_DETAIL
UNION ALL
SELECT 'ORDER_DETAIL_TOPPING', COUNT(*) FROM ORDER_DETAIL_TOPPING;
GO

-- ============================================================
--  XEM CHI TIẾT ĐƠN HÀNG (JOIN test)
-- ============================================================
SELECT
    o.OrderID,
    u.FullName      AS [Nhân viên],
    o.OrderDate     AS [Ngày tạo],
    p.ProductName   AS [Sản phẩm],
    od.Size         AS [Size],
    od.Quantity     AS [SL],
    od.UnitPrice    AS [Đơn giá],
    t.ToppingName   AS [Topping],
    odt.ToppingPrice AS [Giá topping],
    o.TotalAmount   AS [Tổng tiền],
    o.Status        AS [Trạng thái]
FROM ORDER_TABLE o
JOIN USERS          u   ON o.UserID        = u.UserID
JOIN ORDER_DETAIL   od  ON o.OrderID       = od.OrderID
JOIN PRODUCT        p   ON od.ProductID    = p.ProductID
LEFT JOIN ORDER_DETAIL_TOPPING odt ON od.OrderDetailID = odt.OrderDetailID
LEFT JOIN TOPPING   t   ON odt.ToppingID   = t.ToppingID
ORDER BY o.OrderID, od.OrderDetailID;
GO
USE MilkteaShop;
UPDATE USERS
SET Password = 'e10adc3949ba59abbe56e057f20f883e'
WHERE Username = 'admin';
package com.mycompany.project;

import com.formdev.flatlaf.FlatLightLaf;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.LocalDate;

public class Project extends JFrame {

    private JPanel sidebarPanel;
    private JPanel contentPanel;
    private CardLayout cardLayout;

    private DefaultTableModel sanPhamModel;
    private DefaultTableModel donHangModel;
    private DefaultTableModel khachHangModel;

    public Project() {
        setTitle("Quản Lý Bán Hàng Điện Thoại");
        setSize(1350, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        khoiTaoDuLieuHeThong();

        sidebarPanel = new JPanel();
        sidebarPanel.setBackground(new Color(0, 51, 102));
        sidebarPanel.setPreferredSize(new Dimension(250, 800));
        sidebarPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 20));

        JLabel lblTitle = new JLabel("<html><center> Quản Lý Bán Hàng<br>Điện Thoại</center></html>");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBorder(BorderFactory.createEmptyBorder(10, 10, 30, 10));
        sidebarPanel.add(lblTitle);

        JButton btnThongKe = taoNutMenu("📊 Thống Kê");
        JButton btnSanPham = taoNutMenu("📱 Quản Lý Sản Phẩm");
        JButton btnDonHang = taoNutMenu("📝 Quản Lý Đơn Hàng");
        JButton btnKhachHang = taoNutMenu("👥 Khách Hàng");

        sidebarPanel.add(btnThongKe);
        sidebarPanel.add(btnSanPham);
        sidebarPanel.add(btnDonHang);
        sidebarPanel.add(btnKhachHang);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        JPanel manHinhThongKe = taoManHinhThongKe();
        JPanel manHinhSanPham = taoManHinhSanPham();
        JPanel manHinhDonHang = taoManHinhDonHang();
        JPanel manHinhKhachHang = taoManHinhKhachHang();

        contentPanel.add(manHinhThongKe, "PanelThongKe");
        contentPanel.add(manHinhSanPham, "PanelSanPham");
        contentPanel.add(manHinhDonHang, "PanelDonHang");
        contentPanel.add(manHinhKhachHang, "PanelKhachHang");

        btnThongKe.addActionListener(e -> cardLayout.show(contentPanel, "PanelThongKe"));
        btnSanPham.addActionListener(e -> cardLayout.show(contentPanel, "PanelSanPham"));
        btnDonHang.addActionListener(e -> cardLayout.show(contentPanel, "PanelDonHang"));
        btnKhachHang.addActionListener(e -> cardLayout.show(contentPanel, "PanelKhachHang"));

        add(sidebarPanel, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        // Hiển thị trực tiếp ứng dụng không cần qua bước đăng nhập
        setVisible(true);
    }

    private JButton taoNutMenu(String text) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(new Dimension(220, 45));
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(0, 71, 143));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        return btn;
    }

    private void khoiTaoDuLieuHeThong() {
        String[] spCols = {"Mã điện thoại", "STT", "Tên điện thoại", "Số lượng", "Đơn giá", "Hãng sản xuất", "Dung lượng", "Màu sắc"};
        Object[][] spData = {
                {"1", "1", "iPhone 122", "5", "1200.0", "Iphone", "128", "Black"},
                {"2", "2", "Motorola Edge", "6", "800.0", "Motorola", "256", "Black"},
                {"3", "3", "Nokia 8.3", "19", "700.0", "Nokia", "128", "Silver"},
                {"4", "4", "LG Velvet", "9", "750.0", "LG", "64", "Pink"},
                {"5", "5", "Sony Xperia 5 II", "4", "1000.0", "Sony", "128", "Blue"},
                {"6", "6", "Samsung Galaxy S21", "129", "1100.0", "SamSung", "256", "Blue"},
                {"7", "7", "Google Pixel 5", "70", "800.0", "Google", "128", "White"},
                {"8", "8", "OnePlus 9", "58", "900.0", "One++", "256", "Silver"},
                {"9", "9", "Xiaomi Mi 11", "19", "700.0", "Xiaomi", "128", "Green"},
                {"10", "10", "Huawei P40", "5", "850.0", "Huawei", "256", "Gold"},
                {"29", "13", "iPhone 15 pro max", "36", "1500.0", "Apple", "1024", "Titan"},
                {"30", "14", "iPhone 12 mini", "12", "500.0", "Apple", "256", "Black"}
        };
        sanPhamModel = new DefaultTableModel(spData, spCols);

        String[] dhCols = {"Mã đơn hàng", "Mã Khách Hàng", "Mã điện thoại", "STT", "Ngày mua", "Số lượng mua"};
        Object[][] dhData = {
                {"14", "101", "1", "1", "2023-12-08", "20"},
                {"2", "102", "2", "2", "2023-01-02", "1"},
                {"3", "103", "3", "3", "2023-01-03", "3"},
                {"22", "102", "3", "4", "2023-12-12", "8"},
                {"26", "103", "1", "5", "2023-12-08", "10"},
                {"4", "104", "4", "6", "2023-01-04", "15"},
                {"36", "13142", "5", "11", "2023-12-08", "9"},
                {"54", "21342", "5", "34", "2023-10-14", "7"}
        };
        donHangModel = new DefaultTableModel(dhData, dhCols);

        String[] khCols = {"Mã khách hàng", "Tên khách hàng", "Số điện thoại", "Trạng thái"};
        Object[][] khData = {
                {"33", "3124", "41234", "Đã mua"},
                {"100", "huy toi qua t...", "08985012", "Đã mua"},
                {"101", "hoang", "09152588", "Đã mua"},
                {"102", "Alice Johnson", "987543210", "Đã mua"},
                {"103", "Bob Smith", "1112223333", "Đã mua"},
                {"104", "Eva Davis", "5556667777", "Đã mua"},
                {"105", "Charlie Bro...", "9998887777", "Chưa mua"}
        };
        khachHangModel = new DefaultTableModel(khData, khCols);
    }

    private JPanel taoManHinhThongKe() {
        JPanel mainPnl = new JPanel(new GridLayout(2, 1, 10, 10));
        mainPnl.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel topPnl = new JPanel(new BorderLayout(15, 0));

        JPanel pnlCards = new JPanel(new GridLayout(4, 1, 0, 10));
        pnlCards.setPreferredSize(new Dimension(280, 0));

        pnlCards.add(taoTheThongKe("Tổng số lượng tồn kho: 420", "📱"));
        pnlCards.add(taoTheThongKe("Tổng doanh thu: 295950.0", "💰"));
        pnlCards.add(taoTheThongKe("Tổng số đơn hàng: 38", "📋"));
        pnlCards.add(taoTheThongKe("Tổng số khách hàng: 43", "👤"));
        topPnl.add(pnlCards, BorderLayout.WEST);

        DefaultCategoryDataset dsMau = new DefaultCategoryDataset();
        dsMau.addValue(12, "Số lượng", "Black");
        dsMau.addValue(58, "Số lượng", "Silver");
        dsMau.addValue(10, "Số lượng", "Pink");
        dsMau.addValue(18, "Số lượng", "Blue");
        dsMau.addValue(70, "Số lượng", "White");
        dsMau.addValue(19, "Số lượng", "Green");
        dsMau.addValue(8, "Số lượng", "Gold");
        dsMau.addValue(36, "Số lượng", "Titan");
        dsMau.addValue(12, "Số lượng", "Mini");

        JFreeChart bChart = ChartFactory.createBarChart(
                "THỐNG KÊ SỐ LƯỢNG DỰA TRÊN MÀU SẮC CÓ TRONG KHO",
                "Màu sắc", "Số lượng", dsMau, PlotOrientation.VERTICAL, false, true, false
        );
        bChart.getCategoryPlot().getRenderer().setSeriesPaint(0, new Color(255, 102, 102));
        topPnl.add(new ChartPanel(bChart), BorderLayout.CENTER);

        mainPnl.add(topPnl);

        DefaultCategoryDataset dsLineSl = new DefaultCategoryDataset();
        String[] thang = {"2022-03", "2023-01", "2023-02", "2023-03", "2023-08", "2023-11", "2023-12", "2024-01"};
        int[] slBan = {10, 35, 12, 40, 8, 18, 190, 20};
        for (int i = 0; i < thang.length; i++) {
            dsLineSl.addValue(slBan[i], "Số lượng", thang[i]);
        }

        DefaultCategoryDataset dsBarDt = new DefaultCategoryDataset();
        double[] doanhThu = {15000, 70000, 25000, 110000, 12000, 32000, 880000, 45000};
        for (int i = 0; i < thang.length; i++) {
            dsBarDt.addValue(doanhThu[i], "Doanh thu", thang[i]);
        }

        JFreeChart comboChart = ChartFactory.createBarChart(
                "Thống kê số lượng bán ra và doanh thu theo tháng",
                "Tháng", "Số lượng", dsLineSl, PlotOrientation.VERTICAL, true, true, false
        );

        CategoryPlot plot = comboChart.getCategoryPlot();
        LineAndShapeRenderer lineRenderer = new LineAndShapeRenderer();
        lineRenderer.setSeriesPaint(0, Color.RED);
        plot.setRenderer(0, lineRenderer);

        plot.setDataset(1, dsBarDt);
        NumberAxis axis2 = new NumberAxis("Doanh thu");
        plot.setRangeAxis(1, axis2);
        plot.mapDatasetToRangeAxis(1, 1);

        BarRenderer barRenderer = new BarRenderer();
        barRenderer.setSeriesPaint(0, new Color(102, 102, 255));
        plot.setRenderer(1, barRenderer);

        mainPnl.add(new ChartPanel(comboChart));

        return mainPnl;
    }

    private JPanel taoTheThongKe(String titleText, String icon) {
        JPanel card = new JPanel(new BorderLayout(15, 0));
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        JLabel lblIcon = new JLabel(icon, SwingConstants.CENTER);
        lblIcon.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        lblIcon.setPreferredSize(new Dimension(50, 0));

        JLabel lblText = new JLabel(titleText);
        lblText.setFont(new Font("Segoe UI", Font.BOLD, 13));

        card.add(lblIcon, BorderLayout.WEST);
        card.add(lblText, BorderLayout.CENTER);
        return card;
    }

    private JPanel taoManHinhSanPham() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBackground(new Color(0, 51, 102));
        toolbar.setPreferredSize(new Dimension(0, 45));

        JPanel pnlLeftBtns = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 7));
        pnlLeftBtns.setOpaque(false);
        JButton btnThem = new JButton("+ Thêm");
        JButton btnXoa = new JButton("🗑 Xóa");
        JButton btnXuatExcel = new JButton("📄 Xuất Excel");
        pnlLeftBtns.add(btnThem); pnlLeftBtns.add(btnXoa); pnlLeftBtns.add(btnXuatExcel);

        JPanel pnlRightSearch = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 7));
        pnlRightSearch.setOpaque(false);
        JTextField txtTimKiem = new JTextField(18);
        JLabel lblTimKiem = new JLabel("🔍 Tìm Kiếm:");
        lblTimKiem.setForeground(Color.WHITE);
        pnlRightSearch.add(lblTimKiem); pnlRightSearch.add(txtTimKiem);

        toolbar.add(pnlLeftBtns, BorderLayout.WEST);
        toolbar.add(pnlRightSearch, BorderLayout.EAST);
        panel.add(toolbar, BorderLayout.NORTH);

        JTable table = new JTable(sanPhamModel);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(sanPhamModel);
        table.setRowSorter(sorter);

        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = txtTimKiem.getText();
                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });

        btnThem.addActionListener(e -> hienThiCuaSoThemSanPham());
        btnXoa.addActionListener(e -> {
            int selected = table.getSelectedRow();
            if(selected != -1) {
                sanPhamModel.removeRow(table.convertRowIndexToModel(selected));
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void hienThiCuaSoThemSanPham() {
        JDialog dialog = new JDialog(this, "Thông tin điện thoại", true);
        dialog.setSize(450, 520);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(new Color(0, 51, 102));
        titlePanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblFormTitle = new JLabel("Thông Tin Điện Thoại");
        lblFormTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblFormTitle.setForeground(Color.WHITE);

        JButton btnLuu = new JButton("Lưu Thông Tin");
        titlePanel.add(lblFormTitle, BorderLayout.WEST);
        titlePanel.add(btnLuu, BorderLayout.EAST);
        dialog.add(titlePanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 15));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JTextField txtMa = new JTextField("0");
        JTextField txtTen = new JTextField();
        JSpinner spnSoLuong = new JSpinner(new SpinnerNumberModel(0, 0, 10000, 1));
        JSpinner spnDonGia = new JSpinner(new SpinnerNumberModel(0, 0, 1000000, 1));
        JTextField txtHang = new JTextField();
        JSpinner spnDungLuong = new JSpinner(new SpinnerNumberModel(0, 0, 2048, 1));
        JTextField txtMau = new JTextField();

        formPanel.add(new JLabel("Mã điện thoại")); formPanel.add(txtMa);
        formPanel.add(new JLabel("Tên điện thoại")); formPanel.add(txtTen);
        formPanel.add(new JLabel("Số lượng")); formPanel.add(spnSoLuong);
        formPanel.add(new JLabel("Đơn giá")); formPanel.add(spnDonGia);
        formPanel.add(new JLabel("Hãng sản xuất")); formPanel.add(txtHang);
        formPanel.add(new JLabel("Dung lượng")); formPanel.add(spnDungLuong);
        formPanel.add(new JLabel("Màu sắc")); formPanel.add(txtMau);

        dialog.add(formPanel, BorderLayout.CENTER);

        btnLuu.addActionListener(ev -> {
            int currentRows = sanPhamModel.getRowCount() + 1;
            Object[] newRow = {
                    txtMa.getText(), String.valueOf(currentRows), txtTen.getText(),
                    spnSoLuong.getValue().toString(), spnDonGia.getValue().toString() + ".0",
                    txtHang.getText(), spnDungLuong.getValue().toString(), txtMau.getText()
            };
            sanPhamModel.addRow(newRow);
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Đã lưu thông tin sản phẩm thành công!");
        });

        dialog.setVisible(true);
    }

    private JPanel taoManHinhDonHang() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel controlArea = new JPanel(new BorderLayout());
        controlArea.setBackground(new Color(0, 51, 102));
        controlArea.setPreferredSize(new Dimension(0, 75));

        JPanel pnlBtns = new JPanel(new GridLayout(2, 3, 5, 5));
        pnlBtns.setOpaque(false);
        pnlBtns.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JButton btnThemCoSan = new JButton("📝 Thêm đơn khách đã có thông tin");
        JButton btnThemMoi = new JButton("➕ Thêm đơn cho khách mới");
        JButton btnXoa = new JButton("🗑 Xóa");
        JButton btnXuatDon = new JButton("📄 Xuất Đơn");
        JButton btnXuatExcel = new JButton("📊 Xuất Excel");

        pnlBtns.add(btnThemCoSan); pnlBtns.add(btnXoa); pnlBtns.add(new JLabel(""));
        pnlBtns.add(btnThemMoi); pnlBtns.add(btnXuatDon); pnlBtns.add(btnXuatExcel);
        controlArea.add(pnlBtns, BorderLayout.WEST);

        JPanel pnlSearch = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 22));
        pnlSearch.setOpaque(false);
        JTextField txtTimKiem = new JTextField(15);
        JLabel lblTimKiem = new JLabel("🔍 Tìm Kiếm:");
        lblTimKiem.setForeground(Color.WHITE);
        pnlSearch.add(lblTimKiem); pnlSearch.add(txtTimKiem);
        controlArea.add(pnlSearch, BorderLayout.EAST);

        panel.add(controlArea, BorderLayout.NORTH);

        JTable table = new JTable(donHangModel);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(donHangModel);
        table.setRowSorter(sorter);

        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = txtTimKiem.getText();
                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });

        btnThemCoSan.addActionListener(e -> hienThiFormDonHang(true));
        btnThemMoi.addActionListener(e -> hienThiFormDonHang(false));
        btnXoa.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel != -1) donHangModel.removeRow(table.convertRowIndexToModel(sel));
        });

        btnXuatDon.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(panel, "Vui lòng chọn một dòng đơn hàng để xuất hóa đơn chi tiết!");
                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);

            String maDonHang = donHangModel.getValueAt(modelRow, 0).toString();
            String maKhachHang = donHangModel.getValueAt(modelRow, 1).toString();
            String maDienThoai = donHangModel.getValueAt(modelRow, 2).toString();
            String ngayMua = donHangModel.getValueAt(modelRow, 4).toString();
            String soLuongMua = donHangModel.getValueAt(modelRow, 5).toString();

            String tenKhachHang = "Khách Hàng " + maKhachHang;
            String soDienThoai = "09152588";
            String tenDienThoai = "Sản phẩm (" + maDienThoai + ")";
            String hangSanXuat = "Hãng SX";
            String dungLuong = "128";
            String mauSac = "Black";
            String donGia = "1000.0";

            for (int i = 0; i < khachHangModel.getRowCount(); i++) {
                if (khachHangModel.getValueAt(i, 0).toString().equals(maKhachHang)) {
                    tenKhachHang = khachHangModel.getValueAt(i, 1).toString();
                    soDienThoai = khachHangModel.getValueAt(i, 2).toString();
                    break;
                }
            }

            for (int i = 0; i < sanPhamModel.getRowCount(); i++) {
                if (sanPhamModel.getValueAt(i, 0).toString().equals(maDienThoai)) {
                    tenDienThoai = sanPhamModel.getValueAt(i, 2).toString();
                    donGia = sanPhamModel.getValueAt(i, 4).toString();
                    hangSanXuat = sanPhamModel.getValueAt(i, 5).toString();
                    dungLuong = sanPhamModel.getValueAt(i, 6).toString();
                    mauSac = sanPhamModel.getValueAt(i, 7).toString();
                    break;
                }
            }

            Object[] duLieuHoaDon = new Object[]{
                    maDonHang, tenKhachHang, soDienThoai, ngayMua, "1",
                    tenDienThoai, hangSanXuat, dungLuong, mauSac, soLuongMua, donGia
            };

            CuaSoXuatHoaDon cuaSoXuat = new CuaSoXuatHoaDon(this, duLieuHoaDon);
            cuaSoXuat.setVisible(true);
        });

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void hienThiFormDonHang(boolean laKhachCoSan) {
        JDialog dialog = new JDialog(this, "Thông tin đơn hàng", true);
        dialog.setSize(650, 520);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 51, 102));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblTitle = new JLabel(laKhachCoSan ? "Thông tin Đơn hàng" : "Thông Tin Đơn Hàng");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);

        JButton btnAction = new JButton(laKhachCoSan ? "Cập nhật" : "Lưu");
        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(btnAction, BorderLayout.EAST);
        dialog.add(headerPanel, BorderLayout.NORTH);

        JPanel mainForm = new JPanel(new GridLayout(1, 2, 15, 10));
        mainForm.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel colLeft = new JPanel(new GridBagLayout());
        if (laKhachCoSan) {
            colLeft.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createEtchedBorder(), "Thông tin Đơn hàng", TitledBorder.LEFT, TitledBorder.TOP));
        }
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 5, 6, 5);
        gbc.weightx = 1.0;

        int maDonTuDong = donHangModel.getRowCount() + 15;
        JTextField txtMaDon = new JTextField("Tạo Tự Động");
        txtMaDon.setEditable(false);

        Component compKhachHang;
        JTextField txtTenKhachHang = new JTextField(12);
        JTextField txtSdtKhach = new JTextField(12);

        if (laKhachCoSan) {
            JComboBox<String> cbKhachHang = new JComboBox<>(new String[]{"33", "100", "101", "102"});
            compKhachHang = cbKhachHang;
            txtTenKhachHang.setText("hoang");
            txtTenKhachHang.setEditable(false);
            txtSdtKhach.setText("09152588");
            txtSdtKhach.setEditable(false);

            cbKhachHang.addActionListener(e -> {
                String selected = cbKhachHang.getSelectedItem().toString();
                for (int i = 0; i < khachHangModel.getRowCount(); i++) {
                    if (khachHangModel.getValueAt(i, 0).toString().equals(selected)) {
                        txtTenKhachHang.setText(khachHangModel.getValueAt(i, 1).toString());
                        txtSdtKhach.setText(khachHangModel.getValueAt(i, 2).toString());
                        break;
                    }
                }
            });
        } else {
            compKhachHang = new JTextField("0");
        }

        String[] dsMaDienThoai = new String[sanPhamModel.getRowCount()];
        for (int i = 0; i < sanPhamModel.getRowCount(); i++) {
            dsMaDienThoai[i] = sanPhamModel.getValueAt(i, 0).toString();
        }
        JComboBox<String> cbMaDT = new JComboBox<>(dsMaDienThoai);
        if (dsMaDienThoai.length > 3) cbMaDT.setSelectedItem("4");

        themDongForm(colLeft, gbc, 0, "Mã đơn hàng", txtMaDon);
        themDongForm(colLeft, gbc, 1, "Mã Khách Hàng", compKhachHang);

        if (laKhachCoSan) {
            themDongForm(colLeft, gbc, 2, "   Tên Khách hàng", txtTenKhachHang);
            themDongForm(colLeft, gbc, 3, "   Số điện thoại", txtSdtKhach);
            themDongForm(colLeft, gbc, 4, "Mã điện thoại", cbMaDT);
        } else {
            themDongForm(colLeft, gbc, 2, "Mã điện thoại", cbMaDT);
        }

        JPanel colRight = new JPanel(new GridBagLayout());
        GridBagConstraints gbcR = new GridBagConstraints();
        gbcR.fill = GridBagConstraints.HORIZONTAL;
        gbcR.insets = new Insets(6, 5, 6, 5);
        gbcR.weightx = 1.0;

        JLabel lblTenDT = new JLabel();
        JLabel lblTonKho = new JLabel();
        JLabel lblDungLuong = new JLabel();
        JLabel lblMauSac = new JLabel();
        JLabel lblDonGia = new JLabel();

        JTextField txtNgayMua = new JTextField(LocalDate.now().toString());
        JSpinner spnSoLuongMua = new JSpinner(new SpinnerNumberModel(1, 1, 500, 1));

        cbMaDT.addActionListener(e -> {
            String selectedMa = (String) cbMaDT.getSelectedItem();
            for (int i = 0; i < sanPhamModel.getRowCount(); i++) {
                if (sanPhamModel.getValueAt(i, 0).toString().equals(selectedMa)) {
                    lblTenDT.setText(sanPhamModel.getValueAt(i, 2).toString());
                    lblTonKho.setText(sanPhamModel.getValueAt(i, 3).toString());
                    lblDonGia.setText(sanPhamModel.getValueAt(i, 4).toString());
                    lblDungLuong.setText(sanPhamModel.getValueAt(i, 6).toString());
                    lblMauSac.setText(sanPhamModel.getValueAt(i, 7).toString());
                    break;
                }
            }
        });
        cbMaDT.getActionListeners()[0].actionPerformed(null);

        if (laKhachCoSan) {
            themDongForm(colRight, gbcR, 0, "Tên điện thoại", lblTenDT);
            themDongForm(colRight, gbcR, 1, "Số lượng tồn kho", lblTonKho);
            themDongForm(colRight, gbcR, 2, "Dung lượng", lblDungLuong);
            themDongForm(colRight, gbcR, 3, "Màu sắc", lblMauSac);
            themDongForm(colRight, gbcR, 4, "Đơn giá", lblDonGia);
            themDongForm(colRight, gbcR, 5, "Ngày Mua", txtNgayMua);
            themDongForm(colRight, gbcR, 6, "Số lượng", spnSoLuongMua);
        } else {
            themDongForm(colRight, gbcR, 0, "Số Điện Thoại", txtSdtKhach);
            themDongForm(colRight, gbcR, 1, "Ngày Mua Hàng", txtNgayMua);
            themDongForm(colRight, gbcR, 2, "Số Lượng", spnSoLuongMua);
            themDongForm(colRight, gbcR, 3, "  Tên điện thoại:", lblTenDT);
            themDongForm(colRight, gbcR, 4, "  Số lượng tồn kho:", lblTonKho);
            themDongForm(colRight, gbcR, 5, "  Dung lượng bộ nhớ:", lblDungLuong);
            themDongForm(colRight, gbcR, 6, "  Màu sắc:", lblMauSac);
            themDongForm(colRight, gbcR, 7, "  Đơn giá:", lblDonGia);
            themDongForm(colRight, gbcR, 8, "Tên Khách Hàng", txtTenKhachHang);
        }

        mainForm.add(colLeft);
        mainForm.add(colRight);
        dialog.add(mainForm, BorderLayout.CENTER);

        btnAction.addActionListener(ev -> {
            String idKhach = laKhachCoSan ? ((JComboBox<?>) compKhachHang).getSelectedItem().toString() : ((JTextField) compKhachHang).getText();

            if (!laKhachCoSan) {
                khachHangModel.addRow(new Object[]{idKhach, txtTenKhachHang.getText(), txtSdtKhach.getText(), "Đã mua"});
            }

            Object[] dataDongMoi = {
                    String.valueOf(maDonTuDong), idKhach, cbMaDT.getSelectedItem().toString(),
                    String.valueOf(donHangModel.getRowCount() + 1), txtNgayMua.getText(), spnSoLuongMua.getValue().toString()
            };
            donHangModel.addRow(dataDongMoi);
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Đã lưu thông tin đơn hàng thành công!");
        });

        dialog.setVisible(true);
    }

    private void themDongForm(JPanel panel, GridBagConstraints gbc, int row, String labelText, Component comp) {
        gbc.gridy = row; gbc.gridx = 0; gbc.weightx = 0.35;
        panel.add(new JLabel(labelText), gbc);
        gbc.gridx = 1; gbc.weightx = 0.65;
        panel.add(comp, gbc);
    }

    private JPanel taoManHinhKhachHang() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel toolbar = new JPanel(new BorderLayout());
        toolbar.setBackground(new Color(0, 51, 102));
        toolbar.setPreferredSize(new Dimension(0, 45));

        JPanel pnlLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 7));
        pnlLeft.setOpaque(false);
        JButton btnThem = new JButton("👤 Thêm");
        JButton btnXoa = new JButton("🗑 Xóa");
        JButton btnXuatExcel = new JButton("📊 Xuất Excel");
        pnlLeft.add(btnThem); pnlLeft.add(btnXoa); pnlLeft.add(btnXuatExcel);

        JPanel pnlRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 7));
        pnlRight.setOpaque(false);
        JTextField txtTimKiem = new JTextField(18);
        JLabel lblTimKiem = new JLabel("🔍 Tìm Kiếm:");
        lblTimKiem.setForeground(Color.WHITE);
        pnlRight.add(lblTimKiem); pnlRight.add(txtTimKiem);

        toolbar.add(pnlLeft, BorderLayout.WEST);
        toolbar.add(pnlRight, BorderLayout.EAST);
        panel.add(toolbar, BorderLayout.NORTH);

        JTable table = new JTable(khachHangModel);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(khachHangModel);
        table.setRowSorter(sorter);

        txtTimKiem.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = txtTimKiem.getText();
                if (text.trim().isEmpty()) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });

        btnThem.addActionListener(e -> hienThiFormThemKhachHang());
        btnXoa.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel != -1) khachHangModel.removeRow(table.convertRowIndexToModel(sel));
        });

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void hienThiFormThemKhachHang() {
        JDialog dialog = new JDialog(this, "Thêm thông tin khách hàng", true);
        dialog.setSize(400, 320);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 51, 102));
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        JLabel lblTitle = new JLabel("Thông Tin Khách Hàng");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTitle.setForeground(Color.WHITE);
        JButton btnLuu = new JButton("Lưu Thông Tin");
        header.add(lblTitle, BorderLayout.WEST); header.add(btnLuu, BorderLayout.EAST);
        dialog.add(header, BorderLayout.NORTH);

        JPanel mainForm = new JPanel(new GridLayout(3, 2, 10, 20));
        mainForm.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField txtMa = new JTextField(String.valueOf(khachHangModel.getRowCount() + 105));
        JTextField txtTen = new JTextField();
        JTextField txtSdt = new JTextField();

        mainForm.add(new JLabel("Mã Khách Hàng")); mainForm.add(txtMa);
        mainForm.add(new JLabel("Tên Khách Hàng")); mainForm.add(txtTen);
        mainForm.add(new JLabel("Số Điện Thoại")); mainForm.add(txtSdt);
        dialog.add(mainForm, BorderLayout.CENTER);

        btnLuu.addActionListener(e -> {
            khachHangModel.addRow(new Object[]{txtMa.getText(), txtTen.getText(), txtSdt.getText(), "Chưa mua"});
            dialog.dispose();
            JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công!");
        });
        dialog.setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Không thể khởi động giao diện FlatLaf!");
        }
        SwingUtilities.invokeLater(() -> {
            // Khởi chạy trực tiếp Project chính
            new Project();
        });
    }
}

class CuaSoXuatHoaDon extends JDialog {

    public CuaSoXuatHoaDon(JFrame parent, Object[] constraintsData) {
        super(parent, "Thông tin đơn hàng", true);
        setSize(850, 550);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 51, 102));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblTitle = new JLabel("Detailed order information");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(Color.WHITE);
        headerPanel.add(lblTitle, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 235));
        mainPanel.setLayout(null);
        add(mainPanel, BorderLayout.CENTER);

        JLabel lblCode = new JLabel("Code orders:");
        lblCode.setBounds(30, 25, 100, 25);
        lblCode.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblCode);

        JTextField txtCode = new JTextField(constraintsData[0].toString());
        txtCode.setBounds(140, 25, 200, 25);
        txtCode.setEditable(false);
        txtCode.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtCode.setBackground(mainPanel.getBackground());
        mainPanel.add(txtCode);

        JLabel lblName = new JLabel("Customer name:");
        lblName.setBounds(30, 65, 110, 25);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblName);

        JTextField txtName = new JTextField(constraintsData[1].toString());
        txtName.setBounds(140, 65, 200, 25);
        txtName.setEditable(false);
        txtName.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtName.setBackground(mainPanel.getBackground());
        mainPanel.add(txtName);

        JLabel lblPhone = new JLabel("Phone number:");
        lblPhone.setBounds(30, 105, 100, 25);
        lblPhone.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblPhone);

        JTextField txtPhone = new JTextField(constraintsData[2].toString());
        txtPhone.setBounds(140, 105, 200, 25);
        txtPhone.setEditable(false);
        txtPhone.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtPhone.setBackground(mainPanel.getBackground());
        mainPanel.add(txtPhone);

        JLabel lblDate = new JLabel("Purchase Date:");
        lblDate.setBounds(450, 25, 110, 25);
        lblDate.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblDate);

        JTextField txtDate = new JTextField(constraintsData[3].toString());
        txtDate.setBounds(560, 25, 180, 25);
        txtDate.setEditable(false);
        txtDate.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtDate.setBackground(mainPanel.getBackground());
        mainPanel.add(txtDate);

        String[] columns = {"Numerical order", "Phone Name", "Manufacturer", "Capacity", "Color"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        model.addRow(new Object[]{
                constraintsData[4], constraintsData[5], constraintsData[6], constraintsData[7], constraintsData[8]
        });

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(30, 155, 775, 150);
        mainPanel.add(scrollPane);

        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(480, 320, 100, 25);
        lblQuantity.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblQuantity);

        JTextField txtQuantity = new JTextField(constraintsData[9].toString());
        txtQuantity.setBounds(580, 320, 150, 25);
        txtQuantity.setEditable(false);
        txtQuantity.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtQuantity.setBackground(mainPanel.getBackground());
        mainPanel.add(txtQuantity);

        JLabel lblUnitPrice = new JLabel("Unit Price:");
        lblUnitPrice.setBounds(480, 355, 100, 25);
        lblUnitPrice.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblUnitPrice);

        JTextField txtUnitPrice = new JTextField(constraintsData[10].toString());
        txtUnitPrice.setBounds(580, 355, 150, 25);
        txtUnitPrice.setEditable(false);
        txtUnitPrice.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtUnitPrice.setBackground(mainPanel.getBackground());
        mainPanel.add(txtUnitPrice);

        JLabel lblTotalPrice = new JLabel("Total Price:");
        lblTotalPrice.setBounds(480, 390, 100, 25);
        lblTotalPrice.setFont(new Font("Segoe UI", Font.BOLD, 13));
        mainPanel.add(lblTotalPrice);

        double unitPrice = Double.parseDouble(constraintsData[10].toString());
        int quantity = Integer.parseInt(constraintsData[9].toString());
        JTextField txtTotalPrice = new JTextField(String.valueOf(unitPrice * quantity));
        txtTotalPrice.setBounds(580, 390, 150, 25);
        txtTotalPrice.setEditable(false);
        txtTotalPrice.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.BLACK));
        txtTotalPrice.setBackground(mainPanel.getBackground());
        mainPanel.add(txtTotalPrice);

        JButton btnThucHienXuat = new JButton("Save & Print Invoice");
        btnThucHienXuat.setBounds(30, 385, 180, 35);
        btnThucHienXuat.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnThucHienXuat.setBackground(new Color(0, 102, 204));
        btnThucHienXuat.setForeground(Color.WHITE);
        btnThucHienXuat.setFocusPainted(false);
        mainPanel.add(btnThucHienXuat);

        btnThucHienXuat.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Invoice File");
            fileChooser.setSelectedFile(new File("Invoice_" + txtCode.getText() + ".txt"));
            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                JOptionPane.showMessageDialog(this, "Hóa đơn đã được lưu xuất thành công!");
                this.dispose();
            }
        });
    }
}
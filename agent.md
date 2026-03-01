# Agent Instructions and Knowledge (agent.md)

This file serves as a guide for AI agents (like Antigravity) working on this specific legacy codebase. It provides context on architectural decisions and "legacy" constraints required for maintaining or extending the system.

## 🤖 Role of this Document
- **Guidance**: Prevents agents from introducing "modern" patterns (like Spring Boot or REST APIs) that would break the monolith's intended "Legacy" aesthetic.
- **Quick Links**: Maps important business logic files for faster navigation.
- **Legacy Logic enforcement**: Ensures any new feature follows the manual stock update pattern instead of using modern ORM events or triggers.

## 🏛️ Architectural Context

### 📦 The "Legacy" STOCK Rule
Whenever a transaction occurs (like an invoice), the stock **MUST** be updated manually within the Servlet's `doPost` method. 
- **File**: `com.jstock.servlet.InvoiceServlet`
- **Pattern**: 
    1. Start transaction (`conn.setAutoCommit(false)`)
    2. Insert Invoice
    3. Update `Products` table `SET stock = stock - ?`
    4. Commit

### 💾 Database Connectivity
- Use `com.jstock.db.DBUtil.getConnection()` for all database operations.
- Avoid persistent connections; always use try-with-resources.

### 🌐 UI Layer
- All views are standard JSPs in `/src/main/webapp/views/`.
- Navigation is handled by Server-Side redirects (`resp.sendRedirect`) or forwardings.

## 🧪 Verification Flow
To verify the system integrity, an agent should:
1. Navigate to `/products?action=add` and add a test product.
2. Navigate to `/invoices?action=create` and bill that product.
3. Check the stock in `inventory_list.jsp` to ensure the deduction occurred.

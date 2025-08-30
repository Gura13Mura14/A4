const express = require("express");
const path = require("path");
const fs = require("fs");

const app = express();
app.use(express.json()); // لمعالجة JSON
app.use(express.urlencoded({ extended: true })); // لمعالجة form data

// مجلدات static
const OUT_DIR = path.join(__dirname, "../setup.out");
app.use("/pages", express.static(path.join(OUT_DIR, "pages")));
app.use("/assets", express.static(path.join(OUT_DIR, "assets")));

app.get("/", (req, res) => {
  res.redirect("/pages/product-list.html");
});

// هنا تضيف POST route للـ save
app.post("/save", (req, res) => {
  const product = req.body;
  console.log("Received product:", product);

  // هنا تخزن المنتج في ملف JSON مثلا
  const DATA_FILE = path.join(__dirname, "products.json");
  let products = [];
  if (fs.existsSync(DATA_FILE)) {
    products = JSON.parse(fs.readFileSync(DATA_FILE));
  }
  products.push(product);
  fs.writeFileSync(DATA_FILE, JSON.stringify(products, null, 2));

  res.json({ status: "ok", product });
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
  console.log("Server running on http://localhost:" + PORT);
});

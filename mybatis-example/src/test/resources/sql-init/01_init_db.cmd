chcp 65001
rem 实际开发中不要添加密码，不安全
rem mysql -u root -p12345678 -e "create database if not exists example_abc;"
mysql -u root -p12345678 < 01_init_db.sql;
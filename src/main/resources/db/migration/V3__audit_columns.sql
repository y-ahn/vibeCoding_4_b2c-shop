-- BaseEntity(@CreatedBy / @LastModifiedBy)를 상속하는 members, products 테이블에 감사 컬럼 추가
ALTER TABLE members  ADD COLUMN created_by BIGINT NULL, ADD COLUMN updated_by BIGINT NULL;
ALTER TABLE products ADD COLUMN created_by BIGINT NULL, ADD COLUMN updated_by BIGINT NULL;

-- DigitalProduct(SINGLE_TABLE 상속)의 전용 컬럼
ALTER TABLE products ADD COLUMN download_url VARCHAR(500) NULL;

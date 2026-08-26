INSERT INTO tenants (
    name,
    document,
    contact_email,
    contact_phone,
    contact_name,
    status
)
SELECT
    format('Tenant %s', n),
    lpad((10000000000000 + n)::text, 14, '0'),
    format('tenant%1$s@empresa.com', n),
    format('+55%010s', n),
    format('Contato Tenant %s', n),
    CASE (1 + floor(random() * 4)::int)
        WHEN 1 THEN 'ACTIVE'::tenant_status
        WHEN 2 THEN 'INACTIVE'::tenant_status
        WHEN 3 THEN 'PENDING'::tenant_status
        ELSE 'SUSPENDED'::tenant_status
    END
FROM generate_series(1, 100) AS n;

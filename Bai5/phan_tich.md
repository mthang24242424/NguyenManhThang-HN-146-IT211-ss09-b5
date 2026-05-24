# Phan tich JSON log va Text log

## 1. JSON log de parse va tim kiem hon Text log

JSON log co cau truc ro rang theo tung field nhu `timestamp`, `level`, `logger`, `message`, `requestId`, `errorCode`. Khi day len ELK hoac Datadog, he thong monitor co the parse truc tiep cac field nay de filter, search, aggregate va ve dashboard. Voi Text log, cac thong tin thuong nam trong mot chuoi dai nen phai viet regex de tach du lieu, de sai va kho bao tri khi format log thay doi.

## 2. JSON log giu ngu canh tot hon cho truy vet loi

Khi moi dong log deu co cac field rieng nhu `requestId`, `serviceName`, `errorCode`, `thread`, ELK/Datadog co the nhom tat ca log cua cung mot request lai voi nhau. Dieu nay giup truy vet luong xu ly nhanh hon, dac biet trong microservices. Text log thieu cau truc nen kho lien ket cac dong log, dan den viec tim loi trong nhieu service mat thoi gian hon.

Feature: Aktivasi voucher per kode (Scenario Outline)

	Background:
		Given: pengguna membuka halaman "https://serverjogja.xcodehoster.id/cgi-bin/form.sh"
		And pengguna mengisi data form:
			|	namadomain	| cilestri.									|
			|	name				|	cilestri									|
			|	password		|	62kjOeIB818OSR/Yuf6W0g==	|
			|	email				|	rikofirnando73@yahoo.com	|
			|	wa					|	089629678468							|
			
	@kode-diuji
	Scenario Outline: Mencoba aktivasi dengan kode tertentu
		When pengguna memasukan kode aktivasi "<kode>" dan submit
		Then jika muncul pesan "Kode voucher tersebut sudah digunakan" maka kembali ke halaman sebelumnya
		And jika tidak muncul, maka aktivasi dinyatakan berhasil
		
		Examples:
			|	kode			|
			|	W41y3Zy0	|
			|	wmEE1WhA	|
			| mDKncOYx	|
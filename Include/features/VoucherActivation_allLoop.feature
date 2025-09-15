Feature: Aktivasi voucher dengan mencoba semua kode sampai ada yang berhasil

	Background:
		Given User opens page "https://serverjogja.xcodehoster.id/cgi-bin/form.sh"
	Scenario: Pengguna form dasar lalu mencoba semua kode dari Data File activation_codes
		And User mengisi data dasar:
			|	domainname	|	cilestri.									|
			|	name				|	cilestri									|
			|	password		|	62kjOeIB818OSR/Yuf6W0g==	|
			|	email				|	rikofirnando73@yahoo.com	|
			|	wa					|	089629678468							|
		When pengguna mencoba semua kode dari data file "activation_codes"
		Then setidaknya satu kode berhasil dipakai atau semua sudah digunakan
Observation Question
1. What is the root node in this program?
> Start Build, karena dia adalah node paling pertama dan paling atas,  dimana Start Build sudah tidak punya parent.
2. Which nodes are leaf nodes?
> Armor Plate, karena dia sudah tidak punya node atau child lagi di bawahnya (Armor Plate paling bawah jadi otomatis dia jadi leaf).
3. Why is children stored as a List<ItemNode> instead of a single variable?
> Karena setiap node bisa memiliki lebih dari satu child. Misalnya Brute Force punya 3 child sekaligus (Ares Belt, Hero's Ring, Leather Jerkin). Kalau disimpan sebagai single variable, dia hanya bisa menyimpan satu child saja.
4. What is the difference between a linear structure and a tree structure in this example?
> Tree structure dia bercabang, dimana setiap node bisa punya node lagi di bawahnya (bisa bercabang). Sedangkan linear structure dia hanya 1 arah, kayak array atau linked list. Kalau dalam program, Start Build punya 7 cabang jadi tidak mungkin dilakukan dengan linear structure.
5. How does recursion help when working with trees?
>  Rekursi membantu dalam melihat semua cabang tree, karena semua node punya nama dan child, jadi bisa menggunakan rekursi untuk memanggil fungsi yang sama berulang kali.  
6. What path is printed when searching for Corrosion Scythe?
> Start Build -> Demon Hunter Sword -> Golden Staff -> Corrosin Scythe

Reflection
Dalam case ini, Tree lebih sesuai untuk digunakan karena item (kecuali leaf) punya komponen yang berbeda-beda(child) dan child bisa punya node lain lagi dibawahnya, jadi array tidak cocok untuk digunakan karena besifat linear sehingga tidak bisa merepresentasikan percabangan. Dalam program ini, bagian yang membantu saya dalam memahami tentang rekursi adalah dimethod printTree sama printAllBuildPaths, karena didalam method ini, terlihat bahwa rekursi bekerja dengan memanggil dirinya sendiri dan berhenti sampai kondisi yang sudah di tentukan tercapai. Adapun tantangan yang saya hadapi adalah dibagian path.remove(path.size() -1). Saya harus memahami bagaimana method ini bekerja, yang ternyata cara kerjanya dia menghapus nama node dari list setelah dikunjungi supaya path tidak tercamput saat berpindah ke cabang lain. Saya juga bingung untuk memahami urutan eksekusi rekursinya.
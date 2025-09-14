@import com.generation.ripasso14settembre.model.entities.Book
@import java.util.List
@import java.util.Map

@param String titoloStampa
@param List<Book> books
@param Map<String,List<Integer>> tabelline

<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<body>
    <h1>${titoloStampa}</h1>
    @for(Book b:books)
        <h2>${b.getAuthor()} - ${b.getTitle()}</h2>
    @endfor
-------------------------------------------------------------------
    <h1>Tabelline</h1>
    @for(String key:tabelline.keySet())
        <p>
            Tabellina del ${key}:
            @for(Integer i:tabelline.get(key))
                ${i} -
            @endfor
        </p>
    @endfor

</body>
</html>
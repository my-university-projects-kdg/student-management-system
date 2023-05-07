const pageNumber = 0, defaultSortingField = 'id', defaultSortingDirection = 'DESC';
let previousPage, nextPage, sortingDirection = 'DESC', sortingField = 'id', currentPage;

function displayPageable(pageable, totalElements, totalPages) {
    previousPage = pageable.pageNumber - 1;
    if (previousPage < 0) {
        previousPage = 0;
    }
    nextPage = pageable.pageNumber + 1;
    if (nextPage > totalPages) {
        nextPage = totalPages;
    }
    var html = '<button onclick="getUsers(\'' + previousPage + '\',\'' + defaultSortingField + '\',\'' + defaultSortingDirection + '\')">Previous</button>' +
        '<button onclick="getUsers(\'' + nextPage + '\',\'' + defaultSortingField + '\',\'' + defaultSortingDirection + '\')">Next</button>' +
        '<br><span>' + pageable.offset + ' of ' + totalElements + ' elements</span>';
    document.getElementById("pageable_div_id").innerHTML = html;
}

function sort(field) {
    if (sortingDirection === 'ASC') {
        sortingDirection = 'DESC';
    } else {
        sortingDirection = 'ASC';
    }
    getUsers(currentPage, field, sortingDirection);
}


function getUsers(page, sortingField, sortingDirection) {
    var pageSize = document.getElementById("page_size_id").value;
    if (page == null) {
        page = pageNumber;
    }
    if (sortingField == null) {
        sortingField = defaultSortingField;
    }
    if (sortingDirection == null) {
        sortingDirection = defaultSortingDirection
    }

    $.get("http://localhost:8080/getUsers?page=" + page + "&size=" + pageSize + "&sortingField=" + sortingField + "&sortingDirection=" + sortingDirection, function (data, status) {
        console.log(data);
        var html = '<tr>\n' +
            '        <th onclick="sort(\'' + 'id' + '\')">Id</th>\n' +
            '        <th onclick="sort(\'' + 'login' + '\')">Login</th>\n' +
            '        <th onclick="sort(\'' + 'age' + '\')">Age</th>\n' +
            '        <th onclick="sort(\'' + 'email' + '\')">Email</th>\n' +
            '    </tr>';

        for (var i = 0; i < data.content.length; i++) {
            html = html + '<tr>\n' +
                '        <td>' + data.content[i].id + '</td>\n' +
                '        <td>' + data.content[i].login + '</td>\n' +
                '        <td>' + data.content[i].age + '</td>\n' +
                '        <td>' + data.content[i].email + '</td>\n' +
                '    </tr>';
        }
        document.getElementById("users_table_id").innerHTML = html;
        displayPageable(data.pageable, data.totalElements, data.totalPages);
        currentPage = data.number;
    });
}

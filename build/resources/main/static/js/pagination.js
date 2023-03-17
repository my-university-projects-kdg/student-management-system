// const table = document.createElement('table');
// const thead = document.createElement('thead');
// const tbody = document.createElement('tbody');
//
// thead.innerHTML = `
//   <tr>
//     <th>ID</th>
//     <th>Name</th>
//     <th>Description</th>
//   </tr>
// `;
//
// table.appendChild(thead);
// table.appendChild(tbody);
//
// document.body.appendChild(table);
//
// function populateTable(page) {
//     fetch(`/api/courses?pageNumber=${page}`)
//         .then(response => response.json())
//         .then(data => {
//             tbody.innerHTML = '';
//
//             data.content.forEach(course => {
//                 const tr = document.createElement('tr');
//                 const td1 = document.createElement('td');
//                 const td2 = document.createElement('td');
//                 const td3 = document.createElement('td');
//
//                 td1.textContent = course.id;
//                 td2.textContent = course.name;
//                 td3.textContent = course.description;
//
//                 tr.appendChild(td1);
//                 tr.appendChild(td2);
//                 tr.appendChild(td3);
//
//                 tbody.appendChild(tr);
//             });
//         })
//         .catch(error => console.error(error));
// }
//
// fetch('/api/courses/pageSize')
//     .then(response => response.json())
//     .then(data => {
//         pageSize = data.pageSize;
//         // fetch initial page
//         populateTable(location);
//     })
//     .catch(error => console.error(error));
//
// const pagination = document.querySelector('.pagination');
// const prev = pagination.querySelector('.prev');
// const next = pagination.querySelector('.next');
//
// prev.addEventListener('click', () => {
//     if (location > 0) {
//         location--;
//         populateTable(location);
//     }
// });
//
// next.addEventListener('click', () => {
//     location++;
//     populateTable(currentPage);
// });

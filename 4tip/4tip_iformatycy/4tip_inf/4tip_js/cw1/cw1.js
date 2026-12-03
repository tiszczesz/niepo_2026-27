const contacts = [
  "Antoni Małecki tel: 23445556",
  "Anna Kowalska tel: 501234567",
  "Jan Nowak tel: 502345678",
  "Maria Wiśniewska tel: 503456789",
  "Piotr Wójcik tel: 504567890",
  "Katarzyna Kamińska tel: 505678901",
  "Tomasz Lewandowski tel: 506789012",
  "Agnieszka Zielińska tel: 507890123",
  "Michał Szymański tel: 508901234",
  "Barbara Woźniak tel: 509012345",
  "Paweł Dąbrowski tel: 510123456",
];
function renderContacts(contacts, id) {
  const htmlElem = document.querySelector("#" + id);
  let htmlList = "<ul>";
  for (const item of contacts) {
    htmlList += `<li>${item}</li>`;
  }
  htmlList += "</ul>";
  htmlElem.innerHTML = htmlList;
}
renderContacts(contacts, "contId");

document.querySelector("#search").addEventListener("input", (event) => {
  //kopiowanie tablicy
  let searchList = [...contacts];
  if (event.target.value.trim().length === 0) {
    searchList = [...contacts];
  } else {
    searchList = contacts.filter((value, index) => {
      return value.toLowerCase().includes(event.target.value.toLowerCase());
    });
  }
  //console.log(searchList);
  renderContacts(searchList, "contId");
});

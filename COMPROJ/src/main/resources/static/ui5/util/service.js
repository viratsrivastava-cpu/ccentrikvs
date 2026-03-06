sap.ui.define([], function () {

const BASE = "/api/customer";

return {

getAll: function () {

return fetch(BASE)
.then(res => res.json());

},

getById: function (id) {

return fetch(BASE + "/" + id)
.then(res => res.json());

},

save: function (data) {

return fetch(BASE, {
method: "POST",
headers: {
"Content-Type": "application/json"
},
body: JSON.stringify(data)
});

},

update: function (id, data) {

return fetch(BASE + "/" + id, {
method: "PUT",
headers: {
"Content-Type": "application/json"
},
body: JSON.stringify(data)
});

},

delete: function (id) {

return fetch(BASE + "/" + id, {
method: "DELETE"
});

}

};

});
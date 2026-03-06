sap.ui.define([
"sap/ui/core/mvc/Controller",
"customer/util/service",
"sap/ui/model/json/JSONModel"
], function (Controller, service, JSONModel) {

return Controller.extend("customer.controller.Main", {

onInit: function () {

this.onLoad();

},

getFormData: function () {

return {
name: this.byId("name").getValue(),
city: this.byId("city").getValue(),
state: this.byId("state").getValue(),
phone: this.byId("phone").getValue(),
address: this.byId("address").getValue()
};

},

onSave: function () {

let data = this.getFormData();

service.save(data)
.then(() => {
this.clearForm();
this.onLoad();
});

},

onUpdate: function () {

let id = this.byId("custId").getValue();

let data = this.getFormData();

service.update(id, data)
.then(() => {
this.clearForm();
this.onLoad();
});

},

onDelete: function () {

let id = this.byId("custId").getValue();

service.delete(id)
.then(() => {
this.clearForm();
this.onLoad();
});

},

onLoad: function () {

service.getAll()
.then(data => {

let model = new JSONModel(data);

this.getView().setModel(model);

});

},

onIdChange: function (e) {

let id = e.getSource().getValue();

if (!id) return;

service.getById(id)
.then(data => {

this.byId("name").setValue(data.name);
this.byId("city").setValue(data.city);
this.byId("state").setValue(data.state);
this.byId("phone").setValue(data.phone);
this.byId("address").setValue(data.address);

});

},

onEdit: function (e) {

let row = e.getSource()
.getParent()
.getBindingContext()
.getObject();

this.byId("custId").setValue(row.customerId);
this.byId("name").setValue(row.name);
this.byId("city").setValue(row.city);
this.byId("state").setValue(row.state);
this.byId("phone").setValue(row.phone);
this.byId("address").setValue(row.address);

},

clearForm: function () {

this.byId("custId").setValue("");
this.byId("name").setValue("");
this.byId("city").setValue("");
this.byId("state").setValue("");
this.byId("phone").setValue("");
this.byId("address").setValue("");

}

});

});
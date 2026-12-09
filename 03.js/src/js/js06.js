window.onload = function() {
    let menus = ['사과','배','바나나','딸기','수박','망고','키위','포도','오렌지'];
    let html = '<ul>'
    for (let i = 0; i < menus.length; i++) {
        let item = menus[i];
        html += '<li>'
        html += '<a href="">' + item + '</a>'
        html += '</li>'
    }
    html += '</ul>'
    const divEl = document.getElementById('output')
    divEl.innerHTML = html
}
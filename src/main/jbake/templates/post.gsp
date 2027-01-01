<%include "header.gsp"%>
	
	<%include "menu.gsp"%>
	<div id="main-block" class="container main-block">
        <div class="row title">
            <div class='page-header'>
              <h2>${content.title}</h2>
            </div>
        </div>
        <div class="row">
            <div class="col-md-12">
                <%if (content.date) {%><p><em>${content.date}</em></p><% } %>

                ${content.body}
            </div>
        </div>
    </div>
<%include "footer.gsp"%>

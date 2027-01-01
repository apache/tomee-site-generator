<%include "header.gsp"%>
	<%include "menu.gsp"%>

    <div id="main-block" class="container main-block">
        <div class="row title">
          <div class="col-md-12">
            <div class='page-header'>
              <h1>${content.title}</h1>
            </div>
          </div>
        </div>
        <div class="row">
            <%if (content.body) {%>
            <div class="col-md-12">
                ${content.body}
            </div>
            <% } %>
        </div>
    </div>
<%include "footer.gsp"%>

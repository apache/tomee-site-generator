/**
 * Turns the data in #filetree into a tree. A click shows the description in #filetreedetail.
 */
export function renderFileTree(container, detail) {
  // the page contains a JavaScript literal, not JSON
  const nodes = new Function(`return ${container.querySelector('p').textContent.trim()}`)();
  container.classList.add('filetree');
  container.parentElement.classList.add('filetree-layout');
  container.replaceChildren(list(nodes, detail));
}

function list(nodes, detail) {
  const ul = document.createElement('ul');
  ul.append(...nodes.map(node => item(node, detail)));
  return ul;
}

function item(node, detail) {
  const li = document.createElement('li');
  const button = document.createElement('button');
  const icon = document.createElement('i');
  const isFolder = Boolean(node.children?.length);

  button.type = 'button';
  icon.className = `fa fa-fw ${isFolder ? 'fa-folder-o' : 'fa-file-o'}`;
  button.append(icon, ` ${node.label}`);
  li.append(button);

  if (isFolder) {
    button.setAttribute('aria-expanded', 'false');
    li.append(list(node.children, detail));
  }

  button.addEventListener('click', () => {
    if (isFolder) {
      const open = button.getAttribute('aria-expanded') === 'false';
      button.setAttribute('aria-expanded', String(open));
      icon.className = `fa fa-fw ${open ? 'fa-folder-open-o' : 'fa-folder-o'}`;
    }
    if (node.description && detail) detail.innerHTML = node.description;
  });
  return li;
}

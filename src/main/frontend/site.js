import 'bootstrap/js/dist/collapse';
import hljs from 'highlight.js/lib/common';
import { renderFileTree } from './filetree.js';

document.querySelectorAll('pre code').forEach(block => hljs.highlightElement(block));

const fileTree = document.getElementById('filetree');
if (fileTree) renderFileTree(fileTree, document.getElementById('filetreedetail'));

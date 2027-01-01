// Collects the license texts of the bundled packages, they have to be published with the bundles.
import { readdirSync, readFileSync, writeFileSync } from 'node:fs';

const BUILD_ONLY = ['esbuild'];
const { devDependencies } = JSON.parse(readFileSync('package.json', 'utf8'));

const texts = Object.keys(devDependencies)
  .filter(name => !BUILD_ONLY.includes(name))
  .map(name => {
    const directory = `node_modules/${name}`;
    const { version, license } = JSON.parse(readFileSync(`${directory}/package.json`, 'utf8'));
    const file = readdirSync(directory).find(entry => /^licen[sc]e/i.test(entry));
    const text = file ? readFileSync(`${directory}/${file}`, 'utf8').trim() : 'See https://fontawesome.com/v4/license/';
    return `${name} ${version} (${license})\n\n${text}\n`;
  });

writeFileSync('target/jbake/assets/js/site.licenses.txt', texts.join(`\n${'-'.repeat(80)}\n\n`));

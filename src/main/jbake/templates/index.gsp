<%include "header.gsp"%>
	<%include "menu.gsp"%>
  <div id="main-block">
    <header id="intro">
        <div class="container">
            <div class="hero">
                <div class="header-text">
                    <div class="row">
                        <div class="col-md-12 text-center index-title">
                            Apache TomEE
                        </div>
                        <div class="col-md-12 text-center">
                            <h2 class="white">Now with Jakarta EE10 Support!</h2>
                        </div>
                    </div>
                    <div class="row g-0 text-start header-links">
                        <div class="col-md-3 no-padding">
                        </div>
                        <div class="col-md-3 no-padding">
                            <a href="docs.html">
                                <div class="link-block">
                                    <i class="fa fa-fw fa-book white circled-icon"></i>
                                    <div class="bottom">
                                        <h4 class="white">Documentation</h4>
                                        <h5 class="white">Learn more about Apache TomEE</h5>
                                    </div>
                                </div>
                            </a>
                        </div>
                        <div class="col-md-3 no-padding">
                            <a href="community/index.html">
                                <div class="link-block">
                                    <i class="fa fa-fw fa-users white circled-icon"></i>
                                    <div class="bottom">
                                        <h4 class="white">Community</h4>
                                        <h5 class="white">How can I contribute to TomEE?</h5>
                                    </div>
                                </div>
                            </a>
                        </div>
                        <div class="col-md-3 no-padding">
                            <a href="download.html">
                                <div class="link-block">
                                    <i class="fa fa-fw fa-download white circled-icon"></i>
                                    <div class="bottom">
                                        <h4 class="white">Downloads</h4>
                                        <h5 class="white">How can I download Apache TomEE?</h5>
                                    </div>
                                </div>
                            </a>
                        </div>
			        </div>
                </div>
            </div>
        </div>
    </header>
    <section>
		<div class="container">
			<div class="row section align-items-center justify-content-center">
                <div class="col-md-4 text-center">
                    <img class="tomee-cat" src="img/tomee-cat.svg" alt="The Apache TomEE logo, a cat baring its teeth" width="280" height="212">
                </div>
                <div class="col-md-7">
                    <p class="lead muted">Apache TomEE, pronounced “Tommy”, is a Jakarta EE application server. It extends Apache Tomcat and is assembled from a vanilla Apache Tomcat zip file. We start with Apache Tomcat, add our jars, and zip up the rest.
                        The result is Tomcat plus EE features - TomEE.</p>
                </div>
            </div>
            <div class="row d-flex section no-padding">
			<div class="col-md-6 d-flex f-column-start accented-block accent-violet f-space-between">
                    <div class="block-content">
                        <h5 class="muted">Milestone Release - Jakarta EE 11</h5>
                        <h4 class="muted">apache-tomee-11.0.0-M2</h4>
                        <p>Milestone Release, Apache TomEE 11 implements Jakarta EE 11 with MicroProfile 7.1. It runs on Java 17 or higher. Intended for evaluation only - not for production.</p>
                    </div>
                    <a class="btn btn-accent btn-primary square"  href="download.html#tomee-11"><i class="fa fa-plus"></i>Download</a>
				</div>
                <div class="col-md-6 d-flex f-column-end accented-block accent-red f-space-between">
                    <div class="block-content">
                        <h5 class="muted">Final Release - Jakarta EE 10</h5>
                        <h4 class="muted">apache-tomee-10.3.0</h4>
                        <p>Final Release, Apache TomEE 10.3 implements Jakarta EE 10 with MicroProfile 6.1. It runs on Java 17 or higher.</p>
                    </div>
                    <a class="btn btn-accent btn-primary square"  href="download.html#tomee-10"><i class="fa fa-plus"></i>Download</a>
				</div>
			</div>
            <div class="row d-flex section">  
				<div class="col-md-6 d-flex f-space-between">
                    <div class="flavours-block">
                        <div class="flavours-title">
                            Flavors
                        </div>
                        <div class="flavour flavour-plus">
                            <div class="flavour-icon">+</div>
                            <div class="flavour-content">
                                <div class="flavour-artifact">APACHE TOMEE</div>
                                <div class="flavour-identifier">PLUS</div>
                            </div>
                        </div>
                        <div class="flavour flavour-plume">
                            <div class="flavour-icon">P</div>
                            <div class="flavour-content">
                                <div class="flavour-artifact">APACHE TOMEE</div>
                                <div class="flavour-identifier">PLUME</div>
                            </div>
                        </div>
                        <div class="flavour flavour-webprofile">
                            <div class="flavour-icon">W</div>
                            <div class="flavour-content">
                                <div class="flavour-artifact">APACHE TOMEE</div>
                                <div class="flavour-identifier">WEBPROFILE</div>
                            </div>
                        </div>
                        <div class="flavour flavour-microprofile">
                            <div class="flavour-icon">M</div>
                            <div class="flavour-content">
                                <div class="flavour-artifact">APACHE TOMEE</div>
                                <div class="flavour-identifier">MICROPROFILE</div>
                            </div>
                        </div>
                    </div>
				</div>
                <div class="col-md-6 d-flex f-column-start accented-block accent-orange f-space-between">
                    <div class="block-content">
                        <h5 class="muted">What is your flavor?</h5>
                        <h4 class="muted">TomEE Flavors</h4>
                        <p>
                            Apache TomEE comes with four different flavors, Web Profile, MicroProfile, Plus and Plume. Apache TomEE Web Profile delivers Servlets, JSP, JSF, JTA, JPA, CDI, Bean Validation and EJB Lite. Apache TomEE MicroProfile adds support for MicroProfile.  Apache TomEE Plus and Plume add support for JMS, JAX-WS and more.
                        </p>
                    </div>
                    <a class="btn btn-accent btn-primary square"  href="comparison.html"><i class="fa fa-plus"></i>See Comparison</a>
				</div>
			</div>    
        </div>
    </section>
    <section class="committers-info-section">
        <div class="container">
            <div class="row">  
				<div class="col-md-3">
                    <div class="info-count">100</div>
                    <div class="info-title">Contributors</div>
				</div>
                <div class="col-md-3">
                    <div class="info-count">12k</div>
                    <div class="info-title">Coffees</div>
				</div>
                <div class="col-md-3">
                    <div class="info-count">800k</div>
                    <div class="info-title">Lines of code</div>
				</div>
                <div class="col-md-3">
                    <div class="info-count">16k</div>
                    <div class="info-title">Commits</div>
				</div>
			</div>
        </div>
    </section>
    <section>
		<div class="container">
            <div class="row d-flex section">  
				<div class="col-md-6 d-flex f-column-start accented-block accent-violet f-space-between">
                    <div class="block-content">
                        <h5 class="muted">Learn TomEE with</h5>
                        <div class="jakarta-ee-logo"></div>
                        <p>Jakarta EE, powered by participation, is focused on enabling community-driven collaboration and open innovation for the cloud. </p>
                    </div>
                    <a class="btn btn-accent btn-primary square"  href="latest/examples/"><i class="fa fa-plus"></i>Examples</a>
				</div>
                <div class="col-md-6 d-flex f-column-end accented-block accent-red f-space-between">
                    <div class="block-content">
                        <h5 class="muted">Learn TomEE with</h5>
                        <div class="microprofile-logo"></div>
                        <p>
                            MicroProfile is an open forum that optimizes Enterprise Java for a microservice architecture by innovating across multiple implementations and collaborating on common areas of interest with a goal of standardization.
                        </p>
                    </div>
                    <a class="btn btn-accent btn-primary square"  href="latest/examples/"><i class="fa fa-plus"></i>Examples</a>
				</div>
			</div>
		</div>
	</section>
  </div>
<%include "footer.gsp"%>

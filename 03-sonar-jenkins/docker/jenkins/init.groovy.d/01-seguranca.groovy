// Roda quando o Jenkins inicia: cria o admin e guarda o token do Sonar
import jenkins.model.Jenkins
import hudson.security.HudsonPrivateSecurityRealm
import hudson.security.FullControlOnceLoggedInAuthorizationStrategy
import com.cloudbees.plugins.credentials.CredentialsScope
import com.cloudbees.plugins.credentials.SystemCredentialsProvider
import com.cloudbees.plugins.credentials.domains.Domain
import org.jenkinsci.plugins.plaincredentials.impl.StringCredentialsImpl
import hudson.util.Secret

def j = Jenkins.get()

// usuario admin (senha vem do arquivo .env)
def realm = (j.securityRealm instanceof HudsonPrivateSecurityRealm) ? j.securityRealm : new HudsonPrivateSecurityRealm(false)
if (realm.getUser('admin') == null) {
    realm.createAccount('admin', System.getenv('JENKINS_ADMIN_PASSWORD'))
}
j.securityRealm = realm
def auth = new FullControlOnceLoggedInAuthorizationStrategy()
auth.allowAnonymousRead = false
j.authorizationStrategy = auth
j.save()

// token do SonarQube guardado como credencial (nao fica no Jenkinsfile)
def token = System.getenv('SONAR_TOKEN')
def store = SystemCredentialsProvider.instance.store
def jaExiste = store.getCredentials(Domain.global()).find { it.id == 'sonar-token' }
if (token && !jaExiste) {
    store.addCredentials(Domain.global(),
        new StringCredentialsImpl(CredentialsScope.GLOBAL, 'sonar-token', 'Token do SonarQube', Secret.fromString(token)))
}

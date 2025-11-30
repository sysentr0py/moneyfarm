package com.moneyfarm.data.network.service;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.authentication.ParameterBuilder;
import com.auth0.android.result.Credentials;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.data.legacy.Address;
import com.moneyfarm.data.legacy.AssetAllocation;
import com.moneyfarm.data.legacy.CityLookup;
import com.moneyfarm.data.legacy.Config;
import com.moneyfarm.data.legacy.Document;
import com.moneyfarm.data.legacy.InAppCuratedContent;
import com.moneyfarm.data.legacy.Invoice;
import com.moneyfarm.data.legacy.InvoiceDiscrepancy;
import com.moneyfarm.data.legacy.Nationality;
import com.moneyfarm.data.legacy.NewSIPPTransferIn;
import com.moneyfarm.data.legacy.Payment;
import com.moneyfarm.data.legacy.PipApplication;
import com.moneyfarm.data.legacy.PipContract;
import com.moneyfarm.data.legacy.PortfolioIdToGoalId;
import com.moneyfarm.data.legacy.RecurringPayment;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.data.legacy.SignBrokerageMandateRequest;
import com.moneyfarm.data.legacy.StaticFeesData;
import com.moneyfarm.data.legacy.TaxCountry;
import com.moneyfarm.data.legacy.Withdraw;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import com.salesforce.android.smi.network.data.domain.auth.Auth;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Geo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Headers;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

/* compiled from: MfApi.kt */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 n2\u00020\u0001:\u0001nJJ\u0010\u0002\u001a\u00020\u00032\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH'J\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\f2\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0005H'J\u0018\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0017\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a2\b\b\u0001\u0010\u001b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u000fH§@¢\u0006\u0002\u0010\u0011J\u0018\u0010\u001e\u001a\u00020\u00162\b\b\u0001\u0010\u0017\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0018J$\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u000f0\f2\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u0005H'J(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\u0018\b\u0001\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010$H'J\u0010\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\fH'J\u0010\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\fH'J\u0010\u0010)\u001a\u0004\u0018\u00010&H§@¢\u0006\u0002\u0010\u0011J\u0010\u0010*\u001a\u0004\u0018\u00010(H§@¢\u0006\u0002\u0010\u0011J\u0010\u0010+\u001a\u0004\u0018\u00010,H§@¢\u0006\u0002\u0010\u0011J\u0010\u0010-\u001a\u0004\u0018\u00010.H§@¢\u0006\u0002\u0010\u0011J\u001a\u0010/\u001a\u0002002\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H§@¢\u0006\u0002\u0010\u0018J\u000e\u00102\u001a\u000203H§@¢\u0006\u0002\u0010\u0011J\u0018\u00104\u001a\u00020\u00162\b\b\u0001\u00105\u001a\u000206H§@¢\u0006\u0002\u00107J\u000e\u00108\u001a\u000203H§@¢\u0006\u0002\u0010\u0011J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u00160:2\b\b\u0001\u0010\u0017\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0018J\u000e\u0010;\u001a\u000203H§@¢\u0006\u0002\u0010\u0011J\u0018\u0010<\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010\u000fH§@¢\u0006\u0002\u0010\u0011J\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H'J8\u0010@\u001a\u00020A2\b\b\u0001\u0010B\u001a\u00020\u00052\b\b\u0001\u0010C\u001a\u00020\u00052\u0014\b\u0001\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH§@¢\u0006\u0002\u0010EJN\u0010F\u001a\u0004\u0018\u00010G2\b\b\u0001\u0010B\u001a\u00020\u00052\b\b\u0001\u0010H\u001a\u00020\u00052\b\b\u0001\u0010I\u001a\u00020\u00052\b\b\u0001\u0010C\u001a\u00020\u00052\u0014\b\u0001\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH§@¢\u0006\u0002\u0010JJ8\u0010K\u001a\u00020A2\b\b\u0001\u0010L\u001a\u00020\u00052\b\b\u0001\u0010C\u001a\u00020\u00052\u0014\b\u0001\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH§@¢\u0006\u0002\u0010EJ:\u0010M\u001a\u0004\u0018\u00010G2\b\b\u0001\u0010L\u001a\u00020\u00052\b\b\u0001\u0010C\u001a\u00020\u00052\u0014\b\u0001\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001aH§@¢\u0006\u0002\u0010EJ\u000e\u0010N\u001a\u00020OH§@¢\u0006\u0002\u0010\u0011J\u0010\u0010P\u001a\u0004\u0018\u00010QH§@¢\u0006\u0002\u0010\u0011J\u0010\u0010R\u001a\u0004\u0018\u00010SH§@¢\u0006\u0002\u0010\u0011J2\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00160\f2\b\b\u0001\u0010U\u001a\u00020\u00052\u0018\b\u0001\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010$H'J\u0010\u0010V\u001a\u0004\u0018\u00010WH§@¢\u0006\u0002\u0010\u0011J\u001a\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\b\b\u0001\u0010Y\u001a\u00020\u0005H'J\u0010\u0010Z\u001a\u0004\u0018\u00010[H§@¢\u0006\u0002\u0010\u0011J\u001a\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\b\b\u0001\u0010]\u001a\u00020\u0005H'J(\u0010^\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u001a0\f2\b\b\u0001\u00101\u001a\u00020\u0005H'J\u0018\u0010_\u001a\u00020\u00162\b\b\u0001\u0010`\u001a\u00020aH§@¢\u0006\u0002\u0010bJ\u0018\u0010c\u001a\u00020d2\b\b\u0001\u00101\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0018J\u0018\u0010e\u001a\u00020f2\b\b\u0001\u00101\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0018J2\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H'J2\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H'J>\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u0001H'J>\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010#\u001a\u0004\u0018\u00010kH'J2\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H'J>\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u0001H'J>\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010#\u001a\u0004\u0018\u00010kH'J2\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H'J>\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u0001H'J>\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0001\u0010#\u001a\u0004\u0018\u00010kH'J2\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\f2\u0014\b\u0001\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001a2\n\b\u0001\u00101\u001a\u0004\u0018\u00010\u0005H'¨\u0006oÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/service/MfApi;", "", FirebaseAnalytics.Event.LOGIN, "Lcom/auth0/android/result/Credentials;", ParameterBuilder.GRANT_TYPE_KEY, "", "username", "password", Auth.DEVELOPER_NAME, "clientSecret", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConfig", "Lretrofit2/Call;", "Lcom/moneyfarm/data/legacy/Config;", "getRecurringPayments", "", "Lcom/moneyfarm/data/legacy/RecurringPayment;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAddressesForPostCode", "Lcom/moneyfarm/data/legacy/Address$AddressList;", "postCode", "deleteRecurringPayment", "", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioSuggestionRules", "", "product", "withdraws", "Lcom/moneyfarm/data/legacy/Withdraw;", "cancelWithdraw", "cityLookup", "Lcom/moneyfarm/data/legacy/CityLookup;", Geo.JsonKeys.CITY, "otpRequest", SentryLogEvent.JsonKeys.BODY, "", "getNationalities", "Lcom/moneyfarm/data/legacy/Nationality$Response;", "getTaxResidencies", "Lcom/moneyfarm/data/legacy/TaxCountry$Response;", "getSuspendNationalities", "getSuspendTaxResidencies", "getPipSignatureDocumentUrl", "Lcom/moneyfarm/data/legacy/PipContract;", "getPipSignatureDocumentState", "Lcom/moneyfarm/data/legacy/PipApplication;", "getAssetAllocation", "Lcom/moneyfarm/data/legacy/AssetAllocation;", "url", "getSippTransfersIn", "Lcom/moneyfarm/data/legacy/SIPPTransferIn$Response;", "addSippTransfersIn", "sippTransfer", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "(Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippTransfersInCurrentSession", "deleteSippTransferIn", "Lretrofit2/Response;", "submitSippTransfersIn", "getDocuments", "Lcom/moneyfarm/data/legacy/Document;", "getDocumentFile", "Lokhttp3/ResponseBody;", "getWizardFlows", "Lcom/moneyfarm/data/legacy/Wizard;", "wizardId", "variation", "queryParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWizardStep", "Lcom/moneyfarm/data/legacy/WizardStep;", "flowId", AddPensionActivity.STEP_ID, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWizardFlowsLocal", "localUrl", "getWizardStepLocal", "portfolioIdToGoalId", "Lcom/moneyfarm/data/legacy/PortfolioIdToGoalId$Response;", "payments", "Lcom/moneyfarm/data/legacy/Payment$Payments;", "getCuratedContents", "Lcom/moneyfarm/data/legacy/InAppCuratedContent$Response;", "patchCuratedContent", "uuid", "getInvoices", "Lcom/moneyfarm/data/legacy/Invoice$Response;", "getInvoiceFile", "invoiceId", "getChargedDiscrepancies", "Lcom/moneyfarm/data/legacy/InvoiceDiscrepancy$Response;", "getChargedDiscrepancyFile", "discrepancyId", "getSmithersStrings", "signBrokerageMandate", "request", "Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;", "(Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStaticFees", "Lcom/moneyfarm/data/legacy/StaticFeesData;", "getModelPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "genericGET", "headers", "genericDELETE", "genericPOST", "Lokhttp3/RequestBody;", "genericPATCH", "genericPUT", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface MfApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String OAUTH_TOKEN_URL = "auth";

    @POST("client/me/portfolios/sipp/transfersIn")
    Object addSippTransfersIn(@Body NewSIPPTransferIn newSIPPTransferIn, Continuation<? super Unit> continuation);

    @DELETE("client/me/pendingWithdrawal/{id}")
    Object cancelWithdraw(@Path("id") String str, Continuation<? super Unit> continuation);

    @GET("client/me/cityLookup")
    Call<List<CityLookup>> cityLookup(@Query("city") String city);

    @DELETE("client/me/recurringPayments/{id}")
    Object deleteRecurringPayment(@Path("id") String str, Continuation<? super Unit> continuation);

    @DELETE("client/me/portfolios/sipp/transfersIn/{id}")
    Object deleteSippTransferIn(@Path("id") String str, Continuation<? super Response<Unit>> continuation);

    @DELETE
    Call<ResponseBody> genericDELETE(@HeaderMap Map<String, String> headers, @Url String url);

    @GET
    Call<ResponseBody> genericGET(@HeaderMap Map<String, String> headers, @Url String url);

    @PATCH
    Call<ResponseBody> genericPATCH(@HeaderMap Map<String, String> headers, @Url String url);

    @PATCH
    Call<ResponseBody> genericPATCH(@HeaderMap Map<String, String> headers, @Url String url, @Body Object body);

    @PATCH
    Call<ResponseBody> genericPATCH(@HeaderMap Map<String, String> headers, @Url String url, @Body RequestBody body);

    @POST
    Call<ResponseBody> genericPOST(@HeaderMap Map<String, String> headers, @Url String url);

    @POST
    Call<ResponseBody> genericPOST(@HeaderMap Map<String, String> headers, @Url String url, @Body Object body);

    @POST
    Call<ResponseBody> genericPOST(@HeaderMap Map<String, String> headers, @Url String url, @Body RequestBody body);

    @PUT
    Call<ResponseBody> genericPUT(@HeaderMap Map<String, String> headers, @Url String url);

    @PUT
    Call<ResponseBody> genericPUT(@HeaderMap Map<String, String> headers, @Url String url, @Body Object body);

    @PUT
    Call<ResponseBody> genericPUT(@HeaderMap Map<String, String> headers, @Url String url, @Body RequestBody body);

    @GET("client/postcode/{code}")
    Call<Address.AddressList> getAddressesForPostCode(@Path("code") String postCode);

    @GET
    Object getAssetAllocation(@Url String str, Continuation<? super AssetAllocation> continuation);

    @GET("chargedDiscrepancies")
    Object getChargedDiscrepancies(Continuation<? super InvoiceDiscrepancy.Response> continuation);

    @GET("chargedDiscrepancies/{discrepancyId}/pdf")
    Call<ResponseBody> getChargedDiscrepancyFile(@Path("discrepancyId") String discrepancyId);

    @GET("client/config")
    Call<Config> getConfig();

    @GET("curatedContents")
    Object getCuratedContents(Continuation<? super InAppCuratedContent.Response> continuation);

    @GET
    Call<ResponseBody> getDocumentFile(@Url String url);

    @GET("client/me/documents")
    Object getDocuments(Continuation<? super List<Document>> continuation);

    @GET("invoices/{invoiceId}/pdf")
    Call<ResponseBody> getInvoiceFile(@Path("invoiceId") String invoiceId);

    @GET("invoices")
    Object getInvoices(Continuation<? super Invoice.Response> continuation);

    @GET
    Object getModelPortfolioBreakdown(@Url String str, Continuation<? super ModelPortfolioBreakdownEntity> continuation);

    @GET("/citizenships")
    Call<Nationality.Response> getNationalities();

    @GET("pip/applications/current")
    Object getPipSignatureDocumentState(Continuation<? super PipApplication> continuation);

    @GET("pip/applications/current/signatureDocument")
    Object getPipSignatureDocumentUrl(Continuation<? super PipContract> continuation);

    @GET("client/me/recurringPayments")
    Object getRecurringPayments(Continuation<? super List<RecurringPayment>> continuation);

    @GET("client/me/portfolios/sipp/transfersIn")
    Object getSippTransfersIn(Continuation<? super SIPPTransferIn.Response> continuation);

    @GET("client/me/portfolios/sipp/transfersIn/currentSession")
    Object getSippTransfersInCurrentSession(Continuation<? super SIPPTransferIn.Response> continuation);

    @Headers({"needsAuth: false"})
    @GET
    Call<Map<String, String>> getSmithersStrings(@Url String url);

    @GET
    Object getStaticFees(@Url String str, Continuation<? super StaticFeesData> continuation);

    @GET("/citizenships")
    Object getSuspendNationalities(Continuation<? super Nationality.Response> continuation);

    @GET("/taxResidencies")
    Object getSuspendTaxResidencies(Continuation<? super TaxCountry.Response> continuation);

    @GET("/taxResidencies")
    Call<TaxCountry.Response> getTaxResidencies();

    @GET("client/me/wizards/{wizardId}/flows")
    Object getWizardFlows(@Path("wizardId") String str, @Query("variation") String str2, @QueryMap Map<String, String> map, Continuation<? super Wizard> continuation);

    @GET
    Object getWizardFlowsLocal(@Url String str, @Query("variation") String str2, @QueryMap Map<String, String> map, Continuation<? super Wizard> continuation);

    @GET("client/me/wizards/{wizardId}/flows/{flowId}/steps/{stepId}")
    Object getWizardStep(@Path("wizardId") String str, @Path("flowId") String str2, @Path("stepId") String str3, @Query("variation") String str4, @QueryMap Map<String, String> map, Continuation<? super WizardStep> continuation);

    @GET
    Object getWizardStepLocal(@Url String str, @Query("variation") String str2, @QueryMap Map<String, String> map, Continuation<? super WizardStep> continuation);

    @FormUrlEncoded
    @POST("auth")
    Object login(@Field("grant_type") String str, @Field("username") String str2, @Field("password") String str3, @Field("client_id") String str4, @Field("client_secret") String str5, Continuation<? super Credentials> continuation);

    @POST("client/me/otpRequest")
    Call<Unit> otpRequest(@Body Map<String, Object> body);

    @PATCH("curatedContents/{uuid}")
    Call<Unit> patchCuratedContent(@Path("uuid") String uuid, @Body Map<String, Object> body);

    @GET("payments")
    Object payments(Continuation<? super Payment.Payments> continuation);

    @GET("portfolioid-to-goalid-mapping")
    Object portfolioIdToGoalId(Continuation<? super PortfolioIdToGoalId.Response> continuation);

    @GET("products/{product}/suggestionRules")
    Object portfolioSuggestionRules(@Path("product") String str, Continuation<? super Map<String, ? extends Object>> continuation);

    @POST("brokerageMandates")
    Object signBrokerageMandate(@Body SignBrokerageMandateRequest signBrokerageMandateRequest, Continuation<? super Unit> continuation);

    @POST("client/me/portfolios/sipp/transfersIn/currentSession/submit")
    Object submitSippTransfersIn(Continuation<? super SIPPTransferIn.Response> continuation);

    @GET("client/me/withdrawalList")
    Object withdraws(Continuation<? super List<Withdraw>> continuation);

    /* compiled from: MfApi.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/network/service/MfApi$Companion;", "", "<init>", "()V", "OAUTH_TOKEN_URL", "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String OAUTH_TOKEN_URL = "auth";

        private Companion() {
        }
    }
}

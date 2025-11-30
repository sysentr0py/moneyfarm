package com.moneyfarm.data.network.client;

import android.app.Activity;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.BuildConfig;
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
import com.moneyfarm.data.network.AbsMfClient;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.network.service.MfApi;
import com.moneyfarm.data.publicApi.ModelPortfolioBreakdownEntity;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.sections.pension.add.AddPensionActivity;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Geo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;

/* compiled from: MfClient.kt */
@Metadata(d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 z2\u00020\u0001:\u0001zB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0010\u001a\u00020\u00112\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u0013J$\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00162\u0006\u0010\u0019\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ*\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00160\u001c2\u0006\u0010\u0019\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ,\u0010#\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010%\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u0013J\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u001eH\u0086@¢\u0006\u0002\u0010 J\u0016\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ4\u0010+\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010,\u001a\u0004\u0018\u00010\u00172\u0018\u0010\u0012\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010-\u0018\u00010\u001e\u0018\u00010\u0013J6\u0010.\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010/\u001a\u0004\u0018\u00010\u00172\b\u00100\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0013J\"\u00101\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u000102\u0018\u00010\u0013J\"\u00103\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u00010\u0013J\u0016\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u001cH\u0086@¢\u0006\u0002\u0010 J\u0016\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u001cH\u0086@¢\u0006\u0002\u0010 J \u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u001c2\b\u0010;\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010 J\u0016\u0010>\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0086@¢\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u00020=H\u0086@¢\u0006\u0002\u0010 J\u0016\u0010C\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010D\u001a\u00020=H\u0086@¢\u0006\u0002\u0010 J\u0018\u0010E\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010F\u0018\u00010\u001eH\u0086@¢\u0006\u0002\u0010 J,\u0010G\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010;\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013JD\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\u001c2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010K\u001a\u00020L2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010N\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010OJV\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\u001c2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010K\u001a\u00020L2\u0006\u0010R\u001a\u00020\u00172\u0006\u0010S\u001a\u00020\u00172\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010N\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0002\u0010TJ\u001a\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0\u001e0\u001cH\u0086@¢\u0006\u0002\u0010 J\u0010\u0010W\u001a\u0004\u0018\u00010XH\u0086@¢\u0006\u0002\u0010 J\u001c\u0010Y\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020Z\u0018\u00010\u001e0\u001cH\u0086@¢\u0006\u0002\u0010 JB\u0010[\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\\\u001a\u00020\u00172\u0016\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0018\u00010^2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0013J\u0010\u0010_\u001a\u0004\u0018\u00010`H\u0086@¢\u0006\u0002\u0010 J*\u0010a\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010b\u001a\u00020\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013J\u0010\u0010c\u001a\u0004\u0018\u00010dH\u0086@¢\u0006\u0002\u0010 J*\u0010e\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010f\u001a\u00020\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013J@\u0010g\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010h\u001a\u00020\u00172\u0006\u0010i\u001a\u00020\u00172\u001e\u0010\u0012\u001a\u001a\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016\u0018\u00010\u0013J\u0016\u0010j\u001a\u00020\u00112\u0006\u0010k\u001a\u00020lH\u0086@¢\u0006\u0002\u0010mJ\u0016\u0010n\u001a\u00020o2\u0006\u0010;\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010p\u001a\u00020q2\u0006\u0010;\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u001aJ@\u0010r\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010;\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013J@\u0010t\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010;\u001a\u0004\u0018\u00010\u00172\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013JJ\u0010u\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010;\u001a\u0004\u0018\u00010\u00172\b\u0010]\u001a\u0004\u0018\u00010\u00182\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013JJ\u0010v\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010;\u001a\u0004\u0018\u00010\u00172\b\u0010]\u001a\u0004\u0018\u00010\u00182\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013JJ\u0010w\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010\t2\u0012\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00162\b\u0010;\u001a\u0004\u0018\u00010\u00172\b\u0010]\u001a\u0004\u0018\u00010\u00182\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010H\u0018\u00010\u0013J(\u0010x\u001a\u00020\u00112\u001e\u0010y\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bj\u0004\u0018\u0001`\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0006\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006{"}, d2 = {"Lcom/moneyfarm/data/network/client/MfClient;", "Lcom/moneyfarm/data/network/AbsMfClient;", "api", "Lcom/moneyfarm/data/network/service/MfApi;", "<init>", "(Lcom/moneyfarm/data/network/service/MfApi;)V", "_errorFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlin/Pair;", "Landroid/app/Activity;", "Lcom/moneyfarm/data/network/model/MfError;", "Lcom/moneyfarm/data/network/model/ClientError;", "errorFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getErrorFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "getConfig", "", "callback", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "Lcom/moneyfarm/data/legacy/Config;", "portfolioSuggestionRules", "", "", "", "product", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioSuggestionRulesLegacy", "Lcom/moneyfarm/data/utils/ApiResult;", "getRecurringPayments", "", "Lcom/moneyfarm/data/legacy/RecurringPayment;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecurringPayment", "recurringPaymentId", "getAddressesForPostCode", "activity", "postcode", "Lcom/moneyfarm/data/legacy/Address$AddressList;", "getWithdraws", "Lcom/moneyfarm/data/legacy/Withdraw;", "cancelWithdraw", "id", "cityLookup", Geo.JsonKeys.CITY, "Lcom/moneyfarm/data/legacy/CityLookup;", "otpRequest", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "password", "getNationalities", "Lcom/moneyfarm/data/legacy/Nationality$Response;", "getTaxResidencies", "Lcom/moneyfarm/data/legacy/TaxCountry$Response;", "getPipSignatureDocumentUrl", "Lcom/moneyfarm/data/legacy/PipContract;", "getPipSignatureDocumentState", "Lcom/moneyfarm/data/legacy/PipApplication;", "getAssetAllocation", "Lcom/moneyfarm/data/legacy/AssetAllocation;", "url", "getSippTransfersIn", "Lcom/moneyfarm/data/legacy/SIPPTransferIn$Response;", "addSippTransfersIn", "sippTransfer", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "(Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippTransfersInCurrentSession", "deleteSippTransferIn", "submitSippTransfersIn", "getDocuments", "Lcom/moneyfarm/data/legacy/Document;", "getDocumentFile", "Lokhttp3/ResponseBody;", "getWizardFlows", "Lcom/moneyfarm/data/legacy/Wizard;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "queryParams", "userId", "(Landroid/app/Activity;Lcom/moneyfarm/data/legacy/Wizard$Type;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWizardStep", "Lcom/moneyfarm/data/legacy/WizardStep;", "flowId", AddPensionActivity.STEP_ID, "(Landroid/app/Activity;Lcom/moneyfarm/data/legacy/Wizard$Type;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "portfolioIdToGoalId", "Lcom/moneyfarm/data/legacy/PortfolioIdToGoalId;", "payments", "Lcom/moneyfarm/data/legacy/Payment$Payments;", "getCuratedContents", "Lcom/moneyfarm/data/legacy/InAppCuratedContent;", "patchCuratedContent", "uuid", SentryLogEvent.JsonKeys.BODY, "", "getInvoices", "Lcom/moneyfarm/data/legacy/Invoice$Response;", "getInvoiceFile", "invoiceId", "getChargedDiscrepancies", "Lcom/moneyfarm/data/legacy/InvoiceDiscrepancy$Response;", "getChargedDiscrepancyFile", "discrepancyId", "getSmithersStrings", "variant", "locale", "signBrokerageMandate", "request", "Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;", "(Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStaticFees", "Lcom/moneyfarm/data/legacy/StaticFeesData;", "getModelPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/ModelPortfolioBreakdownEntity;", "genericGET", "headers", "genericDELETE", "genericPOST", "genericPATCH", "genericPUT", "notifyError", "error", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfClient implements AbsMfClient {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String WIZARD_VARIATION = "mobile";
    private final MutableSharedFlow<Pair<Activity, MfError>> _errorFlow;
    private final MfApi api;

    public MfClient(MfApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
        this._errorFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_LATEST, 1, null);
    }

    @Override // com.moneyfarm.data.network.AbsMfClient
    public <T> Object handleApiCall(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
        return super.handleApiCall(function1, continuation);
    }

    /* compiled from: MfClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/network/client/MfClient$Companion;", "", "<init>", "()V", "WIZARD_VARIATION", "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final SharedFlow<Pair<Activity, MfError>> getErrorFlow() {
        return this._errorFlow;
    }

    public final void getConfig(MfClientManager.MFCallback<? super Config> callback) {
        this.api.getConfig().enqueue(new MfClient$getConfig$1(callback, this));
    }

    public final Object portfolioSuggestionRules(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        return this.api.portfolioSuggestionRules(str, continuation);
    }

    public final Object portfolioSuggestionRulesLegacy(String str, Continuation<? super ApiResult<? extends Map<String, ? extends Object>>> continuation) {
        return handleApiCall(new MfClient$portfolioSuggestionRulesLegacy$2(this, str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getRecurringPayments(Continuation<? super List<RecurringPayment>> continuation) {
        MfClient$getRecurringPayments$1 mfClient$getRecurringPayments$1;
        int i;
        if (continuation instanceof MfClient$getRecurringPayments$1) {
            mfClient$getRecurringPayments$1 = (MfClient$getRecurringPayments$1) continuation;
            if ((mfClient$getRecurringPayments$1.label & Integer.MIN_VALUE) != 0) {
                mfClient$getRecurringPayments$1.label -= Integer.MIN_VALUE;
                Object obj = mfClient$getRecurringPayments$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClient$getRecurringPayments$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApi mfApi = this.api;
                    mfClient$getRecurringPayments$1.label = 1;
                    obj = mfApi.getRecurringPayments(mfClient$getRecurringPayments$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return CollectionsKt.filterNotNull((Iterable) obj);
            }
        }
        mfClient$getRecurringPayments$1 = new MfClient$getRecurringPayments$1(this, continuation);
        Object obj2 = mfClient$getRecurringPayments$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClient$getRecurringPayments$1.label;
        if (i != 0) {
        }
        return CollectionsKt.filterNotNull((Iterable) obj2);
    }

    public final Object deleteRecurringPayment(String str, Continuation<? super Unit> continuation) {
        Object deleteRecurringPayment = this.api.deleteRecurringPayment(str, continuation);
        return deleteRecurringPayment == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteRecurringPayment : Unit.INSTANCE;
    }

    public final void getAddressesForPostCode(Activity activity, String postcode, MfClientManager.MFCallback<? super Address.AddressList> callback) {
        this.api.getAddressesForPostCode(postcode).enqueue(new MfClient$getAddressesForPostCode$1(activity, callback, this));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getWithdraws(Continuation<? super List<Withdraw>> continuation) {
        MfClient$getWithdraws$1 mfClient$getWithdraws$1;
        int i;
        if (continuation instanceof MfClient$getWithdraws$1) {
            mfClient$getWithdraws$1 = (MfClient$getWithdraws$1) continuation;
            if ((mfClient$getWithdraws$1.label & Integer.MIN_VALUE) != 0) {
                mfClient$getWithdraws$1.label -= Integer.MIN_VALUE;
                Object obj = mfClient$getWithdraws$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClient$getWithdraws$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApi mfApi = this.api;
                    mfClient$getWithdraws$1.label = 1;
                    obj = mfApi.withdraws(mfClient$getWithdraws$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return CollectionsKt.filterNotNull((Iterable) obj);
            }
        }
        mfClient$getWithdraws$1 = new MfClient$getWithdraws$1(this, continuation);
        Object obj2 = mfClient$getWithdraws$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClient$getWithdraws$1.label;
        if (i != 0) {
        }
        return CollectionsKt.filterNotNull((Iterable) obj2);
    }

    public final Object cancelWithdraw(String str, Continuation<? super Unit> continuation) {
        Object cancelWithdraw = this.api.cancelWithdraw(str, continuation);
        return cancelWithdraw == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cancelWithdraw : Unit.INSTANCE;
    }

    public final void cityLookup(Activity activity, String city, MfClientManager.MFCallback<? super List<CityLookup>> callback) {
        this.api.cityLookup(city).enqueue(new MfClient$cityLookup$1(activity, callback, this));
    }

    public final void otpRequest(Activity activity, String phoneNumber, String password, MfClientManager.MFCallback<? super Unit> callback) {
        Map<String, Object> mutableMapOf = MapsKt.mutableMapOf(new Pair("password", password));
        if (phoneNumber != null && phoneNumber.length() > 0) {
            mutableMapOf.put(HintConstants.AUTOFILL_HINT_PHONE_NUMBER, phoneNumber);
        }
        this.api.otpRequest(mutableMapOf).enqueue(new MfClient$otpRequest$1(activity, callback, this));
    }

    public final void getNationalities(Activity activity, MfClientManager.MFCallback<? super Nationality.Response> callback) {
        this.api.getNationalities().enqueue(new MfClient$getNationalities$1(activity, callback, this));
    }

    public final void getTaxResidencies(Activity activity, MfClientManager.MFCallback<? super TaxCountry.Response> callback) {
        this.api.getTaxResidencies().enqueue(new MfClient$getTaxResidencies$1(activity, callback, this));
    }

    public final Object getPipSignatureDocumentUrl(Continuation<? super ApiResult<PipContract>> continuation) {
        return handleApiCall(new MfClient$getPipSignatureDocumentUrl$2(this, null), continuation);
    }

    public final Object getPipSignatureDocumentState(Continuation<? super ApiResult<PipApplication>> continuation) {
        return handleApiCall(new MfClient$getPipSignatureDocumentState$2(this, null), continuation);
    }

    public final Object getAssetAllocation(String str, Continuation<? super ApiResult<AssetAllocation>> continuation) {
        return handleApiCall(new MfClient$getAssetAllocation$2(this, str, null), continuation);
    }

    public final Object getSippTransfersIn(Continuation<? super SIPPTransferIn.Response> continuation) {
        return this.api.getSippTransfersIn(continuation);
    }

    public final Object addSippTransfersIn(NewSIPPTransferIn newSIPPTransferIn, Continuation<? super Unit> continuation) {
        Object addSippTransfersIn = this.api.addSippTransfersIn(newSIPPTransferIn, continuation);
        return addSippTransfersIn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? addSippTransfersIn : Unit.INSTANCE;
    }

    public final Object getSippTransfersInCurrentSession(Continuation<? super SIPPTransferIn.Response> continuation) {
        return this.api.getSippTransfersInCurrentSession(continuation);
    }

    public final Object deleteSippTransferIn(String str, Continuation<? super Unit> continuation) {
        Object deleteSippTransferIn = this.api.deleteSippTransferIn(str, continuation);
        return deleteSippTransferIn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteSippTransferIn : Unit.INSTANCE;
    }

    public final Object submitSippTransfersIn(Continuation<? super SIPPTransferIn.Response> continuation) {
        return this.api.submitSippTransfersIn(continuation);
    }

    public final Object getDocuments(Continuation<? super List<Document>> continuation) {
        return this.api.getDocuments(continuation);
    }

    public final void getDocumentFile(Activity activity, String url, MfClientManager.MFCallback<? super ResponseBody> callback) {
        this.api.getDocumentFile(url).enqueue(new MfClient$getDocumentFile$1(activity, callback, this));
    }

    public final Object getWizardFlows(Activity activity, Wizard.Type type, Map<String, String> map, String str, Continuation<? super ApiResult<Wizard>> continuation) {
        return handleApiCall(new MfClient$getWizardFlows$2(activity, this, str, type, map, null), continuation);
    }

    public final Object getWizardStep(Activity activity, Wizard.Type type, String str, String str2, Map<String, String> map, String str3, Continuation<? super ApiResult<WizardStep>> continuation) {
        return handleApiCall(new MfClient$getWizardStep$2(activity, this, str3, type, str, str2, map, null), continuation);
    }

    public final Object portfolioIdToGoalId(Continuation<? super ApiResult<? extends List<PortfolioIdToGoalId>>> continuation) {
        return handleApiCall(new MfClient$portfolioIdToGoalId$2(this, null), continuation);
    }

    public final Object payments(Continuation<? super Payment.Payments> continuation) {
        return this.api.payments(continuation);
    }

    public final Object getCuratedContents(Continuation<? super ApiResult<? extends List<InAppCuratedContent>>> continuation) {
        return handleApiCall(new MfClient$getCuratedContents$2(this, null), continuation);
    }

    public final void patchCuratedContent(Activity activity, String uuid, Map<String, Object> body, MfClientManager.MFCallback<? super Unit> callback) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.api.patchCuratedContent(uuid, body).enqueue(new MfClient$patchCuratedContent$1(activity, callback, this));
    }

    public final Object getInvoices(Continuation<? super Invoice.Response> continuation) {
        return this.api.getInvoices(continuation);
    }

    public final void getInvoiceFile(Activity activity, String invoiceId, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(invoiceId, "invoiceId");
        this.api.getInvoiceFile(invoiceId).enqueue(new MfClient$getInvoiceFile$1(activity, callback, this));
    }

    public final Object getChargedDiscrepancies(Continuation<? super InvoiceDiscrepancy.Response> continuation) {
        return this.api.getChargedDiscrepancies(continuation);
    }

    public final void getChargedDiscrepancyFile(Activity activity, String discrepancyId, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(discrepancyId, "discrepancyId");
        this.api.getChargedDiscrepancyFile(discrepancyId).enqueue(new MfClient$getChargedDiscrepancyFile$1(activity, callback, this));
    }

    public final void getSmithersStrings(Activity activity, String variant, String locale, MfClientManager.MFCallback<? super Map<String, String>> callback) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Uri build = Uri.parse(BuildConfig.i18nBaseUrl).buildUpon().appendPath(variant).appendPath(locale + ".json").build();
        MfApi mfApi = this.api;
        String uri = build.toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        mfApi.getSmithersStrings(uri).enqueue(new MfClient$getSmithersStrings$1(activity, callback, this));
    }

    public final Object signBrokerageMandate(SignBrokerageMandateRequest signBrokerageMandateRequest, Continuation<? super Unit> continuation) {
        Object signBrokerageMandate = this.api.signBrokerageMandate(signBrokerageMandateRequest, continuation);
        return signBrokerageMandate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? signBrokerageMandate : Unit.INSTANCE;
    }

    public final Object getStaticFees(String str, Continuation<? super StaticFeesData> continuation) {
        return this.api.getStaticFees(str, continuation);
    }

    public final Object getModelPortfolioBreakdown(String str, Continuation<? super ModelPortfolioBreakdownEntity> continuation) {
        return this.api.getModelPortfolioBreakdown(str, continuation);
    }

    public final void genericGET(Activity activity, Map<String, String> headers, String url, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.api.genericGET(headers, url).enqueue(new MfClient$genericGET$1(activity, callback, this));
    }

    public final void genericDELETE(Activity activity, Map<String, String> headers, String url, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.api.genericDELETE(headers, url).enqueue(new MfClient$genericDELETE$1(activity, callback, this));
    }

    public final void genericPOST(Activity activity, Map<String, String> headers, String url, Object body, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Call<ResponseBody> genericPOST;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (body instanceof RequestBody) {
            genericPOST = this.api.genericPOST(headers, url, (RequestBody) body);
        } else if (body != null) {
            genericPOST = this.api.genericPOST(headers, url, body);
        } else {
            genericPOST = this.api.genericPOST(headers, url);
        }
        genericPOST.enqueue(new MfClient$genericPOST$1(activity, callback, this));
    }

    public final void genericPATCH(Activity activity, Map<String, String> headers, String url, Object body, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Call<ResponseBody> genericPATCH;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (body instanceof RequestBody) {
            genericPATCH = this.api.genericPATCH(headers, url, (RequestBody) body);
        } else if (body != null) {
            genericPATCH = this.api.genericPATCH(headers, url, body);
        } else {
            genericPATCH = this.api.genericPATCH(headers, url);
        }
        genericPATCH.enqueue(new MfClient$genericPATCH$1(activity, callback, this));
    }

    public final void genericPUT(Activity activity, Map<String, String> headers, String url, Object body, MfClientManager.MFCallback<? super ResponseBody> callback) {
        Call<ResponseBody> genericPUT;
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (body instanceof RequestBody) {
            genericPUT = this.api.genericPUT(headers, url, (RequestBody) body);
        } else if (body != null) {
            genericPUT = this.api.genericPUT(headers, url, body);
        } else {
            genericPUT = this.api.genericPUT(headers, url);
        }
        genericPUT.enqueue(new MfClient$genericPUT$1(activity, callback, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyError(Pair<? extends Activity, MfError> error) {
        this._errorFlow.tryEmit(error);
    }
}

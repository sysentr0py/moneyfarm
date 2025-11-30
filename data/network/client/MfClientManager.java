package com.moneyfarm.data.network.client;

import android.app.Activity;
import android.app.DownloadManager;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.exifinterface.media.ExifInterface;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.jwt.Claim;
import com.auth0.android.jwt.DecodeException;
import com.auth0.android.jwt.JWT;
import com.auth0.android.result.Credentials;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.legacy.Invoice;
import com.moneyfarm.data.legacy.InvoiceDiscrepancy;
import com.moneyfarm.data.legacy.NewSIPPTransferIn;
import com.moneyfarm.data.legacy.Payment;
import com.moneyfarm.data.legacy.RecurringPayment;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.data.legacy.SignBrokerageMandateRequest;
import com.moneyfarm.data.legacy.Withdraw;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.network.AppModuleDelegator;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.network.model.PortfolioReportResponse;
import com.moneyfarm.data.network.service.MfLoginManager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.data.preferences.EnrollmentManager;
import com.moneyfarm.data.preferences.PinManager;
import com.moneyfarm.data.preferences.PlatformManager;
import com.moneyfarm.data.publicApi.Account;
import com.moneyfarm.data.publicApi.Allowance;
import com.moneyfarm.data.publicApi.Appointment;
import com.moneyfarm.data.publicApi.AppointmentCategories;
import com.moneyfarm.data.publicApi.AppointmentRequest;
import com.moneyfarm.data.publicApi.Appointments;
import com.moneyfarm.data.publicApi.AuthEnrollment;
import com.moneyfarm.data.publicApi.Benchmark;
import com.moneyfarm.data.publicApi.BenchmarkPerformanceHistory;
import com.moneyfarm.data.publicApi.ChangePortfolioModelRequest;
import com.moneyfarm.data.publicApi.CustomerPackages;
import com.moneyfarm.data.publicApi.CustomerSegment;
import com.moneyfarm.data.publicApi.ExchangeStatus;
import com.moneyfarm.data.publicApi.HistoricalAnnualizedPerformance;
import com.moneyfarm.data.publicApi.HistoryMarketPrice;
import com.moneyfarm.data.publicApi.Holdings;
import com.moneyfarm.data.publicApi.ImmediateCallback;
import com.moneyfarm.data.publicApi.ManagementFees;
import com.moneyfarm.data.publicApi.MarketFees;
import com.moneyfarm.data.publicApi.ModelPortfolio;
import com.moneyfarm.data.publicApi.ModelPortfolioComponents;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.data.publicApi.PortfolioApplicationRequest;
import com.moneyfarm.data.publicApi.PortfolioBreakdown;
import com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest;
import com.moneyfarm.data.publicApi.PortfolioMarketValueBreakdown;
import com.moneyfarm.data.publicApi.PortfolioPerformances;
import com.moneyfarm.data.publicApi.PortfolioPromotionInterests;
import com.moneyfarm.data.publicApi.PortfolioRecommendations;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsCostsAndCharges;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsExAnteSuitabilityReport;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsRequest;
import com.moneyfarm.data.publicApi.PortfolioRecommendationsSustainability;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.data.publicApi.Products;
import com.moneyfarm.data.publicApi.Provider;
import com.moneyfarm.data.publicApi.Series;
import com.moneyfarm.data.publicApi.TermsAndConditionsStatus;
import com.moneyfarm.data.publicApi.TimeFramedSeries;
import com.moneyfarm.data.publicApi.instruments.CalculateElectionOptionsRequest;
import com.moneyfarm.data.publicApi.instruments.CorporateAction;
import com.moneyfarm.data.publicApi.instruments.CorporateActionElectRequest;
import com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption;
import com.moneyfarm.data.publicApi.instruments.DetailedInstrument;
import com.moneyfarm.data.publicApi.instruments.Instrument;
import com.moneyfarm.data.publicApi.instruments.TickSizeResponse;
import com.moneyfarm.data.publicApi.lifeinsurance.CreateLifeInsuranceRequest;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceLegalRequirementsResponse;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse;
import com.moneyfarm.data.publicApi.lifeinsurance.PatchLifeInsuranceRequest;
import com.moneyfarm.data.publicApi.lifeinsurance.UpdateLifeInsuranceLegalRequirementsRequest;
import com.moneyfarm.data.publicApi.payment.BankAccount;
import com.moneyfarm.data.publicApi.payment.CreateInvestmentOrderRequest;
import com.moneyfarm.data.publicApi.payment.CreatePaymentOrderRequest;
import com.moneyfarm.data.publicApi.payment.InvestmentOrders;
import com.moneyfarm.data.publicApi.payment.PaymentOrder;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferRequest;
import com.moneyfarm.data.publicApi.pension.FindCheckTransferResponse;
import com.moneyfarm.data.publicApi.pension.NewPensionConversationMessage;
import com.moneyfarm.data.publicApi.pension.PensionConversation;
import com.moneyfarm.data.publicApi.pension.PensionConversationMessage;
import com.moneyfarm.data.publicApi.promotions.ApplyPromoResponse;
import com.moneyfarm.data.publicApi.promotions.PromotionsResponse;
import com.moneyfarm.data.publicApi.promotions.ReferralCodesResponse;
import com.moneyfarm.data.publicApi.promotions.VerifyCodeResponse;
import com.moneyfarm.data.publicApi.trading.EstimateFees;
import com.moneyfarm.data.publicApi.trading.EstimateFeesRequest;
import com.moneyfarm.data.publicApi.trading.ExAnteAcceptReportResponse;
import com.moneyfarm.data.publicApi.trading.ExAnteGenerateReportRequest;
import com.moneyfarm.data.publicApi.trading.ExAnteGenerateReportResponse;
import com.moneyfarm.data.publicApi.trading.FxRateResponse;
import com.moneyfarm.data.publicApi.trading.InstrumentTaxesRequest;
import com.moneyfarm.data.publicApi.trading.InstrumentTaxesResponse;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRules;
import com.moneyfarm.data.publicApi.trading.InstrumentTradingRulesRequest;
import com.moneyfarm.data.publicApi.trading.PromoFreeFees;
import com.moneyfarm.data.publicApi.trading.TradingCollectionsResponse;
import com.moneyfarm.data.publicApi.trading.TradingOrder;
import com.moneyfarm.data.publicApi.trading.TradingOrderCancelStatus;
import com.moneyfarm.data.publicApi.trading.TradingOrderRequest;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrder;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrderDayOfMonthRequest;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrderRequest;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrderUpdateRequest;
import com.moneyfarm.data.publicApi.trading.TradingRecurringOrdersSummary;
import com.moneyfarm.data.publicApi.trading.TradingSide;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaListResponse;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaRequest;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse;
import com.moneyfarm.data.publicApi.user.CitizenshipResponse;
import com.moneyfarm.data.publicApi.user.Consultant;
import com.moneyfarm.data.publicApi.user.Contacts;
import com.moneyfarm.data.publicApi.user.CustomerPackage;
import com.moneyfarm.data.publicApi.user.Documents;
import com.moneyfarm.data.publicApi.user.FinancialSummary;
import com.moneyfarm.data.publicApi.user.IdentificationDocument;
import com.moneyfarm.data.publicApi.user.IdentificationDocumentsResponse;
import com.moneyfarm.data.publicApi.user.InvestorProfile;
import com.moneyfarm.data.publicApi.user.LoginDetails;
import com.moneyfarm.data.publicApi.user.PersonalDetails;
import com.moneyfarm.data.publicApi.user.RequiredActionResponse;
import com.moneyfarm.data.publicApi.user.TaxResidenceResponse;
import com.moneyfarm.data.publicApi.user.User;
import com.moneyfarm.data.publicApi.user.UserSignature;
import com.moneyfarm.data.publicApi.user.UserSignaturePermissions;
import com.moneyfarm.data.publicApi.user.taxRelief.TaxReliefAgreementResponse;
import com.moneyfarm.data.publicApi.user.taxRelief.TaxReliefResponse;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.tools.DevelopmentToolsKt;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import com.rudderstack.android.sdk.core.MessageType;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Message;
import io.sentry.protocol.Response;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.apache.commons.lang3.StringUtils;

/* compiled from: MfClientManager.kt */
@Metadata(d1 = {"\u0000ü\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u0099\u00042\u00020\u0001:\u0004\u0099\u0004\u009a\u0004BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\"\u001a\u00020#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020'H\u0002J\u000e\u0010*\u001a\u00020#2\u0006\u0010&\u001a\u00020'J\b\u0010+\u001a\u00020,H\u0002J\u0006\u0010-\u001a\u00020#J\u0017\u0010.\u001a\u00020#2\b\u0010/\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0002\b0J\b\u00101\u001a\u0004\u0018\u00010,J\b\u00102\u001a\u0004\u0018\u00010,J\b\u00103\u001a\u0004\u0018\u00010,J\r\u00104\u001a\u0004\u0018\u000105¢\u0006\u0002\u00106J\u001a\u00107\u001a\u0004\u0018\u00010,2\u0006\u00108\u001a\u00020,2\u0006\u00109\u001a\u00020,H\u0002J\b\u0010:\u001a\u00020;H\u0016J\u001c\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>0=H\u0086@¢\u0006\u0002\u0010@JX\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>0=2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,2\u0006\u0010D\u001a\u00020,2\u0006\u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020;2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010,H\u0086@¢\u0006\u0002\u0010IJ,\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>0=2\u0006\u0010K\u001a\u00020,2\u0006\u0010L\u001a\u00020,H\u0086@¢\u0006\u0002\u0010MJF\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0=2\u0006\u0010K\u001a\u00020,2\b\u0010O\u001a\u0004\u0018\u00010,2\b\u0010P\u001a\u0004\u0018\u00010,2\b\u0010Q\u001a\u0004\u0018\u00010,2\b\u0010R\u001a\u0004\u0018\u00010,H\u0086@¢\u0006\u0002\u0010SJ,\u0010T\u001a\b\u0012\u0004\u0012\u00020U0=2\u0006\u0010K\u001a\u00020,2\u0006\u0010V\u001a\u00020,2\u0006\u0010W\u001a\u00020,H\u0086@¢\u0006\u0002\u0010XJ8\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0=2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,2\b\u0010Z\u001a\u0004\u0018\u00010,2\u0006\u0010[\u001a\u00020;H\u0086@¢\u0006\u0002\u0010\\J,\u0010]\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>0=2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,H\u0086@¢\u0006\u0002\u0010MJ,\u0010^\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020?\u0018\u00010>0=2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,H\u0086@¢\u0006\u0002\u0010MJ\u0016\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0=H\u0086@¢\u0006\u0002\u0010@J\u001e\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0=2\u0006\u0010B\u001a\u00020,H\u0086@¢\u0006\u0002\u0010aJ&\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0=2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,H\u0086@¢\u0006\u0002\u0010MJ6\u0010c\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0d\u0012\u0004\u0012\u00020e0d2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,H\u0086@¢\u0006\u0002\u0010MJ>\u0010f\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0d\u0012\u0004\u0012\u00020e0d2\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,2\u0006\u0010g\u001a\u00020,H\u0086@¢\u0006\u0002\u0010XJ\u001a\u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020i0>0=H\u0086@¢\u0006\u0002\u0010@J\b\u0010j\u001a\u00020,H\u0002J\u0016\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001c\u0010n\u001a\b\u0012\u0004\u0012\u00020o0>2\u0006\u0010m\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ>\u0010p\u001a\u00020q2\u0006\u0010m\u001a\u00020,2\u000e\u0010r\u001a\n\u0018\u000105j\u0004\u0018\u0001`s2\u000e\u0010t\u001a\n\u0018\u000105j\u0004\u0018\u0001`s2\u0006\u0010u\u001a\u00020,H\u0096@¢\u0006\u0002\u0010vJE\u0010w\u001a\b\u0012\u0004\u0012\u00020y0x2\u0006\u0010z\u001a\u00020,2\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|2\b\u0010~\u001a\u0004\u0018\u00010,2\b\u0010\u007f\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0003\u0010\u0080\u0001J\u001f\u0010\u0081\u0001\u001a\u00020y2\u0006\u0010z\u001a\u00020,2\u0006\u0010m\u001a\u00020,H\u0096@¢\u0006\u0002\u0010MJ0\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010>2\u0006\u0010z\u001a\u00020,2\u0006\u0010m\u001a\u00020,2\u0007\u0010&\u001a\u00030\u0084\u0001H\u0096@¢\u0006\u0003\u0010\u0085\u0001J)\u0010\u0086\u0001\u001a\u00020#2\u0006\u0010z\u001a\u00020,2\u0006\u0010m\u001a\u00020,2\u0007\u0010&\u001a\u00030\u0087\u0001H\u0096@¢\u0006\u0003\u0010\u0088\u0001J\u0018\u0010\u0089\u0001\u001a\u00020#2\u0007\u0010\u008a\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0018\u0010\u008b\u0001\u001a\u00020#2\u0007\u0010\u008c\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0016\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0016\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0016\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010xH\u0096@¢\u0006\u0002\u0010@J\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00012\u0006\u0010m\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0016\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010>H\u0096@¢\u0006\u0002\u0010@Je\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u00010x2\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010,2\r\u0010\u007f\u001a\t\u0012\u0004\u0012\u00020,0\u0099\u00012\u000e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020,0\u0099\u00012\u000e\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020,0\u0099\u0001H\u0096@¢\u0006\u0003\u0010\u009c\u0001J\u0019\u0010\u009d\u0001\u001a\u00020#2\u0007\u0010&\u001a\u00030\u009e\u0001H\u0096@¢\u0006\u0003\u0010\u009f\u0001J%\u0010 \u0001\u001a\u00030¡\u00012\u0007\u0010¢\u0001\u001a\u00020;2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0003\u0010£\u0001J\u0019\u0010¤\u0001\u001a\u00020#2\u0007\u0010&\u001a\u00030¥\u0001H\u0096@¢\u0006\u0003\u0010¦\u0001J\u0016\u0010§\u0001\u001a\t\u0012\u0005\u0012\u00030¨\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0016\u0010©\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010>H\u0096@¢\u0006\u0002\u0010@J\u001a\u0010«\u0001\u001a\u00020#2\b\u0010¬\u0001\u001a\u00030\u00ad\u0001H\u0096@¢\u0006\u0003\u0010®\u0001J\u0016\u0010¯\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0018\u0010°\u0001\u001a\u00020#2\u0007\u0010±\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0016\u0010²\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0016\u0010³\u0001\u001a\t\u0012\u0005\u0012\u00030´\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0016\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010>H\u0096@¢\u0006\u0002\u0010@J\u0019\u0010·\u0001\u001a\u00030¸\u00012\u0007\u0010¹\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0010\u0010º\u0001\u001a\u00030»\u0001H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010¼\u0001\u001a\u00030»\u0001H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010½\u0001\u001a\u00030¾\u0001H\u0096@¢\u0006\u0002\u0010@J\u0019\u0010¿\u0001\u001a\u00030¾\u00012\u0007\u0010À\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0010\u0010Á\u0001\u001a\u00030Â\u0001H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010Å\u0001\u001a\u00030Æ\u0001H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010Ç\u0001\u001a\u00030È\u0001H\u0096@¢\u0006\u0002\u0010@J(\u0010É\u0001\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0007\u0012\u0005\u0018\u00010Ë\u00010Ê\u00012\u0007\u0010Ì\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001b\u0010Í\u0001\u001a\u00030Î\u00012\b\u0010Ï\u0001\u001a\u00030Ð\u0001H\u0096@¢\u0006\u0003\u0010Ñ\u0001J\u001b\u0010Ò\u0001\u001a\u00030Î\u00012\b\u0010Ï\u0001\u001a\u00030Ð\u0001H\u0096@¢\u0006\u0003\u0010Ñ\u0001J\u0019\u0010Ó\u0001\u001a\u00030Î\u00012\u0007\u0010Ô\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0018\u0010Õ\u0001\u001a\u00030Ö\u00012\u0006\u0010z\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010×\u0001\u001a\u00030Ø\u00012\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ1\u0010Ù\u0001\u001a\u00020#2\u0007\u0010\u0098\u0001\u001a\u00020,2\u0016\u0010Ú\u0001\u001a\u0011\u0012\u0004\u0012\u00020,\u0012\u0006\u0012\u0004\u0018\u00010,0Û\u0001H\u0096@¢\u0006\u0003\u0010Ü\u0001J\u0018\u0010Ý\u0001\u001a\u00020#2\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ8\u0010Þ\u0001\u001a\u00030ß\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\r\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020,0>2\r\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020,0>H\u0096@¢\u0006\u0003\u0010â\u0001J)\u0010ã\u0001\u001a\t\u0012\u0005\u0012\u00030ä\u00010>2\u0007\u0010\u0098\u0001\u001a\u00020,2\u0007\u0010\u007f\u001a\u00030å\u0001H\u0096@¢\u0006\u0003\u0010æ\u0001J$\u0010ç\u0001\u001a\u00030ä\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\b\u0010è\u0001\u001a\u00030é\u0001H\u0096@¢\u0006\u0003\u0010ê\u0001J\"\u0010ë\u0001\u001a\u00030ä\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\u0007\u0010ì\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010MJ\u0019\u0010í\u0001\u001a\u00030»\u00012\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010î\u0001\u001a\u00030»\u00012\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ7\u0010ï\u0001\u001a\u00030»\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\u0007\u0010ð\u0001\u001a\u00020,2\b\u0010r\u001a\u0004\u0018\u00010,2\b\u0010t\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0003\u0010ñ\u0001JH\u0010ò\u0001\u001a\u00030ó\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\u0007\u0010ð\u0001\u001a\u00020,2\u0007\u0010ô\u0001\u001a\u00020,2\b\u0010r\u001a\u0004\u0018\u00010,2\u0010\u0010õ\u0001\u001a\u000b\u0012\u0005\u0012\u00030ö\u0001\u0018\u00010>H\u0096@¢\u0006\u0003\u0010÷\u0001J8\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030ù\u00010>2\u0007\u0010\u0098\u0001\u001a\u00020,2\u0007\u0010ð\u0001\u001a\u00020,2\r\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020,0>H\u0096@¢\u0006\u0003\u0010ú\u0001J-\u0010û\u0001\u001a\u00030ü\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\b\u0010r\u001a\u0004\u0018\u00010,2\b\u0010t\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010XJ4\u0010ý\u0001\u001a\u00030þ\u00012\u0010\u0010ÿ\u0001\u001a\u000b\u0012\u0004\u0012\u00020,\u0018\u00010\u0080\u00022\u000f\u0010\u0081\u0002\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>H\u0096@¢\u0006\u0003\u0010\u0082\u0002J\u0019\u0010\u0083\u0002\u001a\u00030\u0084\u00022\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0018\u0010\u0085\u0002\u001a\u00020#2\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010\u0086\u0002\u001a\u00030\u0087\u00022\u0007\u0010\u0098\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ5\u0010\u0088\u0002\u001a\t\u0012\u0005\u0012\u00030\u0089\u00020>2\r\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020,0>2\r\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u00020,0>H\u0096@¢\u0006\u0003\u0010\u008c\u0002J\u0019\u0010\u008d\u0002\u001a\u00030\u0089\u00022\u0007\u0010\u008e\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001a\u0010\u008f\u0002\u001a\u00030\u0089\u00022\u0007\u0010&\u001a\u00030\u0090\u0002H\u0096@¢\u0006\u0003\u0010\u0091\u0002JG\u0010\u0092\u0002\u001a\u00030\u0089\u00022\u0007\u0010\u008e\u0002\u001a\u00020,2\n\u0010Ì\u0001\u001a\u0005\u0018\u00010\u0093\u00022\t\u0010\u0094\u0002\u001a\u0004\u0018\u00010,2\t\u0010\u0095\u0002\u001a\u0004\u0018\u00010;2\t\u0010\u0096\u0002\u001a\u0004\u0018\u00010;H\u0096@¢\u0006\u0003\u0010\u0097\u0002J\u0018\u0010\u0098\u0002\u001a\u00020#2\u0007\u0010\u008e\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ$\u0010\u0099\u0002\u001a\u00030\u009a\u00022\u0007\u0010\u0098\u0001\u001a\u00020,2\b\u0010\u009b\u0002\u001a\u00030\u009c\u0002H\u0096@¢\u0006\u0003\u0010\u009d\u0002J$\u0010\u009e\u0002\u001a\u00030Ø\u00012\u0007\u0010\u0098\u0001\u001a\u00020,2\b\u0010\u009b\u0002\u001a\u00030\u009f\u0002H\u0096@¢\u0006\u0003\u0010 \u0002J\"\u0010¡\u0002\u001a\u00030¢\u00022\u0007\u0010£\u0002\u001a\u00020,2\u0007\u0010¤\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010MJD\u0010¥\u0002\u001a\u00030¦\u00022\u0007\u0010£\u0002\u001a\u00020,2\u0007\u0010§\u0002\u001a\u00020|2\n\u0010¨\u0002\u001a\u0005\u0018\u00010©\u00022\n\u0010ª\u0002\u001a\u0005\u0018\u00010©\u00022\u0007\u0010¤\u0002\u001a\u00020,H\u0096@¢\u0006\u0003\u0010«\u0002J#\u0010¬\u0002\u001a\u00030\u00ad\u00022\u0007\u0010®\u0002\u001a\u00020,2\u0007\u0010&\u001a\u00030¯\u0002H\u0096@¢\u0006\u0003\u0010°\u0002J\"\u0010±\u0002\u001a\u00030\u00ad\u00022\u0007\u0010®\u0002\u001a\u00020,2\u0007\u0010Ô\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010MJ8\u0010²\u0002\u001a\u00030³\u00022\u0007\u0010®\u0002\u001a\u00020,2\r\u0010´\u0002\u001a\b\u0012\u0004\u0012\u00020|0>2\r\u0010µ\u0002\u001a\b\u0012\u0004\u0012\u00020,0>H\u0096@¢\u0006\u0003\u0010â\u0001J\u0019\u0010¶\u0002\u001a\u00030·\u00022\u0007\u0010®\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0018\u0010¸\u0002\u001a\u00020#2\u0007\u0010¹\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0010\u0010º\u0002\u001a\u00030»\u0002H\u0096@¢\u0006\u0002\u0010@J\u001b\u0010¼\u0002\u001a\u00030½\u00022\b\u0010¾\u0002\u001a\u00030¿\u0002H\u0096@¢\u0006\u0003\u0010À\u0002J8\u0010Á\u0002\u001a\u0012\u0012\u0004\u0012\u00020,\u0012\u0007\u0012\u0005\u0018\u00010Ë\u00010Ê\u00012\u000b\u0010Â\u0002\u001a\u000605j\u0002`s2\t\u0010Ã\u0002\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0003\u0010Ä\u0002J\u001b\u0010Å\u0002\u001a\u00030Æ\u00022\t\u0010Ã\u0002\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010aJ\u001a\u0010Ç\u0002\u001a\u00020#2\b\u0010È\u0002\u001a\u00030É\u0002H\u0096@¢\u0006\u0003\u0010Ê\u0002J\u001a\u0010Ë\u0002\u001a\u00030Ì\u00022\u0007\u0010&\u001a\u00030Í\u0002H\u0096@¢\u0006\u0003\u0010Î\u0002Jh\u0010Ï\u0002\u001a\t\u0012\u0005\u0012\u00030Ì\u00020x2\u000f\u0010\u0098\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>2\u000e\u0010\u007f\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>2\u000e\u0010z\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>2\n\u0010Ð\u0002\u001a\u0005\u0018\u00010Ñ\u00022\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|H\u0096@¢\u0006\u0003\u0010Ò\u0002J\u0019\u0010Ó\u0002\u001a\u00030Ì\u00022\u0007\u0010Ô\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010Õ\u0002\u001a\u00030Ö\u00022\u0007\u0010Ô\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ)\u0010×\u0002\u001a\t\u0012\u0005\u0012\u00030Ö\u00020>2\u0007\u0010Ô\u0002\u001a\u00020,2\b\u0010\u007f\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010MJZ\u0010Ø\u0002\u001a\t\u0012\u0005\u0012\u00030Ù\u00020x2\u0007\u0010Ú\u0002\u001a\u00020,2\t\u0010Û\u0002\u001a\u0004\u0018\u00010,2\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|2\b\u0010~\u001a\u0004\u0018\u00010,2\u000f\u0010Ü\u0002\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>H\u0096@¢\u0006\u0003\u0010Ý\u0002JN\u0010Þ\u0002\u001a\t\u0012\u0005\u0012\u00030Ù\u00020x2\u0007\u0010ß\u0002\u001a\u00020,2\u0007\u0010Ú\u0002\u001a\u00020,2\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|2\u000f\u0010Ü\u0002\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>H\u0096@¢\u0006\u0003\u0010à\u0002J+\u0010á\u0002\u001a\u00030â\u00022\u0007\u0010Ú\u0002\u001a\u00020,2\u000f\u0010Ü\u0002\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>H\u0096@¢\u0006\u0003\u0010ã\u0002J\u0019\u0010ä\u0002\u001a\u00030å\u00022\u0007\u0010æ\u0002\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001a\u0010ç\u0002\u001a\u00030è\u00022\u0007\u0010&\u001a\u00030Í\u0002H\u0097@¢\u0006\u0003\u0010Î\u0002J\u001a\u0010é\u0002\u001a\u00030ê\u00022\u0007\u0010&\u001a\u00030ë\u0002H\u0096@¢\u0006\u0003\u0010ì\u0002J\u001a\u0010í\u0002\u001a\u00030î\u00022\u0007\u0010&\u001a\u00030ï\u0002H\u0096@¢\u0006\u0003\u0010ð\u0002J\u001a\u0010ñ\u0002\u001a\u00030ò\u00022\u0007\u0010&\u001a\u00030ó\u0002H\u0096@¢\u0006\u0003\u0010ô\u0002J\u001a\u0010õ\u0002\u001a\u00030ö\u00022\u0007\u0010&\u001a\u00030÷\u0002H\u0096@¢\u0006\u0003\u0010ø\u0002J\u0019\u0010ù\u0002\u001a\u00030ú\u00022\u0007\u0010Ô\u0001\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001a\u0010û\u0002\u001a\u00030ü\u00022\u0007\u0010&\u001a\u00030ý\u0002H\u0096@¢\u0006\u0003\u0010þ\u0002J\u0019\u0010ÿ\u0002\u001a\u00030ü\u00022\u0007\u0010\u0080\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ#\u0010\u0081\u0003\u001a\u00030ü\u00022\u0007\u0010\u0080\u0003\u001a\u00020,2\u0007\u0010&\u001a\u00030\u0082\u0003H\u0096@¢\u0006\u0003\u0010\u0083\u0003J\u0019\u0010\u0084\u0003\u001a\u00030ü\u00022\u0007\u0010\u0080\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0010\u0010\u0085\u0003\u001a\u00030\u0086\u0003H\u0096@¢\u0006\u0002\u0010@J\u001a\u0010\u0087\u0003\u001a\u00030\u0086\u00032\u0007\u0010&\u001a\u00030\u0088\u0003H\u0096@¢\u0006\u0003\u0010\u0089\u0003J\u0019\u0010\u008a\u0003\u001a\u00030ü\u00022\u0007\u0010\u0080\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010\u008b\u0003\u001a\u00030ü\u00022\u0007\u0010\u0080\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010\u008c\u0003\u001a\u00020#2\u0007\u0010&\u001a\u00030\u008d\u0003H\u0096@¢\u0006\u0003\u0010\u008e\u0003J=\u0010\u008f\u0003\u001a\u00030\u0090\u00032\n\u0010\u0091\u0003\u001a\u0005\u0018\u00010\u0092\u00032\b\u0010\u0093\u0003\u001a\u00030\u0094\u00032\u0014\u0010\u0095\u0003\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0Ê\u0001H\u0096@¢\u0006\u0003\u0010\u0096\u0003J\u0010\u0010\u0097\u0003\u001a\u00030\u0098\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010\u0099\u0003\u001a\u00030\u009a\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010\u009b\u0003\u001a\u00030\u009c\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010\u009d\u0003\u001a\u00030\u009e\u0003H\u0096@¢\u0006\u0002\u0010@J\u001b\u0010\u009f\u0003\u001a\u00030\u009e\u00032\b\u0010 \u0003\u001a\u00030\u009e\u0003H\u0096@¢\u0006\u0003\u0010¡\u0003J\u0010\u0010¢\u0003\u001a\u00030£\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010¤\u0003\u001a\u00030¥\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010¦\u0003\u001a\u00030§\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010¨\u0003\u001a\u00030©\u0003H\u0096@¢\u0006\u0002\u0010@J\u0011\u0010ª\u0003\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010@J\u0011\u0010«\u0003\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010@J\u000b\u0010¬\u0003\u001a\u0004\u0018\u00010,H\u0016J(\u0010\u00ad\u0003\u001a\t\u0012\u0005\u0012\u00030®\u00030>2\u000f\u0010¯\u0003\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010>H\u0096@¢\u0006\u0003\u0010°\u0003J\u001b\u0010±\u0003\u001a\u0005\u0018\u00010²\u00032\u0007\u0010³\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ@\u0010´\u0003\u001a\u00030µ\u00032\u000f\u0010\u007f\u001a\u000b\u0012\u0005\u0012\u00030¶\u0003\u0018\u00010>2\u0010\u0010¯\u0003\u001a\u000b\u0012\u0005\u0012\u00030·\u0003\u0018\u00010>2\n\u0010¸\u0003\u001a\u0005\u0018\u00010¹\u0003H\u0096@¢\u0006\u0003\u0010º\u0003J\u0010\u0010»\u0003\u001a\u00030¼\u0003H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010½\u0003\u001a\u00030¾\u0003H\u0096@¢\u0006\u0002\u0010@J\u0019\u0010¿\u0003\u001a\u00030À\u00032\u0007\u0010Á\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ+\u0010Â\u0003\u001a\u00030Ã\u00032\u0007\u0010Á\u0003\u001a\u00020,2\u0007\u0010Ä\u0003\u001a\u00020,2\u0007\u0010Å\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010XJ$\u0010Æ\u0003\u001a\u00030Ç\u00032\u0007\u0010¤\u0002\u001a\u00020,2\t\u0010Ú\u0002\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010MJ\u0019\u0010È\u0003\u001a\u00030É\u00032\u0007\u0010Ê\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ1\u0010Ë\u0003\u001a\t\u0012\u0005\u0012\u00030Ì\u00030>2\u000e\u0010Í\u0003\u001a\t\u0012\u0005\u0012\u00030\u0093\u00020>2\b\u0010Î\u0003\u001a\u00030Ï\u0003H\u0096@¢\u0006\u0003\u0010Ð\u0003J$\u0010Ñ\u0003\u001a\u00030Ò\u00032\u0007\u0010Á\u0003\u001a\u00020,2\b\u0010Ó\u0003\u001a\u00030Ô\u0003H\u0096@¢\u0006\u0003\u0010Õ\u0003J \u0010Ö\u0003\u001a\t\u0012\u0005\u0012\u00030×\u00030x2\b\u0010\u007f\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010aJ\u001a\u0010Ø\u0003\u001a\u00030×\u00032\u0007\u0010&\u001a\u00030Ù\u0003H\u0096@¢\u0006\u0003\u0010Ú\u0003J\u0018\u0010Û\u0003\u001a\u00020#2\u0007\u0010Ü\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0019\u0010Ý\u0003\u001a\u00030×\u00032\u0007\u0010Ü\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u0010\u0010Þ\u0003\u001a\u00030ß\u0003H\u0096@¢\u0006\u0002\u0010@J\u0019\u0010à\u0003\u001a\u00020#2\u0007\u0010&\u001a\u00030ß\u0003H\u0096@¢\u0006\u0003\u0010á\u0003J\u0019\u0010â\u0003\u001a\u00020#2\u0007\u0010&\u001a\u00030ã\u0003H\u0096@¢\u0006\u0003\u0010ä\u0003J\u0016\u0010å\u0003\u001a\t\u0012\u0005\u0012\u00030æ\u00030xH\u0096@¢\u0006\u0002\u0010@J\u0019\u0010ç\u0003\u001a\u00030æ\u00032\u0007\u0010è\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001f\u0010é\u0003\u001a\t\u0012\u0005\u0012\u00030ê\u00030x2\u0007\u0010è\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ$\u0010ë\u0003\u001a\u00030ê\u00032\u0007\u0010è\u0003\u001a\u00020,2\b\u0010ì\u0003\u001a\u00030í\u0003H\u0096@¢\u0006\u0003\u0010î\u0003J\u0010\u0010ï\u0003\u001a\u00030ð\u0003H\u0096@¢\u0006\u0002\u0010@JJ\u0010ñ\u0003\u001a\t\u0012\u0005\u0012\u00030ò\u00030x2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010,2\b\u0010\u007f\u001a\u0004\u0018\u00010,2\b\u0010z\u001a\u0004\u0018\u00010,2\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|H\u0096@¢\u0006\u0003\u0010ó\u0003J\u001a\u0010ô\u0003\u001a\u00030ò\u00032\u0007\u0010&\u001a\u00030õ\u0003H\u0096@¢\u0006\u0003\u0010ö\u0003J\"\u0010÷\u0003\u001a\u00030ò\u00032\u0006\u0010m\u001a\u00020,2\u0007\u0010&\u001a\u00030ø\u0003H\u0096@¢\u0006\u0003\u0010ù\u0003J\u0017\u0010ú\u0003\u001a\u00020#2\u0006\u0010m\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ\u001b\u0010û\u0003\u001a\u00030ü\u00032\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010aJ\u001a\u0010ý\u0003\u001a\u00020#2\b\u0010þ\u0003\u001a\u00030ÿ\u0003H\u0096@¢\u0006\u0003\u0010\u0080\u0004J\u0019\u0010\u0081\u0004\u001a\u00030\u0082\u00042\u0007\u0010Ê\u0003\u001a\u00020,H\u0096@¢\u0006\u0002\u0010aJ?\u0010\u0083\u0004\u001a\t\u0012\u0005\u0012\u00030\u0084\u00040x2\u0007\u0010\u0085\u0004\u001a\u00020,2\b\u0010{\u001a\u0004\u0018\u00010|2\b\u0010}\u001a\u0004\u0018\u00010|2\t\u0010\u0086\u0004\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0003\u0010\u0087\u0004J\u001b\u0010\u0088\u0004\u001a\u00030\u0089\u00042\b\u0010È\u0002\u001a\u00030\u008a\u0004H\u0096@¢\u0006\u0003\u0010\u008b\u0004J\u0010\u0010\u008c\u0004\u001a\u00030\u008d\u0004H\u0096@¢\u0006\u0002\u0010@J,\u0010\u008e\u0004\u001a\u00030\u008f\u00042\u0007\u0010\u0098\u0001\u001a\u00020,2\u0007\u0010\u0090\u0004\u001a\u00020,2\b\u0010z\u001a\u0004\u0018\u00010,H\u0096@¢\u0006\u0002\u0010XJ\"\u0010\u0091\u0004\u001a\u00030\u0092\u00042\u0007\u0010\u0093\u0004\u001a\u00020,2\u0007\u0010\u0094\u0004\u001a\u00020,H\u0096@¢\u0006\u0002\u0010MJ\u0010\u0010\u0095\u0004\u001a\u00030\u0096\u0004H\u0096@¢\u0006\u0002\u0010@J\u0010\u0010\u0097\u0004\u001a\u00030\u0098\u0004H\u0096@¢\u0006\u0002\u0010@R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u009b\u0004"}, d2 = {"Lcom/moneyfarm/data/network/client/MfClientManager;", "Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "refreshTokenRepository", "Lcom/moneyfarm/data/network/client/RefreshTokenRepository;", "enrollmentManager", "Lcom/moneyfarm/data/preferences/EnrollmentManager;", "platformManager", "Lcom/moneyfarm/data/preferences/PlatformManager;", "pinManager", "Lcom/moneyfarm/data/preferences/PinManager;", "appModuleDelegator", "Lcom/moneyfarm/data/network/AppModuleDelegator;", "client", "Lcom/moneyfarm/data/network/client/MfClient;", "clientApiPublic", "Lcom/moneyfarm/data/network/client/MfClientApiPublic;", "loginManager", "Lcom/moneyfarm/data/network/service/MfLoginManager;", "<init>", "(Lcom/moneyfarm/data/network/client/RefreshTokenRepository;Lcom/moneyfarm/data/preferences/EnrollmentManager;Lcom/moneyfarm/data/preferences/PlatformManager;Lcom/moneyfarm/data/preferences/PinManager;Lcom/moneyfarm/data/network/AppModuleDelegator;Lcom/moneyfarm/data/network/client/MfClient;Lcom/moneyfarm/data/network/client/MfClientApiPublic;Lcom/moneyfarm/data/network/service/MfLoginManager;)V", "getClient", "()Lcom/moneyfarm/data/network/client/MfClient;", "getClientApiPublic", "()Lcom/moneyfarm/data/network/client/MfClientApiPublic;", "clientAuth", "Lcom/auth0/android/result/Credentials;", "ioScope", "Lkotlinx/coroutines/CoroutineScope;", "getIoScope", "()Lkotlinx/coroutines/CoroutineScope;", "ioScope$delegate", "Lkotlin/Lazy;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "addHeaders", "", "builder", "Lokhttp3/Request$Builder;", "request", "Landroid/app/DownloadManager$Request;", "addAuthorizationHeaders", "downloadManagerRequest", "setHeaders", "createUserAgent", "", "logout", "setClientAuth", Response.TYPE, "setClientAuth$data_playStoreRelease", "getJWTToken", "getAccessToken", "getAccessTokenPayload", "getAccessTokenExpireAt", "", "()Ljava/lang/Long;", "getJWTStringParam", "claim", "paramName", "isLoggedIn", "", "refreshToken", "Lcom/moneyfarm/data/utils/ApiResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signUp", "email", "password", "reCaptchaToken", "platformKey", "firstName", IConstantsKt.ACCEPTED_MARKETING, "referralCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginWithOtp", "mfaToken", "otp", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mfaLogin", "recoveryCode", "otpCode", "oobCode", "bindingCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ClientData.KEY_CHALLENGE, "Lcom/moneyfarm/data/network/model/Auth0Challenge;", "challengeType", "authenticatorId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMFAAuthenticators", "enrollmentId", "generateNewToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", FirebaseAnalytics.Event.LOGIN, "loginForEnrollment", "pinLogin", "resetPassword", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestTokenForOTPRequest", "getMFAEnrollmentQRCode", "Lkotlin/Pair;", "Lcom/moneyfarm/data/network/model/Auth0Associate;", "getMFAEnrollmentSMS", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "getMFAEnrollments", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "getUserLanguage", "getInstrumentDetails", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "id", "getInstrumentTickSize", "Lcom/moneyfarm/data/publicApi/instruments/TickSizeResponse;", "getSeriesOfHistoryMarketPrice", "Lcom/moneyfarm/data/publicApi/HistoryMarketPrice;", "from", "Lcom/moneyfarm/domain/entities/DateTime;", TypedValues.TransitionType.S_TO, "frequency", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateActions", "Lcom/moneyfarm/data/publicApi/PaginateResponse;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "instrumentId", MessageType.PAGE, "", "pageSize", "sort", "status", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateAction", "calculateElectionOptions", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "electCorporateAction", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecurringPayment", "recurringPaymentId", "cancelWithdraw", "withdrawId", "getWithdrawalList", "Lcom/moneyfarm/data/legacy/Withdraw;", "getRecurringPayments", "Lcom/moneyfarm/data/legacy/RecurringPayment;", "getBankAccounts", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "getBankAccount", "getPayments", "Lcom/moneyfarm/data/legacy/Payment;", "getPaymentOrders", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "portfolioId", "", "frequencyType", "paymentMethod", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvestmentOrders", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvestmentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getManagementFees", "Lcom/moneyfarm/data/publicApi/ManagementFees;", "getSippTransfersIn", "Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "addSippTransfersIn", "sippTransfer", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "(Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippTransfersInCurrentSession", "deleteSippTransferIn", "transferId", "submitSippTransfersIn", "invoices", "Lcom/moneyfarm/data/legacy/Invoice;", "invoicesDiscrepancies", "Lcom/moneyfarm/data/legacy/InvoiceDiscrepancy;", "getAccount", "Lcom/moneyfarm/data/publicApi/Account;", "accountId", "getHistoricalMarketValueSeries", "Lcom/moneyfarm/data/publicApi/Series;", "getHistoricalNetContributionSeries", "getAllowanceISA", "Lcom/moneyfarm/data/publicApi/Allowance;", "getAllowanceJISA", "beneficiaryId", "getProducts", "Lcom/moneyfarm/data/publicApi/Products;", "getCustomerSegment", "Lcom/moneyfarm/data/publicApi/CustomerSegment;", "getCustomerPackages", "Lcom/moneyfarm/data/publicApi/CustomerPackages;", "getUserCustomerPackage", "Lcom/moneyfarm/data/publicApi/user/CustomerPackage;", "portfolioSuggestionRules", "", "", "product", "generateForeignTaxReliefDocument", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "documentType", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "(Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForeignTaxReliefDocument", "submitForeignTaxReliefDocument", "documentId", "getTaxReliefAgreements", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefAgreementResponse;", "getPortfolioDetail", "Lcom/moneyfarm/data/publicApi/Portfolio;", "updatePortfolio", Message.JsonKeys.PARAMS, "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getPortfolioPerformances", "Lcom/moneyfarm/data/publicApi/PortfolioPerformances;", "performanceTypes", "periods", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioDisinvestmentRequests", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioDisinvestmentRequests", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPortfolioDisinvestmentRequests", "disinvestmentRequestId", "getPortfolioHistoricalMarketValueSeries", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries;", "performanceType", "exclusions", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries$Exclusion;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/data/publicApi/HistoricalAnnualizedPerformance;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioMarketValueBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "getPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "portfolioIds", "", "criteria", "(Ljava/util/Collection;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioPromotionInterests", "Lcom/moneyfarm/data/publicApi/PortfolioPromotionInterests;", "createPortfolioReport", "getPortfolioReport", "Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "getActivePortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "productIds", "statuses", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "applicationId", "postPortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "(Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "Lcom/moneyfarm/data/publicApi/Product;", "portfolioName", ProductIntroRoute.ProductIntroName.IS_TRANSFER, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Product;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolioApplications", "askPortfolioRecommendations", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "payload", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePortfolioModel", "Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolio", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "modelPortfolioId", "legalEntityId", "getProjectedValues", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "years", "initialPortfolioValue", "", "monthlyContribution", "(Ljava/lang/String;ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportGenerate", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReport;", "recommendationId", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportAccept", "postRecommendationExAnteCostsAndCharges", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "periodYears", "modelPortfolioIds", "verifyRecommendationSustainability", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsSustainability;", "deleteAppointment", "appointmentId", "getAppointments", "Lcom/moneyfarm/data/publicApi/Appointments;", "bookAppointment", "Lcom/moneyfarm/data/publicApi/Appointment;", "appointmentRequest", "Lcom/moneyfarm/data/publicApi/AppointmentRequest;", "(Lcom/moneyfarm/data/publicApi/AppointmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsAvailability", "epochTime", "category", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsCategories", "Lcom/moneyfarm/data/publicApi/AppointmentCategories;", "bookImmediateCallback", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/data/publicApi/ImmediateCallback;", "(Lcom/moneyfarm/data/publicApi/ImmediateCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTradingOrder", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrder", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderById", "orderId", "cancelTradingOrderById", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderCancelStatus;", "getTradingCancellationRequest", "getTradingOrderInstrument", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "productId", "collectionId", "assetTypes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrumentDiscover", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCollections", "Lcom/moneyfarm/data/publicApi/trading/TradingCollectionsResponse;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentExchangeStatus", "Lcom/moneyfarm/data/publicApi/ExchangeStatus;", "exchangeId", "calculateMarketFees", "Lcom/moneyfarm/data/publicApi/MarketFees;", "getEstimateFees", "Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTaxes", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesResponse;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTradingRules", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportResponse;", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;", "(Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse;", "createLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLifeInsurance", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "patchLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFillLifeInsurance", "getLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse;", "updateLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAcceptLifeInsuranceProposal", "postSignLifeInsuranceApplication", "signBrokerageMandate", "Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;", "(Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWizardFlows", "Lcom/moneyfarm/data/legacy/Wizard;", "activity", "Landroid/app/Activity;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "queryParams", "(Landroid/app/Activity;Lcom/moneyfarm/data/legacy/Wizard$Type;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUser", "Lcom/moneyfarm/data/publicApi/user/User;", "getUserLoginDetails", "Lcom/moneyfarm/data/publicApi/user/LoginDetails;", "getUserConsultant", "Lcom/moneyfarm/data/publicApi/user/Consultant;", "getUserContacts", "Lcom/moneyfarm/data/publicApi/user/Contacts;", "putUserContacts", "contacts", "(Lcom/moneyfarm/data/publicApi/user/Contacts;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserPersonalDetails", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "getUserInvestorProfile", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "getUserFinancialSummary", "Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "getUserRequiredActions", "Lcom/moneyfarm/data/publicApi/user/RequiredActionResponse;", "getUserLegacyId", "getUserPlatform", "getUserJWT", "getDocuments", "Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "documentTypes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocument", "Lokhttp3/ResponseBody;", "uuid", "getUserIdentificationDocuments", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocumentsResponse;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "requestType", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromotions", "Lcom/moneyfarm/data/publicApi/promotions/PromotionsResponse;", "getPromotionsReferralCodes", "Lcom/moneyfarm/data/publicApi/promotions/ReferralCodesResponse;", "postPromotionsApplyCode", "Lcom/moneyfarm/data/publicApi/promotions/ApplyPromoResponse;", "code", "postPromotionsVerifyCode", "Lcom/moneyfarm/data/publicApi/promotions/VerifyCodeResponse;", MediaCallbackResultReceiver.KEY_COUNTRY, "partner", "getModelPortfolioComponents", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "downloadFileByUrl", "Ljava/io/InputStream;", "url", "getBenchmarks", "Lcom/moneyfarm/data/publicApi/Benchmark;", ECommerceParamNames.PRODUCTS, "currency", "Lcom/moneyfarm/data/publicApi/Benchmark$Currency;", "(Ljava/util/List;Lcom/moneyfarm/data/publicApi/Benchmark$Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory;", "timeFrameSize", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferRequests", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "postFindCheckAndTransferRequest", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "(Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFindCheckAndTransferRequest", "findCheckTransferId", "confirmFindCheckAndTransferRequest", "getUserSignature", "Lcom/moneyfarm/data/publicApi/user/UserSignature;", "postUserSignature", "(Lcom/moneyfarm/data/publicApi/user/UserSignature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postUserSignatureAddPermissions", "Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;", "(Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferConversations", "Lcom/moneyfarm/data/publicApi/pension/PensionConversation;", "postFindCheckAndTransferConversationMarkAsRead", "conversationId", "getFindCheckAndTransferConversationMessages", "Lcom/moneyfarm/data/publicApi/pension/PensionConversationMessage;", "postFindCheckAndTransferConversationMessage", "newPensionConversationMessage", "Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/data/publicApi/TermsAndConditionsStatus;", "getRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRecurringTradingOrder", "getRecurringTradingOrdersSummary", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrdersSummary;", "updateRecurringTradingOrderDayOfMonth", "updateOrderDayOfMonthRequest", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromoFreeFees", "Lcom/moneyfarm/data/publicApi/trading/PromoFreeFees;", "getProviders", "Lcom/moneyfarm/data/publicApi/Provider;", "investmentType", "searchByName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTransferIsa", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransferIsaList", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaListResponse;", "getPortfolioHoldings", "Lcom/moneyfarm/data/publicApi/Holdings;", "strategy", "getFxRate", "Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "baseCurrency", "quoteCurrency", "getUserCitizenships", "Lcom/moneyfarm/data/publicApi/user/CitizenshipResponse;", "getUserTaxResidence", "Lcom/moneyfarm/data/publicApi/user/TaxResidenceResponse;", "Companion", "MFCallback", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfClientManager implements MfClientManagerDelegate {
    private static final String CLAIM_BASIC = "https://moneyfarm.com/basic";
    public static final String HEADER_CUSTOM_TIMEOUT_SECONDS = "Custom-Client-Timeout-Sec";
    public static final String NEEDS_AUTH = "needsAuth";
    private static final String TAG;
    private final AppModuleDelegator appModuleDelegator;
    private final MfClient client;
    private final MfClientApiPublic clientApiPublic;
    private Credentials clientAuth;
    private final EnrollmentManager enrollmentManager;

    /* renamed from: ioScope$delegate, reason: from kotlin metadata */
    private final Lazy ioScope;
    private final MfLoginManager loginManager;
    private final Mutex mutex;
    private final PinManager pinManager;
    private final PlatformManager platformManager;
    private final RefreshTokenRepository refreshTokenRepository;

    /* compiled from: MfClientManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", ExifInterface.GPS_DIRECTION_TRUE, "", "onResponse", "", Response.TYPE, "(Ljava/lang/Object;)V", "onFailure", "error", "Lcom/moneyfarm/data/network/model/MfError;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface MFCallback<T> {
        void onFailure(MfError error);

        void onResponse(T response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pinLogin$lambda$9(List list) {
        return null;
    }

    public MfClientManager(RefreshTokenRepository refreshTokenRepository, EnrollmentManager enrollmentManager, PlatformManager platformManager, PinManager pinManager, AppModuleDelegator appModuleDelegator, MfClient client, MfClientApiPublic clientApiPublic, MfLoginManager loginManager) {
        Intrinsics.checkNotNullParameter(refreshTokenRepository, "refreshTokenRepository");
        Intrinsics.checkNotNullParameter(enrollmentManager, "enrollmentManager");
        Intrinsics.checkNotNullParameter(platformManager, "platformManager");
        Intrinsics.checkNotNullParameter(pinManager, "pinManager");
        Intrinsics.checkNotNullParameter(appModuleDelegator, "appModuleDelegator");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(clientApiPublic, "clientApiPublic");
        Intrinsics.checkNotNullParameter(loginManager, "loginManager");
        this.refreshTokenRepository = refreshTokenRepository;
        this.enrollmentManager = enrollmentManager;
        this.platformManager = platformManager;
        this.pinManager = pinManager;
        this.appModuleDelegator = appModuleDelegator;
        this.client = client;
        this.clientApiPublic = clientApiPublic;
        this.loginManager = loginManager;
        this.ioScope = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.data.network.client.MfClientManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CoroutineScope ioScope_delegate$lambda$0;
                ioScope_delegate$lambda$0 = MfClientManager.ioScope_delegate$lambda$0();
                return ioScope_delegate$lambda$0;
            }
        });
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        FlowKt.launchIn(FlowKt.onEach(loginManager.getOnAuthChanged(), new AnonymousClass1(null)), getIoScope());
        FlowKt.launchIn(FlowKt.onEach(clientApiPublic.getErrorFlow(), new AnonymousClass2(null)), getIoScope());
        FlowKt.launchIn(FlowKt.onEach(client.getErrorFlow(), new AnonymousClass3(null)), getIoScope());
    }

    public final MfClient getClient() {
        return this.client;
    }

    public final MfClientApiPublic getClientApiPublic() {
        return this.clientApiPublic;
    }

    static {
        Intrinsics.checkNotNullExpressionValue("MfClientManager", "getSimpleName(...)");
        TAG = "MfClientManager";
    }

    private final CoroutineScope getIoScope() {
        return (CoroutineScope) this.ioScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope ioScope_delegate$lambda$0() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    /* compiled from: MfClientManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "credentials", "Lcom/auth0/android/result/Credentials;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientManager$1", f = "MfClientManager.kt", i = {0, 0, 0}, l = {170}, m = "invokeSuspend", n = {"credentials", "currentEnrollmentId", "$i$a$-let-MfClientManager$1$1"}, s = {"L$0", "L$2", "I$0"})
    /* renamed from: com.moneyfarm.data.network.client.MfClientManager$1, reason: invalid class name */
    /* loaded from: classes9.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Credentials, Continuation<? super Unit>, Object> {
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Credentials credentials, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(credentials, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String id;
            String str;
            MfClientManager mfClientManager;
            List emptyList;
            Credentials credentials = (Credentials) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MfClientManager.this.setClientAuth$data_playStoreRelease(credentials);
                Enrollment enrollmentData = MfClientManager.this.enrollmentManager.getEnrollmentData();
                if (enrollmentData != null && (id = enrollmentData.getId()) != null) {
                    MfClientManager mfClientManager2 = MfClientManager.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(credentials);
                    this.L$1 = mfClientManager2;
                    this.L$2 = id;
                    this.I$0 = 0;
                    this.label = 1;
                    Object mFAEnrollments = mfClientManager2.getMFAEnrollments(this);
                    if (mFAEnrollments == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = id;
                    obj = mFAEnrollments;
                    mfClientManager = mfClientManager2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$2;
            mfClientManager = (MfClientManager) this.L$1;
            ResultKt.throwOnFailure(obj);
            ApiResult.Success success = obj instanceof ApiResult.Success ? (ApiResult.Success) obj : null;
            if (success == null || (emptyList = (List) success.getValue()) == null) {
                emptyList = CollectionsKt.emptyList();
            }
            List list = emptyList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) ((AuthEnrollment) it.next()).getId(), (CharSequence) str, false, 2, (Object) null)) {
                        break;
                    }
                }
            }
            mfClientManager.enrollmentManager.removeEnrollmentData();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MfClientManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006H\n"}, d2 = {"<anonymous>", "", "error", "Lkotlin/Pair;", "Landroid/app/Activity;", "Lcom/moneyfarm/data/network/model/MfError;", "Lcom/moneyfarm/data/network/model/ClientError;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientManager$2", f = "MfClientManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {836}, m = "invokeSuspend", n = {"error", "e", "$this$withLock_u24default$iv", "$completion$iv", "$i$a$-let-MfClientManager$2$1", "$i$f$withLock"}, s = {"L$0", "L$2", "L$3", "L$4", "I$0", "I$1"})
    /* renamed from: com.moneyfarm.data.network.client.MfClientManager$2, reason: invalid class name */
    /* loaded from: classes9.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends Activity, ? extends MfError>, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Activity, ? extends MfError> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends Activity, MfError>) pair, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends Activity, MfError> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MfClientManager mfClientManager;
            Mutex mutex;
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (pair != null) {
                        mfClientManager = MfClientManager.this;
                        Mutex mutex2 = mfClientManager.mutex;
                        this.L$0 = pair;
                        this.L$1 = mfClientManager;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$3 = mutex2;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        if (mutex2.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = mutex2;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) this.L$3;
                mfClientManager = (MfClientManager) this.L$1;
                ResultKt.throwOnFailure(obj);
                mfClientManager.appModuleDelegator.notifyError((Activity) pair.getFirst(), (MfError) pair.getSecond());
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    /* compiled from: MfClientManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u001e\u0010\u0002\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003j\u0004\u0018\u0001`\u0006H\n"}, d2 = {"<anonymous>", "", "error", "Lkotlin/Pair;", "Landroid/app/Activity;", "Lcom/moneyfarm/data/network/model/MfError;", "Lcom/moneyfarm/data/network/model/ClientError;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.data.network.client.MfClientManager$3", f = "MfClientManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {836}, m = "invokeSuspend", n = {"error", "error", "$this$withLock_u24default$iv", "$completion$iv", "$i$a$-let-MfClientManager$3$1", "$i$f$withLock"}, s = {"L$0", "L$2", "L$3", "L$4", "I$0", "I$1"})
    /* renamed from: com.moneyfarm.data.network.client.MfClientManager$3, reason: invalid class name */
    /* loaded from: classes9.dex */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends Activity, ? extends MfError>, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Activity, ? extends MfError> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends Activity, MfError>) pair, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends Activity, MfError> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MfClientManager mfClientManager;
            Mutex mutex;
            Pair pair = (Pair) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (pair != null) {
                        mfClientManager = MfClientManager.this;
                        mutex = mfClientManager.mutex;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$1 = mfClientManager;
                        this.L$2 = pair;
                        this.L$3 = mutex;
                        this.L$4 = SpillingKt.nullOutSpilledVariable(this);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        if (mutex.lock(null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Mutex mutex2 = (Mutex) this.L$3;
                Pair pair2 = (Pair) this.L$2;
                mfClientManager = (MfClientManager) this.L$1;
                ResultKt.throwOnFailure(obj);
                mutex = mutex2;
                pair = pair2;
                mfClientManager.appModuleDelegator.notifyError((Activity) pair.getFirst(), (MfError) pair.getSecond());
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                mutex.unlock(null);
            }
        }
    }

    static /* synthetic */ void addHeaders$default(MfClientManager mfClientManager, Request.Builder builder, DownloadManager.Request request, int i, Object obj) {
        if ((i & 1) != 0) {
            builder = null;
        }
        if ((i & 2) != 0) {
            request = null;
        }
        mfClientManager.addHeaders(builder, request);
    }

    private final void addHeaders(Request.Builder builder, DownloadManager.Request request) {
        String createUserAgent = createUserAgent();
        if (builder != null) {
            builder.header(HttpHeaders.USER_AGENT, createUserAgent);
            builder.header("x-api-version", this.appModuleDelegator.getApiVersion());
            builder.header("x-client-platform", this.appModuleDelegator.getClientPlatform());
            builder.header("origin", "https://www.moneyfarm.com");
        }
        if (request != null) {
            request.addRequestHeader(HttpHeaders.USER_AGENT, createUserAgent);
            request.addRequestHeader("x-api-version", this.appModuleDelegator.getApiVersion());
            request.addRequestHeader("x-client-platform", this.appModuleDelegator.getClientPlatform());
            request.addRequestHeader("origin", "https://www.moneyfarm.com");
        }
    }

    private final void addAuthorizationHeaders(DownloadManager.Request downloadManagerRequest) {
        Credentials credentials = this.clientAuth;
        if (credentials != null) {
            synchronized (this) {
                downloadManagerRequest.addRequestHeader("Authorization", StringsKt.trim((CharSequence) (credentials.getType() + StringUtils.SPACE + credentials.getAccessToken())).toString());
            }
        }
    }

    public final void setHeaders(DownloadManager.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        addHeaders$default(this, null, request, 1, null);
        addAuthorizationHeaders(request);
    }

    private final String createUserAgent() {
        String str = this.appModuleDelegator.appName() + " - " + this.appModuleDelegator.getVersionName() + " (" + this.appModuleDelegator.getVersionCode() + ") - Android (" + Build.VERSION.RELEASE + DomExceptionUtils.SEPARATOR + Build.BRAND + DomExceptionUtils.SEPARATOR + Build.MODEL + DomExceptionUtils.SEPARATOR + Build.MANUFACTURER + DomExceptionUtils.SEPARATOR + Build.DEVICE + ")";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final synchronized void logout() {
        this.clientAuth = null;
    }

    public final void setClientAuth$data_playStoreRelease(Credentials response) {
        String refreshToken;
        this.clientAuth = response;
        if (response == null || (refreshToken = response.getRefreshToken()) == null) {
            return;
        }
        this.refreshTokenRepository.storeRefreshToken(refreshToken);
    }

    public final String getJWTToken() {
        Credentials credentials = this.clientAuth;
        if (credentials != null) {
            return credentials.getIdToken();
        }
        return null;
    }

    public final String getAccessToken() {
        Credentials credentials = this.clientAuth;
        if (credentials != null) {
            return credentials.getAccessToken();
        }
        return null;
    }

    public final String getAccessTokenPayload() {
        String accessToken = getAccessToken();
        if (accessToken == null) {
            return null;
        }
        List split$default = StringsKt.split$default((CharSequence) accessToken, new String[]{FileUtils.HIDDEN_PREFIX}, false, 0, 6, (Object) null);
        try {
            Charset forName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(forName, "forName(...)");
            Base64.Decoder urlDecoder = Base64.getUrlDecoder();
            byte[] bytes = ((String) split$default.get(1)).getBytes(forName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] decode = urlDecoder.decode(bytes);
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            return new String(decode, forName);
        } catch (Exception unused) {
            return null;
        }
    }

    public final Long getAccessTokenExpireAt() {
        String accessToken = getAccessToken();
        if (accessToken == null) {
            return null;
        }
        try {
            Date expiresAt = new JWT(accessToken).getExpiresAt();
            if (expiresAt != null) {
                return Long.valueOf(expiresAt.getTime());
            }
            return null;
        } catch (DecodeException unused) {
            return null;
        }
    }

    private final String getJWTStringParam(String claim, String paramName) {
        JsonObject jsonObject;
        JsonElement jsonElement;
        String jWTToken = getJWTToken();
        if (jWTToken == null) {
            return null;
        }
        try {
            Claim claim2 = new JWT(jWTToken).getClaims().get(claim);
            if (claim2 == null || (jsonObject = (JsonObject) claim2.asObject(JsonObject.class)) == null || (jsonElement = jsonObject.get(paramName)) == null) {
                return null;
            }
            return jsonElement.getAsString();
        } catch (DecodeException unused) {
            return null;
        }
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public boolean isLoggedIn() {
        Credentials credentials = this.clientAuth;
        return (credentials != null ? credentials.getAccessToken() : null) != null;
    }

    public final Object refreshToken(Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        String refreshToken;
        MfLoginManager mfLoginManager = this.loginManager;
        Credentials credentials = this.clientAuth;
        if ((credentials == null || (refreshToken = credentials.getRefreshToken()) == null) && (refreshToken = this.refreshTokenRepository.getRefreshToken()) == null) {
            refreshToken = "";
        }
        return mfLoginManager.refreshToken(refreshToken, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object signUp(String str, String str2, String str3, String str4, String str5, boolean z, String str6, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        MfClientManager$signUp$1 mfClientManager$signUp$1;
        int i;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z2;
        String str12;
        ApiResult apiResult;
        if (continuation instanceof MfClientManager$signUp$1) {
            mfClientManager$signUp$1 = (MfClientManager$signUp$1) continuation;
            if ((mfClientManager$signUp$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$signUp$1.label -= Integer.MIN_VALUE;
                MfClientManager$signUp$1 mfClientManager$signUp$12 = mfClientManager$signUp$1;
                Object obj = mfClientManager$signUp$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$signUp$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfLoginManager mfLoginManager = this.loginManager;
                    mfClientManager$signUp$12.L$0 = str;
                    mfClientManager$signUp$12.L$1 = str2;
                    mfClientManager$signUp$12.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    mfClientManager$signUp$12.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    mfClientManager$signUp$12.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                    mfClientManager$signUp$12.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                    mfClientManager$signUp$12.Z$0 = z;
                    mfClientManager$signUp$12.label = 1;
                    obj = mfLoginManager.signUp(str, str2, str3, str4, str5, z, str6, mfClientManager$signUp$12);
                    if (obj != coroutine_suspended) {
                        str7 = str;
                        str8 = str2;
                        str9 = str3;
                        str10 = str4;
                        str11 = str5;
                        z2 = z;
                        str12 = str6;
                    }
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z3 = mfClientManager$signUp$12.Z$0;
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                z2 = mfClientManager$signUp$12.Z$0;
                str12 = (String) mfClientManager$signUp$12.L$5;
                str11 = (String) mfClientManager$signUp$12.L$4;
                str10 = (String) mfClientManager$signUp$12.L$3;
                str9 = (String) mfClientManager$signUp$12.L$2;
                str8 = (String) mfClientManager$signUp$12.L$1;
                str7 = (String) mfClientManager$signUp$12.L$0;
                ResultKt.throwOnFailure(obj);
                apiResult = (ApiResult) obj;
                if (apiResult instanceof ApiResult.Success) {
                    if (apiResult instanceof ApiResult.Error) {
                        return new ApiResult.Error(((ApiResult.Error) apiResult).getMfError());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                mfClientManager$signUp$12.L$0 = SpillingKt.nullOutSpilledVariable(str7);
                mfClientManager$signUp$12.L$1 = SpillingKt.nullOutSpilledVariable(str8);
                mfClientManager$signUp$12.L$2 = SpillingKt.nullOutSpilledVariable(str9);
                mfClientManager$signUp$12.L$3 = SpillingKt.nullOutSpilledVariable(str10);
                mfClientManager$signUp$12.L$4 = SpillingKt.nullOutSpilledVariable(str11);
                mfClientManager$signUp$12.L$5 = SpillingKt.nullOutSpilledVariable(str12);
                mfClientManager$signUp$12.L$6 = SpillingKt.nullOutSpilledVariable(apiResult);
                mfClientManager$signUp$12.Z$0 = z2;
                mfClientManager$signUp$12.label = 2;
                Object login = login(str7, str8, mfClientManager$signUp$12);
                return login == coroutine_suspended ? coroutine_suspended : login;
            }
        }
        mfClientManager$signUp$1 = new MfClientManager$signUp$1(this, continuation);
        MfClientManager$signUp$1 mfClientManager$signUp$122 = mfClientManager$signUp$1;
        Object obj2 = mfClientManager$signUp$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$signUp$122.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (apiResult instanceof ApiResult.Success) {
        }
    }

    public final Object loginWithOtp(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        return this.loginManager.loginWithOtp(str, str2, continuation);
    }

    public final Object mfaLogin(String str, String str2, String str3, String str4, String str5, Continuation<? super ApiResult<String>> continuation) {
        return this.loginManager.mfaLogin(str, str2, str3, str4, str5, continuation);
    }

    public final Object challenge(String str, String str2, String str3, Continuation<? super ApiResult<Auth0Challenge>> continuation) {
        return this.loginManager.challenge(str, str2, str3, continuation);
    }

    public final Object deleteMFAAuthenticators(String str, String str2, String str3, boolean z, Continuation<? super ApiResult<Unit>> continuation) {
        return this.loginManager.deleteMFAAuthenticators(str, str2, str3, z, continuation);
    }

    public final Object login(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        if (this.clientAuth != null) {
            logout();
        }
        return this.loginManager.login(str, str2, continuation);
    }

    public final Object loginForEnrollment(String str, String str2, Continuation<? super ApiResult<? extends List<Auth0Authenticator>>> continuation) {
        return this.loginManager.loginForEnrollment(str, str2, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pinLogin(Continuation<? super ApiResult<Unit>> continuation) {
        MfClientManager$pinLogin$1 mfClientManager$pinLogin$1;
        int i;
        if (continuation instanceof MfClientManager$pinLogin$1) {
            mfClientManager$pinLogin$1 = (MfClientManager$pinLogin$1) continuation;
            if ((mfClientManager$pinLogin$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$pinLogin$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$pinLogin$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$pinLogin$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.pinManager.getPin().length() == 0) {
                        return new ApiResult.Error(MfError.INSTANCE.buildApplicationError(393, "User pin is empty. Application flow check is needed in Pin Section line 393"));
                    }
                    mfClientManager$pinLogin$1.label = 1;
                    obj = refreshToken(mfClientManager$pinLogin$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((ApiResult) obj).map(new Function1() { // from class: com.moneyfarm.data.network.client.MfClientManager$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit pinLogin$lambda$9;
                        pinLogin$lambda$9 = MfClientManager.pinLogin$lambda$9((List) obj2);
                        return pinLogin$lambda$9;
                    }
                });
            }
        }
        mfClientManager$pinLogin$1 = new MfClientManager$pinLogin$1(this, continuation);
        Object obj2 = mfClientManager$pinLogin$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$pinLogin$1.label;
        if (i != 0) {
        }
        return ((ApiResult) obj2).map(new Function1() { // from class: com.moneyfarm.data.network.client.MfClientManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj22) {
                Unit pinLogin$lambda$9;
                pinLogin$lambda$9 = MfClientManager.pinLogin$lambda$9((List) obj22);
                return pinLogin$lambda$9;
            }
        });
    }

    public final Object resetPassword(String str, Continuation<? super ApiResult<Unit>> continuation) {
        return this.loginManager.resetPassword(str, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cf, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d1, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        if (r8 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object requestTokenForOTPRequest(String str, String str2, Continuation<? super ApiResult<Unit>> continuation) {
        MfClientManager$requestTokenForOTPRequest$1 mfClientManager$requestTokenForOTPRequest$1;
        int i;
        ApiResult apiResult;
        if (continuation instanceof MfClientManager$requestTokenForOTPRequest$1) {
            mfClientManager$requestTokenForOTPRequest$1 = (MfClientManager$requestTokenForOTPRequest$1) continuation;
            if ((mfClientManager$requestTokenForOTPRequest$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$requestTokenForOTPRequest$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$requestTokenForOTPRequest$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$requestTokenForOTPRequest$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfLoginManager mfLoginManager = this.loginManager;
                    mfClientManager$requestTokenForOTPRequest$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    mfClientManager$requestTokenForOTPRequest$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    mfClientManager$requestTokenForOTPRequest$1.label = 1;
                    obj = mfLoginManager.requestTokenForOTPRequest(str, str2, mfClientManager$requestTokenForOTPRequest$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i2 = mfClientManager$requestTokenForOTPRequest$1.I$1;
                        int i3 = mfClientManager$requestTokenForOTPRequest$1.I$0;
                        ResultKt.throwOnFailure(obj);
                        ApiResult apiResult2 = (ApiResult) obj;
                        if (apiResult2 != null) {
                            return apiResult2;
                        }
                        return new ApiResult.Error(MfError.INSTANCE.get());
                    }
                    str2 = (String) mfClientManager$requestTokenForOTPRequest$1.L$1;
                    str = (String) mfClientManager$requestTokenForOTPRequest$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                apiResult = (ApiResult) obj;
                if (!(apiResult instanceof ApiResult.Success)) {
                    String str3 = (String) ((ApiResult.Success) apiResult).getValue();
                    if (str3 != null) {
                        mfClientManager$requestTokenForOTPRequest$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        mfClientManager$requestTokenForOTPRequest$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        mfClientManager$requestTokenForOTPRequest$1.L$2 = SpillingKt.nullOutSpilledVariable(apiResult);
                        mfClientManager$requestTokenForOTPRequest$1.L$3 = str3;
                        mfClientManager$requestTokenForOTPRequest$1.L$4 = mfClientManager$requestTokenForOTPRequest$1;
                        mfClientManager$requestTokenForOTPRequest$1.I$0 = 0;
                        mfClientManager$requestTokenForOTPRequest$1.I$1 = 0;
                        mfClientManager$requestTokenForOTPRequest$1.label = 2;
                        MfClientManager$requestTokenForOTPRequest$1 mfClientManager$requestTokenForOTPRequest$12 = mfClientManager$requestTokenForOTPRequest$1;
                        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(mfClientManager$requestTokenForOTPRequest$12), 1);
                        cancellableContinuationImpl.initCancellability();
                        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
                        getClientApiPublic().sendOTP(str3, new MFCallback<Unit>() { // from class: com.moneyfarm.data.network.client.MfClientManager$requestTokenForOTPRequest$2$1$1
                            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                            public void onResponse(Unit response) {
                                cancellableContinuationImpl2.resume((CancellableContinuation<ApiResult<Unit>>) new ApiResult.Success(null), (Function3<? super Throwable, ? super CancellableContinuation<ApiResult<Unit>>, ? super CoroutineContext, Unit>) new Function3<Throwable, ApiResult.Success<? extends Unit>, CoroutineContext, Unit>() { // from class: com.moneyfarm.data.network.client.MfClientManager$requestTokenForOTPRequest$2$1$1$onResponse$1
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Throwable th, ApiResult.Success<Unit> success, CoroutineContext coroutineContext) {
                                        Intrinsics.checkNotNullParameter(th, "<unused var>");
                                        Intrinsics.checkNotNullParameter(success, "<unused var>");
                                        Intrinsics.checkNotNullParameter(coroutineContext, "<unused var>");
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th, ApiResult.Success<? extends Unit> success, CoroutineContext coroutineContext) {
                                        invoke2(th, (ApiResult.Success<Unit>) success, coroutineContext);
                                        return Unit.INSTANCE;
                                    }
                                });
                            }

                            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                            public void onFailure(MfError error) {
                                cancellableContinuationImpl2.resume((CancellableContinuation<ApiResult<Unit>>) new ApiResult.Error(error), (Function3<? super Throwable, ? super CancellableContinuation<ApiResult<Unit>>, ? super CoroutineContext, Unit>) new Function3<Throwable, ApiResult.Error, CoroutineContext, Unit>() { // from class: com.moneyfarm.data.network.client.MfClientManager$requestTokenForOTPRequest$2$1$1$onFailure$1
                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(Throwable th, ApiResult.Error error2, CoroutineContext coroutineContext) {
                                        Intrinsics.checkNotNullParameter(th, "<unused var>");
                                        Intrinsics.checkNotNullParameter(error2, "<unused var>");
                                        Intrinsics.checkNotNullParameter(coroutineContext, "<unused var>");
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th, ApiResult.Error error2, CoroutineContext coroutineContext) {
                                        invoke2(th, error2, coroutineContext);
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        });
                        obj = cancellableContinuationImpl.getResult();
                        if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(mfClientManager$requestTokenForOTPRequest$12);
                        }
                    }
                    return new ApiResult.Error(MfError.INSTANCE.get());
                }
                if (apiResult instanceof ApiResult.Error) {
                    return apiResult;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        mfClientManager$requestTokenForOTPRequest$1 = new MfClientManager$requestTokenForOTPRequest$1(this, continuation);
        Object obj2 = mfClientManager$requestTokenForOTPRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$requestTokenForOTPRequest$1.label;
        if (i != 0) {
        }
        apiResult = (ApiResult) obj2;
        if (!(apiResult instanceof ApiResult.Success)) {
        }
    }

    public final Object getMFAEnrollmentQRCode(String str, String str2, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation) throws Exception {
        return this.loginManager.getMFAEnrollmentQRCode(str, str2, continuation);
    }

    public final Object getMFAEnrollmentSMS(String str, String str2, String str3, Continuation<? super Pair<Pair<String, String>, Auth0Associate>> continuation) throws Exception {
        return this.loginManager.getMFAEnrollmentSMS(str, str2, str3, continuation);
    }

    public final Object getMFAEnrollments(Continuation<? super ApiResult<? extends List<AuthEnrollment>>> continuation) {
        return this.clientApiPublic.getMFAEnrollments(continuation);
    }

    private final String getUserLanguage() {
        Platform platform;
        String platformKey = this.platformManager.getPlatformKey();
        Platform[] values = Platform.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                platform = null;
                break;
            }
            platform = values[i];
            Platform platform2 = platform;
            if (platformKey != null && StringsKt.equals(platformKey, platform2.getKey(), true)) {
                break;
            }
            i++;
        }
        Platform platform3 = platform;
        if (platform3 == null) {
            platform3 = Platform.UK;
        }
        return platform3.getLanguageKey();
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getInstrumentDetails(String str, Continuation<? super DetailedInstrument> continuation) {
        return this.clientApiPublic.getInstrument(getUserLanguage(), str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getInstrumentTickSize(String str, Continuation<? super List<TickSizeResponse>> continuation) {
        return this.clientApiPublic.getInstrumentTickSize(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getSeriesOfHistoryMarketPrice(String str, Long l, Long l2, String str2, Continuation<? super HistoryMarketPrice> continuation) {
        return this.clientApiPublic.getSeriesOfHistoryMarketPrice(str, l, l2, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getCorporateActions(String str, Integer num, Integer num2, String str2, String str3, Continuation<? super PaginateResponse<CorporateAction>> continuation) {
        return this.clientApiPublic.getCorporateActions(str, num, num2, str2, str3, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getCorporateAction(String str, String str2, Continuation<? super CorporateAction> continuation) {
        return this.clientApiPublic.getCorporateAction(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object calculateElectionOptions(String str, String str2, CalculateElectionOptionsRequest calculateElectionOptionsRequest, Continuation<? super List<CorporateActionElectionOption>> continuation) {
        return this.clientApiPublic.calculateElectionOptions(str, str2, calculateElectionOptionsRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object electCorporateAction(String str, String str2, CorporateActionElectRequest corporateActionElectRequest, Continuation<? super Unit> continuation) {
        Object electCorporateAction = this.clientApiPublic.electCorporateAction(str, str2, corporateActionElectRequest, continuation);
        return electCorporateAction == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? electCorporateAction : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object deleteRecurringPayment(String str, Continuation<? super Unit> continuation) {
        Object deleteRecurringPayment = this.client.deleteRecurringPayment(str, continuation);
        return deleteRecurringPayment == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteRecurringPayment : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object cancelWithdraw(String str, Continuation<? super Unit> continuation) {
        Object cancelWithdraw = this.client.cancelWithdraw(str, continuation);
        return cancelWithdraw == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cancelWithdraw : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getWithdrawalList(Continuation<? super List<Withdraw>> continuation) {
        return this.client.getWithdraws(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getRecurringPayments(Continuation<? super List<RecurringPayment>> continuation) {
        return this.client.getRecurringPayments(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getBankAccounts(Continuation<? super PaginateResponse<BankAccount>> continuation) {
        return this.clientApiPublic.getBankAccounts(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getBankAccount(String str, Continuation<? super BankAccount> continuation) {
        return this.clientApiPublic.getBankAccount(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPayments(Continuation<? super List<Payment>> continuation) {
        MfClientManager$getPayments$1 mfClientManager$getPayments$1;
        int i;
        List<Payment> items;
        if (continuation instanceof MfClientManager$getPayments$1) {
            mfClientManager$getPayments$1 = (MfClientManager$getPayments$1) continuation;
            if ((mfClientManager$getPayments$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$getPayments$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$getPayments$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$getPayments$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient mfClient = this.client;
                    mfClientManager$getPayments$1.label = 1;
                    obj = mfClient.payments(mfClientManager$getPayments$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Payment.Payments payments = (Payment.Payments) obj;
                return (payments != null || (items = payments.getItems()) == null) ? CollectionsKt.emptyList() : items;
            }
        }
        mfClientManager$getPayments$1 = new MfClientManager$getPayments$1(this, continuation);
        Object obj2 = mfClientManager$getPayments$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$getPayments$1.label;
        if (i != 0) {
        }
        Payment.Payments payments2 = (Payment.Payments) obj2;
        if (payments2 != null) {
        }
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPaymentOrders(Integer num, Integer num2, String str, String[] strArr, String[] strArr2, String[] strArr3, Continuation<? super PaginateResponse<PaymentOrder>> continuation) {
        return this.clientApiPublic.getPaymentOrdersPaginated(num, num2, str, strArr, strArr2, strArr3, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object createPaymentOrder(CreatePaymentOrderRequest createPaymentOrderRequest, Continuation<? super Unit> continuation) {
        Object createPaymentOrder = this.clientApiPublic.createPaymentOrder(createPaymentOrderRequest, continuation);
        return createPaymentOrder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? createPaymentOrder : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getInvestmentOrders(boolean z, String str, Continuation<? super InvestmentOrders> continuation) {
        return this.clientApiPublic.getInvestmentOrders(z, str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object createInvestmentOrder(CreateInvestmentOrderRequest createInvestmentOrderRequest, Continuation<? super Unit> continuation) {
        Object createInvestmentOrder = this.clientApiPublic.createInvestmentOrder(createInvestmentOrderRequest, continuation);
        return createInvestmentOrder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? createInvestmentOrder : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getManagementFees(Continuation<? super List<ManagementFees>> continuation) {
        return this.clientApiPublic.getFees(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getSippTransfersIn(Continuation<? super List<SIPPTransferIn>> continuation) {
        MfClientManager$getSippTransfersIn$1 mfClientManager$getSippTransfersIn$1;
        int i;
        List list;
        List filterNotNull;
        if (continuation instanceof MfClientManager$getSippTransfersIn$1) {
            mfClientManager$getSippTransfersIn$1 = (MfClientManager$getSippTransfersIn$1) continuation;
            if ((mfClientManager$getSippTransfersIn$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$getSippTransfersIn$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$getSippTransfersIn$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$getSippTransfersIn$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient mfClient = this.client;
                    mfClientManager$getSippTransfersIn$1.label = 1;
                    obj = mfClient.getSippTransfersIn(mfClientManager$getSippTransfersIn$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SIPPTransferIn[] result = ((SIPPTransferIn.Response) obj).getResult();
                return (result != null || (list = ArraysKt.toList(result)) == null || (filterNotNull = CollectionsKt.filterNotNull(list)) == null) ? CollectionsKt.emptyList() : filterNotNull;
            }
        }
        mfClientManager$getSippTransfersIn$1 = new MfClientManager$getSippTransfersIn$1(this, continuation);
        Object obj2 = mfClientManager$getSippTransfersIn$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$getSippTransfersIn$1.label;
        if (i != 0) {
        }
        SIPPTransferIn[] result2 = ((SIPPTransferIn.Response) obj2).getResult();
        if (result2 != null) {
        }
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object addSippTransfersIn(NewSIPPTransferIn newSIPPTransferIn, Continuation<? super Unit> continuation) {
        Object addSippTransfersIn = this.client.addSippTransfersIn(newSIPPTransferIn, continuation);
        return addSippTransfersIn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? addSippTransfersIn : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getSippTransfersInCurrentSession(Continuation<? super List<SIPPTransferIn>> continuation) {
        MfClientManager$getSippTransfersInCurrentSession$1 mfClientManager$getSippTransfersInCurrentSession$1;
        int i;
        List list;
        List filterNotNull;
        if (continuation instanceof MfClientManager$getSippTransfersInCurrentSession$1) {
            mfClientManager$getSippTransfersInCurrentSession$1 = (MfClientManager$getSippTransfersInCurrentSession$1) continuation;
            if ((mfClientManager$getSippTransfersInCurrentSession$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$getSippTransfersInCurrentSession$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$getSippTransfersInCurrentSession$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$getSippTransfersInCurrentSession$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient mfClient = this.client;
                    mfClientManager$getSippTransfersInCurrentSession$1.label = 1;
                    obj = mfClient.getSippTransfersInCurrentSession(mfClientManager$getSippTransfersInCurrentSession$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SIPPTransferIn[] result = ((SIPPTransferIn.Response) obj).getResult();
                return (result != null || (list = ArraysKt.toList(result)) == null || (filterNotNull = CollectionsKt.filterNotNull(list)) == null) ? CollectionsKt.emptyList() : filterNotNull;
            }
        }
        mfClientManager$getSippTransfersInCurrentSession$1 = new MfClientManager$getSippTransfersInCurrentSession$1(this, continuation);
        Object obj2 = mfClientManager$getSippTransfersInCurrentSession$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$getSippTransfersInCurrentSession$1.label;
        if (i != 0) {
        }
        SIPPTransferIn[] result2 = ((SIPPTransferIn.Response) obj2).getResult();
        if (result2 != null) {
        }
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object deleteSippTransferIn(String str, Continuation<? super Unit> continuation) {
        Object deleteSippTransferIn = this.client.deleteSippTransferIn(str, continuation);
        return deleteSippTransferIn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteSippTransferIn : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object submitSippTransfersIn(Continuation<? super List<SIPPTransferIn>> continuation) {
        MfClientManager$submitSippTransfersIn$1 mfClientManager$submitSippTransfersIn$1;
        int i;
        List list;
        List filterNotNull;
        if (continuation instanceof MfClientManager$submitSippTransfersIn$1) {
            mfClientManager$submitSippTransfersIn$1 = (MfClientManager$submitSippTransfersIn$1) continuation;
            if ((mfClientManager$submitSippTransfersIn$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$submitSippTransfersIn$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$submitSippTransfersIn$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$submitSippTransfersIn$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient mfClient = this.client;
                    mfClientManager$submitSippTransfersIn$1.label = 1;
                    obj = mfClient.submitSippTransfersIn(mfClientManager$submitSippTransfersIn$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SIPPTransferIn[] result = ((SIPPTransferIn.Response) obj).getResult();
                return (result != null || (list = ArraysKt.toList(result)) == null || (filterNotNull = CollectionsKt.filterNotNull(list)) == null) ? CollectionsKt.emptyList() : filterNotNull;
            }
        }
        mfClientManager$submitSippTransfersIn$1 = new MfClientManager$submitSippTransfersIn$1(this, continuation);
        Object obj2 = mfClientManager$submitSippTransfersIn$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$submitSippTransfersIn$1.label;
        if (i != 0) {
        }
        SIPPTransferIn[] result2 = ((SIPPTransferIn.Response) obj2).getResult();
        if (result2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoices(Continuation<? super List<Invoice>> continuation) {
        MfClientManager$invoices$1 mfClientManager$invoices$1;
        int i;
        List<Invoice> invoices;
        List filterNotNull;
        if (continuation instanceof MfClientManager$invoices$1) {
            mfClientManager$invoices$1 = (MfClientManager$invoices$1) continuation;
            if ((mfClientManager$invoices$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$invoices$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$invoices$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$invoices$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient mfClient = this.client;
                    mfClientManager$invoices$1.label = 1;
                    obj = mfClient.getInvoices(mfClientManager$invoices$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Invoice.Response response = (Invoice.Response) obj;
                return (response != null || (invoices = response.getInvoices()) == null || (filterNotNull = CollectionsKt.filterNotNull(invoices)) == null) ? CollectionsKt.emptyList() : filterNotNull;
            }
        }
        mfClientManager$invoices$1 = new MfClientManager$invoices$1(this, continuation);
        Object obj2 = mfClientManager$invoices$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$invoices$1.label;
        if (i != 0) {
        }
        Invoice.Response response2 = (Invoice.Response) obj2;
        if (response2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoicesDiscrepancies(Continuation<? super List<InvoiceDiscrepancy>> continuation) {
        MfClientManager$invoicesDiscrepancies$1 mfClientManager$invoicesDiscrepancies$1;
        int i;
        List<InvoiceDiscrepancy> discrepancies;
        List filterNotNull;
        if (continuation instanceof MfClientManager$invoicesDiscrepancies$1) {
            mfClientManager$invoicesDiscrepancies$1 = (MfClientManager$invoicesDiscrepancies$1) continuation;
            if ((mfClientManager$invoicesDiscrepancies$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$invoicesDiscrepancies$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientManager$invoicesDiscrepancies$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$invoicesDiscrepancies$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfClient mfClient = this.client;
                    mfClientManager$invoicesDiscrepancies$1.label = 1;
                    obj = mfClient.getChargedDiscrepancies(mfClientManager$invoicesDiscrepancies$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                InvoiceDiscrepancy.Response response = (InvoiceDiscrepancy.Response) obj;
                return (response != null || (discrepancies = response.getDiscrepancies()) == null || (filterNotNull = CollectionsKt.filterNotNull(discrepancies)) == null) ? CollectionsKt.emptyList() : filterNotNull;
            }
        }
        mfClientManager$invoicesDiscrepancies$1 = new MfClientManager$invoicesDiscrepancies$1(this, continuation);
        Object obj2 = mfClientManager$invoicesDiscrepancies$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$invoicesDiscrepancies$1.label;
        if (i != 0) {
        }
        InvoiceDiscrepancy.Response response2 = (InvoiceDiscrepancy.Response) obj2;
        if (response2 != null) {
        }
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getAccount(String str, Continuation<? super Account> continuation) {
        return this.clientApiPublic.getAccount(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getHistoricalMarketValueSeries(Continuation<? super Series> continuation) {
        return this.clientApiPublic.getHistoricalMarketValueSeries(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getHistoricalNetContributionSeries(Continuation<? super Series> continuation) {
        return this.clientApiPublic.getHistoricalNetContributionSeries(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getAllowanceISA(Continuation<? super Allowance> continuation) {
        return this.clientApiPublic.getAllowanceISA(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getAllowanceJISA(String str, Continuation<? super Allowance> continuation) {
        return this.clientApiPublic.getAllowanceJISA(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getProducts(Continuation<? super Products> continuation) {
        return this.clientApiPublic.getProducts(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getCustomerSegment(Continuation<? super CustomerSegment> continuation) {
        return this.clientApiPublic.getCustomerSegment(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getCustomerPackages(Continuation<? super CustomerPackages> continuation) {
        return this.clientApiPublic.getCustomerPackages(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserCustomerPackage(Continuation<? super CustomerPackage> continuation) {
        return this.clientApiPublic.getUserCustomerPackage(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object portfolioSuggestionRules(String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        return this.client.portfolioSuggestionRules(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object generateForeignTaxReliefDocument(TaxReliefDocumentType taxReliefDocumentType, Continuation<? super TaxReliefResponse> continuation) {
        return this.clientApiPublic.generateForeignTaxReliefDocument(taxReliefDocumentType.getKey(), continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getForeignTaxReliefDocument(TaxReliefDocumentType taxReliefDocumentType, Continuation<? super TaxReliefResponse> continuation) {
        return this.clientApiPublic.getForeignTaxReliefDocument(taxReliefDocumentType.getKey(), continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object submitForeignTaxReliefDocument(String str, Continuation<? super TaxReliefResponse> continuation) {
        return this.clientApiPublic.submitForeignTaxReliefDocument(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTaxReliefAgreements(String str, Continuation<? super TaxReliefAgreementResponse> continuation) {
        return this.clientApiPublic.getTaxReliefAgreements(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioDetail(String str, Continuation<? super Portfolio> continuation) {
        return this.clientApiPublic.getPortfolio(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object updatePortfolio(String str, Map<String, String> map, Continuation<? super Unit> continuation) {
        Object updatePortfolio = this.clientApiPublic.updatePortfolio(str, map, continuation);
        return updatePortfolio == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updatePortfolio : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object closePortfolio(String str, Continuation<? super Unit> continuation) {
        Object closePortfolio = this.clientApiPublic.closePortfolio(str, continuation);
        return closePortfolio == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? closePortfolio : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioPerformances(String str, List<String> list, List<String> list2, Continuation<? super PortfolioPerformances> continuation) {
        return this.clientApiPublic.getPortfolioPerformances(str, list, list2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioDisinvestmentRequests(String str, PortfolioDisinvestmentRequest.Status status, Continuation<? super List<PortfolioDisinvestmentRequest>> continuation) {
        return this.clientApiPublic.getPortfolioDisinvestmentRequests(str, status, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object createPortfolioDisinvestmentRequests(String str, double d, Continuation<? super PortfolioDisinvestmentRequest> continuation) {
        return this.clientApiPublic.createPortfolioDisinvestmentRequests(str, Boxing.boxDouble(d), continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object cancelPortfolioDisinvestmentRequests(String str, String str2, Continuation<? super PortfolioDisinvestmentRequest> continuation) {
        return this.clientApiPublic.cancelPortfolioDisinvestmentRequests(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioHistoricalMarketValueSeries(String str, Continuation<? super Series> continuation) {
        return this.clientApiPublic.getPortfolioHistoricalMarketValueSeries(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioHistoricalNetContributionSeries(String str, Continuation<? super Series> continuation) {
        return this.clientApiPublic.getPortfolioHistoricalNetContributionSeries(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioHistoricalPerformanceSeries(String str, String str2, String str3, String str4, Continuation<? super Series> continuation) {
        return this.clientApiPublic.getPortfolioHistoricalPerformanceSeries(str, str2, str3, str4, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioHistoricalPerformanceTimeFramedSeries(String str, String str2, String str3, String str4, List<? extends TimeFramedSeries.Exclusion> list, Continuation<? super TimeFramedSeries> continuation) {
        return this.clientApiPublic.getPortfolioHistoricalPerformanceTimeFramedSeries(str, str2, str3, str4, list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioHistoricalAnnualizedPerformances(String str, String str2, List<String> list, Continuation<? super List<HistoricalAnnualizedPerformance>> continuation) {
        return this.clientApiPublic.getPortfolioHistoricalAnnualizedPerformances(str, str2, list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioMarketValueBreakdown(String str, String str2, String str3, Continuation<? super PortfolioMarketValueBreakdown> continuation) {
        return this.clientApiPublic.getPortfolioMarketValueBreakdown(str, str2, str3, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioBreakdown(Collection<String> collection, List<String> list, Continuation<? super PortfolioBreakdown> continuation) {
        return this.clientApiPublic.getPortfolioBreakdown(collection, list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioPromotionInterests(String str, Continuation<? super PortfolioPromotionInterests> continuation) {
        return this.clientApiPublic.getPortfolioPromotionInterests(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object createPortfolioReport(String str, Continuation<? super Unit> continuation) {
        Object createPortfolioReport = this.clientApiPublic.createPortfolioReport(str, continuation);
        return createPortfolioReport == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? createPortfolioReport : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioReport(String str, Continuation<? super PortfolioReportResponse> continuation) {
        return this.clientApiPublic.getPortfolioReport(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getActivePortfolioApplications(List<String> list, List<String> list2, Continuation<? super List<PortfolioApplication>> continuation) {
        return this.clientApiPublic.getActivePortfolioApplications(list, list2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioApplication(String str, Continuation<? super PortfolioApplication> continuation) {
        return this.clientApiPublic.getPortfolioApplication(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postPortfolioApplications(PortfolioApplicationRequest portfolioApplicationRequest, Continuation<? super PortfolioApplication> continuation) {
        return this.clientApiPublic.postPortfolioApplications(portfolioApplicationRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object patchPortfolioApplications(String str, Product product, String str2, Boolean bool, Boolean bool2, Continuation<? super PortfolioApplication> continuation) {
        return this.clientApiPublic.patchPortfolioApplications(str, product, str2, bool, bool2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object closePortfolioApplications(String str, Continuation<? super Unit> continuation) {
        Object closePortfolioApplications = this.clientApiPublic.closePortfolioApplications(str, continuation);
        return closePortfolioApplications == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? closePortfolioApplications : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object askPortfolioRecommendations(String str, PortfolioRecommendationsRequest portfolioRecommendationsRequest, Continuation<? super PortfolioRecommendations> continuation) {
        return this.clientApiPublic.askPortfolioRecommendations(str, portfolioRecommendationsRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object changePortfolioModel(String str, ChangePortfolioModelRequest changePortfolioModelRequest, Continuation<? super Portfolio> continuation) {
        return this.clientApiPublic.changePortfolioModel(str, changePortfolioModelRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getModelPortfolio(String str, String str2, Continuation<? super ModelPortfolio> continuation) {
        return this.clientApiPublic.getModelPortfolio(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getProjectedValues(String str, int i, Number number, Number number2, String str2, Continuation<? super ModelPortfolio.ExpectedPerformances> continuation) {
        return this.clientApiPublic.getProjectedValues(str, i, number, number2, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postRecommendationExAnteSuitabilityReportGenerate(String str, PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation) {
        return this.clientApiPublic.postRecommendationExAnteSuitabilityReportGenerate(str, portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postRecommendationExAnteSuitabilityReportAccept(String str, String str2, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation) {
        return this.clientApiPublic.postRecommendationExAnteSuitabilityReportAccept(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postRecommendationExAnteCostsAndCharges(String str, List<Integer> list, List<String> list2, Continuation<? super PortfolioRecommendationsCostsAndCharges> continuation) {
        return this.clientApiPublic.postRecommendationExAnteCostsAndCharges(str, list, list2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object verifyRecommendationSustainability(String str, Continuation<? super PortfolioRecommendationsSustainability> continuation) {
        return this.clientApiPublic.verifyRecommendationSustainability(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object deleteAppointment(String str, Continuation<? super Unit> continuation) {
        Object deleteAppointment = this.clientApiPublic.deleteAppointment(str, continuation);
        return deleteAppointment == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteAppointment : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getAppointments(Continuation<? super Appointments> continuation) {
        return this.clientApiPublic.getAppointments(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object bookAppointment(AppointmentRequest appointmentRequest, Continuation<? super Appointment> continuation) {
        return this.clientApiPublic.bookAppointment(appointmentRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getAppointmentsAvailability(long j, String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        return this.clientApiPublic.getAppointmentsAvailability(j, str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getAppointmentsCategories(String str, Continuation<? super AppointmentCategories> continuation) {
        return this.clientApiPublic.getAppointmentsCategories(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object bookImmediateCallback(ImmediateCallback immediateCallback, Continuation<? super Unit> continuation) {
        Object bookImmediateCallback = this.clientApiPublic.bookImmediateCallback(immediateCallback, continuation);
        return bookImmediateCallback == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? bookImmediateCallback : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object createTradingOrder(TradingOrderRequest tradingOrderRequest, Continuation<? super TradingOrder> continuation) {
        return this.clientApiPublic.createTradingOrder(tradingOrderRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTradingOrder(List<String> list, List<String> list2, List<String> list3, TradingSide tradingSide, Integer num, Integer num2, Continuation<? super PaginateResponse<TradingOrder>> continuation) {
        return this.clientApiPublic.getTradingOrder(list, list2, list3, tradingSide, num, num2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTradingOrderById(String str, Continuation<? super TradingOrder> continuation) {
        return this.clientApiPublic.getTradingOrderById(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object cancelTradingOrderById(String str, Continuation<? super TradingOrderCancelStatus> continuation) {
        return this.clientApiPublic.cancelTradingOrderById(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTradingCancellationRequest(String str, String str2, Continuation<? super List<TradingOrderCancelStatus>> continuation) {
        return this.clientApiPublic.getTradingCancellationRequest(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTradingOrderInstrument(String str, String str2, Integer num, Integer num2, String str3, List<String> list, Continuation<? super PaginateResponse<Instrument>> continuation) {
        return this.clientApiPublic.getTradingOrderInstrument(str, str2, num, num2, str3, list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTradingOrderInstrumentDiscover(String str, String str2, Integer num, Integer num2, List<String> list, Continuation<? super PaginateResponse<Instrument>> continuation) {
        return this.clientApiPublic.getTradingOrderInstrumentDiscover(str, str2, num, num2, list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTradingCollections(String str, List<String> list, Continuation<? super TradingCollectionsResponse> continuation) {
        return this.clientApiPublic.getTradingCollections(str, list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getCurrentExchangeStatus(String str, Continuation<? super ExchangeStatus> continuation) {
        return this.clientApiPublic.getCurrentExchangeStatus(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    @Deprecated(message = "We have to use this api for recurring orders until be will be ready", replaceWith = @ReplaceWith(expression = "getEstimateFees()", imports = {}))
    public Object calculateMarketFees(TradingOrderRequest tradingOrderRequest, Continuation<? super MarketFees> continuation) {
        return this.clientApiPublic.calculateMarketFees(tradingOrderRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getEstimateFees(EstimateFeesRequest estimateFeesRequest, Continuation<? super EstimateFees> continuation) {
        return this.clientApiPublic.getMarketsFees(estimateFeesRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object calculateInstrumentTaxes(InstrumentTaxesRequest instrumentTaxesRequest, Continuation<? super InstrumentTaxesResponse> continuation) {
        return this.clientApiPublic.calculateInstrumentTaxes(instrumentTaxesRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object calculateInstrumentTradingRules(InstrumentTradingRulesRequest instrumentTradingRulesRequest, Continuation<? super InstrumentTradingRules> continuation) {
        return this.clientApiPublic.calculateInstrumentTradingRules(instrumentTradingRulesRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object generateExAnteReport(ExAnteGenerateReportRequest exAnteGenerateReportRequest, Continuation<? super ExAnteGenerateReportResponse> continuation) {
        return this.clientApiPublic.generateExAnteReport(exAnteGenerateReportRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object acceptExAnteReport(String str, Continuation<? super ExAnteAcceptReportResponse> continuation) {
        return this.clientApiPublic.acceptExAnteReport(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object createLifeInsurance(CreateLifeInsuranceRequest createLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.clientApiPublic.createLifeInsurance(createLifeInsuranceRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getLifeInsurance(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.clientApiPublic.getLifeInsurance(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object patchLifeInsurance(String str, PatchLifeInsuranceRequest patchLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.clientApiPublic.patchLifeInsurance(str, patchLifeInsuranceRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postFillLifeInsurance(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.clientApiPublic.postFillLifeInsurance(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getLifeInsuranceLegalRequirements(Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation) {
        return this.clientApiPublic.getLifeInsuranceLegalRequirements(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object updateLifeInsuranceLegalRequirements(UpdateLifeInsuranceLegalRequirementsRequest updateLifeInsuranceLegalRequirementsRequest, Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation) {
        return this.clientApiPublic.updateLifeInsuranceLegalRequirements(updateLifeInsuranceLegalRequirementsRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postAcceptLifeInsuranceProposal(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.clientApiPublic.postAcceptLifeInsuranceProposal(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postSignLifeInsuranceApplication(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.clientApiPublic.postSignLifeInsuranceApplication(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object signBrokerageMandate(SignBrokerageMandateRequest signBrokerageMandateRequest, Continuation<? super Unit> continuation) {
        Object signBrokerageMandate = this.client.signBrokerageMandate(signBrokerageMandateRequest, continuation);
        return signBrokerageMandate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? signBrokerageMandate : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        if (r13 == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r13 == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getWizardFlows(Activity activity, Wizard.Type type, Map<String, String> map, Continuation<? super Wizard> continuation) throws IllegalStateException {
        MfClientManager$getWizardFlows$1 mfClientManager$getWizardFlows$1;
        int i;
        String str;
        if (continuation instanceof MfClientManager$getWizardFlows$1) {
            mfClientManager$getWizardFlows$1 = (MfClientManager$getWizardFlows$1) continuation;
            if ((mfClientManager$getWizardFlows$1.label & Integer.MIN_VALUE) != 0) {
                mfClientManager$getWizardFlows$1.label -= Integer.MIN_VALUE;
                MfClientManager$getWizardFlows$1 mfClientManager$getWizardFlows$12 = mfClientManager$getWizardFlows$1;
                Object obj = mfClientManager$getWizardFlows$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientManager$getWizardFlows$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (DevelopmentToolsKt.developerOptionsEnabled() && DevelopmentToolsKt.customWizardEnabled(activity)) {
                        mfClientManager$getWizardFlows$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        mfClientManager$getWizardFlows$12.L$1 = type;
                        mfClientManager$getWizardFlows$12.L$2 = map;
                        mfClientManager$getWizardFlows$12.label = 1;
                        obj = getUser(mfClientManager$getWizardFlows$12);
                    } else {
                        str = null;
                        Wizard.Type type2 = type;
                        Map<String, String> map2 = map;
                        MfClient mfClient = this.client;
                        mfClientManager$getWizardFlows$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                        mfClientManager$getWizardFlows$12.L$1 = SpillingKt.nullOutSpilledVariable(type2);
                        mfClientManager$getWizardFlows$12.L$2 = SpillingKt.nullOutSpilledVariable(map2);
                        mfClientManager$getWizardFlows$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        mfClientManager$getWizardFlows$12.label = 2;
                        obj = mfClient.getWizardFlows(null, type2, map2, str, mfClientManager$getWizardFlows$12);
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        ApiResult apiResult = (ApiResult) obj;
                        if (apiResult instanceof ApiResult.Error) {
                            MfError mfError = ((ApiResult.Error) apiResult).getMfError();
                            throw new IllegalStateException(mfError != null ? mfError.getError() : null);
                        }
                        if (apiResult instanceof ApiResult.Success) {
                            return (Wizard) ((ApiResult.Success) apiResult).getValue();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Map<String, String> map3 = (Map) mfClientManager$getWizardFlows$12.L$2;
                    type = (Wizard.Type) mfClientManager$getWizardFlows$12.L$1;
                    Activity activity2 = (Activity) mfClientManager$getWizardFlows$12.L$0;
                    ResultKt.throwOnFailure(obj);
                    map = map3;
                    activity = activity2;
                }
                str = ((User) obj).getExternalId();
                Wizard.Type type22 = type;
                Map<String, String> map22 = map;
                MfClient mfClient2 = this.client;
                mfClientManager$getWizardFlows$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                mfClientManager$getWizardFlows$12.L$1 = SpillingKt.nullOutSpilledVariable(type22);
                mfClientManager$getWizardFlows$12.L$2 = SpillingKt.nullOutSpilledVariable(map22);
                mfClientManager$getWizardFlows$12.L$3 = SpillingKt.nullOutSpilledVariable(str);
                mfClientManager$getWizardFlows$12.label = 2;
                obj = mfClient2.getWizardFlows(null, type22, map22, str, mfClientManager$getWizardFlows$12);
            }
        }
        mfClientManager$getWizardFlows$1 = new MfClientManager$getWizardFlows$1(this, continuation);
        MfClientManager$getWizardFlows$1 mfClientManager$getWizardFlows$122 = mfClientManager$getWizardFlows$1;
        Object obj2 = mfClientManager$getWizardFlows$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientManager$getWizardFlows$122.label;
        if (i != 0) {
        }
        str = ((User) obj2).getExternalId();
        Wizard.Type type222 = type;
        Map<String, String> map222 = map;
        MfClient mfClient22 = this.client;
        mfClientManager$getWizardFlows$122.L$0 = SpillingKt.nullOutSpilledVariable(activity);
        mfClientManager$getWizardFlows$122.L$1 = SpillingKt.nullOutSpilledVariable(type222);
        mfClientManager$getWizardFlows$122.L$2 = SpillingKt.nullOutSpilledVariable(map222);
        mfClientManager$getWizardFlows$122.L$3 = SpillingKt.nullOutSpilledVariable(str);
        mfClientManager$getWizardFlows$122.label = 2;
        obj2 = mfClient22.getWizardFlows(null, type222, map222, str, mfClientManager$getWizardFlows$122);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUser(Continuation<? super User> continuation) {
        return this.clientApiPublic.getUser(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserLoginDetails(Continuation<? super LoginDetails> continuation) {
        return this.clientApiPublic.getUserLoginDetails(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserConsultant(Continuation<? super Consultant> continuation) {
        return this.clientApiPublic.getUserConsultant(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserContacts(Continuation<? super Contacts> continuation) {
        return this.clientApiPublic.getUserContacts(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object putUserContacts(Contacts contacts, Continuation<? super Contacts> continuation) {
        return this.clientApiPublic.putUserContacts(contacts, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserPersonalDetails(Continuation<? super PersonalDetails> continuation) {
        return this.clientApiPublic.getUserPersonalDetails(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserInvestorProfile(Continuation<? super InvestorProfile> continuation) {
        return this.clientApiPublic.getUserInvestorProfile(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserFinancialSummary(Continuation<? super FinancialSummary> continuation) {
        return this.clientApiPublic.getUserFinancialSummary(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserRequiredActions(Continuation<? super RequiredActionResponse> continuation) {
        return this.clientApiPublic.getUserRequiredActions(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserLegacyId(Continuation<? super String> continuation) {
        return getJWTStringParam(CLAIM_BASIC, "userId");
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserPlatform(Continuation<? super String> continuation) {
        return getJWTStringParam(CLAIM_BASIC, "platform");
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public String getUserJWT() {
        return getJWTToken();
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getDocuments(List<String> list, Continuation<? super List<Documents.Document>> continuation) {
        return this.clientApiPublic.getDocuments(list, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getDocument(String str, Continuation<? super ResponseBody> continuation) {
        return this.clientApiPublic.getDocument(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserIdentificationDocuments(List<? extends IdentificationDocument.Status> list, List<? extends IdentificationDocument.Type> list2, IdentificationDocument.RequestType requestType, Continuation<? super IdentificationDocumentsResponse> continuation) {
        return this.clientApiPublic.getUserIdentificationDocuments(list, list2, requestType, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPromotions(Continuation<? super PromotionsResponse> continuation) {
        return this.clientApiPublic.getPromotions(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPromotionsReferralCodes(Continuation<? super ReferralCodesResponse> continuation) {
        return this.clientApiPublic.getPromotionsReferralCodes(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postPromotionsApplyCode(String str, Continuation<? super ApplyPromoResponse> continuation) {
        return this.clientApiPublic.postPromotionsApplyCode(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postPromotionsVerifyCode(String str, String str2, String str3, Continuation<? super VerifyCodeResponse> continuation) {
        return this.clientApiPublic.postPromotionsVerifyCode(str, str2, str3, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getModelPortfolioComponents(String str, String str2, Continuation<? super ModelPortfolioComponents> continuation) {
        return this.clientApiPublic.getPortfolioSatellites(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object downloadFileByUrl(String str, Continuation<? super InputStream> continuation) {
        OkHttpClient okHttpClient = new OkHttpClient();
        return (InputStream) BuildersKt.runBlocking(Dispatchers.getIO(), new MfClientManager$downloadFileByUrl$2$1(new Request.Builder().url(str).build(), okHttpClient, null));
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getBenchmarks(List<? extends Product> list, Benchmark.Currency currency, Continuation<? super List<Benchmark>> continuation) {
        return this.clientApiPublic.getBenchmarks(list, currency, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getBenchmarkHistoricalPerformance(String str, BenchmarkPerformanceHistory.TimeFrameSize timeFrameSize, Continuation<? super BenchmarkPerformanceHistory> continuation) {
        return this.clientApiPublic.getBenchmarkHistoricalPerformance(str, timeFrameSize, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getFindCheckAndTransferRequests(String str, Continuation<? super PaginateResponse<FindCheckTransferResponse>> continuation) {
        return this.clientApiPublic.getFindCheckAndTransferRequests(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postFindCheckAndTransferRequest(FindCheckTransferRequest findCheckTransferRequest, Continuation<? super FindCheckTransferResponse> continuation) {
        return this.clientApiPublic.postFindCheckAndTransferRequest(findCheckTransferRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object deleteFindCheckAndTransferRequest(String str, Continuation<? super Unit> continuation) {
        Object deleteFindCheckAndTransferRequest = this.clientApiPublic.deleteFindCheckAndTransferRequest(str, continuation);
        return deleteFindCheckAndTransferRequest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteFindCheckAndTransferRequest : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object confirmFindCheckAndTransferRequest(String str, Continuation<? super FindCheckTransferResponse> continuation) {
        return this.clientApiPublic.confirmFindCheckAndTransferRequest(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserSignature(Continuation<? super UserSignature> continuation) {
        return this.clientApiPublic.getUserSignature(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postUserSignature(UserSignature userSignature, Continuation<? super Unit> continuation) {
        Object postUserSignature = this.clientApiPublic.postUserSignature(userSignature, continuation);
        return postUserSignature == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? postUserSignature : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postUserSignatureAddPermissions(UserSignaturePermissions userSignaturePermissions, Continuation<? super Unit> continuation) {
        Object postUserSignatureAddPermissions = this.clientApiPublic.postUserSignatureAddPermissions(userSignaturePermissions, continuation);
        return postUserSignatureAddPermissions == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? postUserSignatureAddPermissions : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getFindCheckAndTransferConversations(Continuation<? super PaginateResponse<PensionConversation>> continuation) {
        return this.clientApiPublic.getFindCheckAndTransferConversations(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postFindCheckAndTransferConversationMarkAsRead(String str, Continuation<? super PensionConversation> continuation) {
        return this.clientApiPublic.postFindCheckAndTransferConversationMarkAsRead(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getFindCheckAndTransferConversationMessages(String str, Continuation<? super PaginateResponse<PensionConversationMessage>> continuation) {
        return this.clientApiPublic.getFindCheckAndTransferConversationMessages(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postFindCheckAndTransferConversationMessage(String str, NewPensionConversationMessage newPensionConversationMessage, Continuation<? super PensionConversationMessage> continuation) {
        return this.clientApiPublic.postFindCheckAndTransferConversationMessage(str, newPensionConversationMessage, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserTermsAndConditionsStatus(Continuation<? super TermsAndConditionsStatus> continuation) {
        return this.clientApiPublic.getUserTermsAndConditionsStatus(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getRecurringTradingOrders(String str, String str2, String str3, Integer num, Integer num2, Continuation<? super PaginateResponse<TradingRecurringOrder>> continuation) {
        return this.clientApiPublic.getRecurringTradingOrders(str, str2, str3, num, num2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postRecurringTradingOrders(TradingRecurringOrderRequest tradingRecurringOrderRequest, Continuation<? super TradingRecurringOrder> continuation) {
        return this.clientApiPublic.postRecurringTradingOrders(tradingRecurringOrderRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object patchRecurringTradingOrders(String str, TradingRecurringOrderUpdateRequest tradingRecurringOrderUpdateRequest, Continuation<? super TradingRecurringOrder> continuation) {
        return this.clientApiPublic.patchRecurringTradingOrders(str, tradingRecurringOrderUpdateRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object cancelRecurringTradingOrder(String str, Continuation<? super Unit> continuation) {
        Object cancelRecurringTradingOrder = this.clientApiPublic.cancelRecurringTradingOrder(str, continuation);
        return cancelRecurringTradingOrder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cancelRecurringTradingOrder : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getRecurringTradingOrdersSummary(String str, Continuation<? super TradingRecurringOrdersSummary> continuation) {
        return this.clientApiPublic.getRecurringTradingOrdersSummary(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object updateRecurringTradingOrderDayOfMonth(TradingRecurringOrderDayOfMonthRequest tradingRecurringOrderDayOfMonthRequest, Continuation<? super Unit> continuation) {
        Object updateRecurringTradingOrderDayOfMonth = this.clientApiPublic.updateRecurringTradingOrderDayOfMonth(tradingRecurringOrderDayOfMonthRequest, continuation);
        return updateRecurringTradingOrderDayOfMonth == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateRecurringTradingOrderDayOfMonth : Unit.INSTANCE;
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPromoFreeFees(String str, Continuation<? super PromoFreeFees> continuation) {
        return this.clientApiPublic.getPromoFreeFees(str, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getProviders(String str, Integer num, Integer num2, String str2, Continuation<? super PaginateResponse<Provider>> continuation) {
        return this.clientApiPublic.getProviders(str, num, num2, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object postTransferIsa(TransferIsaRequest transferIsaRequest, Continuation<? super TransferIsaResponse> continuation) {
        return this.clientApiPublic.postTransferIsa(transferIsaRequest, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getTransferIsaList(Continuation<? super TransferIsaListResponse> continuation) {
        return this.clientApiPublic.getTransferIsaList(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getPortfolioHoldings(String str, String str2, String str3, Continuation<? super Holdings> continuation) {
        return this.clientApiPublic.getPortfolioHoldings(str, str2, str3, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getFxRate(String str, String str2, Continuation<? super FxRateResponse> continuation) {
        return this.clientApiPublic.getFxRate(str, str2, continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserCitizenships(Continuation<? super CitizenshipResponse> continuation) {
        return this.clientApiPublic.getUserCitizenships(continuation);
    }

    @Override // com.moneyfarm.data.http.MfClientManagerDelegate
    public Object getUserTaxResidence(Continuation<? super TaxResidenceResponse> continuation) {
        return this.clientApiPublic.getUserTaxResidence(continuation);
    }
}

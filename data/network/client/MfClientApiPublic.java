package com.moneyfarm.data.network.client;

import android.app.Activity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.data.network.AbsMfClient;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.network.model.PortfolioReportResponse;
import com.moneyfarm.data.network.service.MfApiPublic;
import com.moneyfarm.data.publicApi.Account;
import com.moneyfarm.data.publicApi.Activities;
import com.moneyfarm.data.publicApi.Allowance;
import com.moneyfarm.data.publicApi.AppPreferences;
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
import com.moneyfarm.data.publicApi.ManagementFeesResponse;
import com.moneyfarm.data.publicApi.MarketFees;
import com.moneyfarm.data.publicApi.ModelPortfolio;
import com.moneyfarm.data.publicApi.ModelPortfolioComponents;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.data.publicApi.PayeeDetails;
import com.moneyfarm.data.publicApi.PaymentReferenceRequest;
import com.moneyfarm.data.publicApi.PaymentReferenceResponse;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.data.publicApi.PortfolioApplicationRequest;
import com.moneyfarm.data.publicApi.PortfolioApplicationsResponse;
import com.moneyfarm.data.publicApi.PortfolioBreakdown;
import com.moneyfarm.data.publicApi.PortfolioDisinvestmentCreationRequest;
import com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest;
import com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequestsResponse;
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
import com.moneyfarm.data.publicApi.VideoCallParams;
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
import com.moneyfarm.data.publicApi.payment.ConfirmPaymentOrderRequest;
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
import com.moneyfarm.data.publicApi.trading.TradingOrderCancelStatusResponse;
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
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import com.rudderstack.android.sdk.core.MessageType;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Message;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* compiled from: MfClientApiPublic.kt */
@Metadata(d1 = {"\u0000\u0096\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0016\u0010,\u001a\u00020'2\u0006\u0010-\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u000e\u00101\u001a\u000202H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u00103\u001a\u0002042\u0006\u00105\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u000e\u00106\u001a\u000207H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u00108\u001a\u000207H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u00109\u001a\u00020:H\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u000e\u0010=\u001a\u00020>H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010?\u001a\u00020@H\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010A\u001a\u00020BH\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010C\u001a\u00020DH\u0086@¢\u0006\u0002\u0010\u0012J>\u0010E\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020I2\b\u0010K\u001a\u0004\u0018\u00010)2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020N0MH\u0086@¢\u0006\u0002\u0010OJ\u000e\u0010P\u001a\u00020QH\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020UH\u0086@¢\u0006\u0002\u0010VJ\u0016\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J2\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010\\0[2\n\u0010]\u001a\u00060^j\u0002`_2\b\u0010`\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010aJ\u001a\u0010b\u001a\u00020c2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010*J\u0016\u0010d\u001a\u00020X2\u0006\u0010e\u001a\u00020fH\u0086@¢\u0006\u0002\u0010gJ\u001e\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020)2\u0006\u0010Y\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJ\u001c\u0010l\u001a\b\u0012\u0004\u0012\u00020n0m2\u0006\u0010Y\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J>\u0010o\u001a\u00020p2\u0006\u0010Y\u001a\u00020)2\u000e\u0010q\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_2\u000e\u0010r\u001a\n\u0018\u00010^j\u0004\u0018\u0001`_2\u0006\u0010s\u001a\u00020)H\u0086@¢\u0006\u0002\u0010tJD\u0010u\u001a\b\u0012\u0004\u0012\u00020w0v2\u0006\u00100\u001a\u00020)2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010x\u001a\u0004\u0018\u00010)2\b\u0010y\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010zJ\u001e\u0010{\u001a\u00020w2\u0006\u00100\u001a\u00020)2\u0006\u0010Y\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJ-\u0010|\u001a\b\u0012\u0004\u0012\u00020}0m2\u0006\u00100\u001a\u00020)2\u0006\u0010Y\u001a\u00020)2\u0006\u0010~\u001a\u00020\u007fH\u0086@¢\u0006\u0003\u0010\u0080\u0001J)\u0010\u0081\u0001\u001a\u00020X2\u0006\u00100\u001a\u00020)2\u0006\u0010Y\u001a\u00020)2\u0007\u0010~\u001a\u00030\u0082\u0001H\u0086@¢\u0006\u0003\u0010\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00030\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J3\u0010\u0087\u0001\u001a\u00020X2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010)2\u0016\u0010\u0088\u0001\u001a\u0011\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010)0\u0089\u0001H\u0086@¢\u0006\u0003\u0010\u008a\u0001J\u0018\u0010\u008b\u0001\u001a\u00020X2\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J8\u0010\u008c\u0001\u001a\u00030\u008d\u00012\u0007\u0010\u0086\u0001\u001a\u00020)2\r\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020)0m2\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020)0mH\u0086@¢\u0006\u0003\u0010\u0090\u0001J\u0018\u0010\u0091\u0001\u001a\u0002072\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0018\u0010\u0092\u0001\u001a\u0002072\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J6\u0010\u0093\u0001\u001a\u0002072\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0094\u0001\u001a\u00020)2\b\u0010q\u001a\u0004\u0018\u00010)2\b\u0010r\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0003\u0010\u0095\u0001JH\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0094\u0001\u001a\u00020)2\u0007\u0010\u0098\u0001\u001a\u00020)2\b\u0010q\u001a\u0004\u0018\u00010)2\u0010\u0010\u0099\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u009a\u0001\u0018\u00010mH\u0086@¢\u0006\u0003\u0010\u009b\u0001J8\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010m2\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010\u0094\u0001\u001a\u00020)2\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020)0mH\u0086@¢\u0006\u0003\u0010\u009e\u0001J.\u0010\u009f\u0001\u001a\u00030 \u00012\u0007\u0010\u0086\u0001\u001a\u00020)2\b\u0010q\u001a\u0004\u0018\u00010)2\b\u0010r\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0003\u0010¡\u0001J5\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010m2\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020)0m2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020)0mH\u0086@¢\u0006\u0003\u0010¦\u0001J\u0019\u0010§\u0001\u001a\u00030£\u00012\u0007\u0010¨\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001a\u0010©\u0001\u001a\u00030£\u00012\u0007\u0010~\u001a\u00030ª\u0001H\u0086@¢\u0006\u0003\u0010«\u0001JQ\u0010¬\u0001\u001a\u00030£\u00012\u0007\u0010¨\u0001\u001a\u00020)2\f\b\u0002\u0010\u00ad\u0001\u001a\u0005\u0018\u00010®\u00012\u000b\b\u0002\u0010¯\u0001\u001a\u0004\u0018\u00010)2\f\b\u0002\u0010°\u0001\u001a\u0005\u0018\u00010±\u00012\f\b\u0002\u0010²\u0001\u001a\u0005\u0018\u00010±\u0001H\u0086@¢\u0006\u0003\u0010³\u0001J\u0018\u0010´\u0001\u001a\u00020X2\u0007\u0010¨\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J4\u0010µ\u0001\u001a\u00030¶\u00012\u0010\u0010·\u0001\u001a\u000b\u0012\u0004\u0012\u00020)\u0018\u00010¸\u00012\u000f\u0010¹\u0001\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010mH\u0086@¢\u0006\u0003\u0010º\u0001J\u0019\u0010»\u0001\u001a\u00030¼\u00012\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0016\u0010½\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010FH\u0086@¢\u0006\u0002\u0010\u0012J.\u0010¿\u0001\u001a\t\u0012\u0005\u0012\u00030¾\u00010F2\u0015\u0010\u0088\u0001\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)\u0018\u00010[H\u0086@¢\u0006\u0003\u0010À\u0001J=\u0010Á\u0001\u001a\u00020X2\t\u0010Â\u0001\u001a\u0004\u0018\u00010\t2\u0007\u0010¨\u0001\u001a\u00020)2 \u0010Ã\u0001\u001a\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010\\\u0018\u00010[\u0018\u00010Ä\u0001J'\u0010Å\u0001\u001a\b\u0012\u0004\u0012\u00020X0F2\u0007\u0010Æ\u0001\u001a\u00020)2\u0007\u0010Ç\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJ\u001e\u0010È\u0001\u001a\b\u0012\u0004\u0012\u00020X0F2\u0007\u0010Æ\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001c\u0010É\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ê\u00010m0FH\u0086@¢\u0006\u0002\u0010\u0012J\u0016\u0010Ë\u0001\u001a\t\u0012\u0005\u0012\u00030Ì\u00010vH\u0086@¢\u0006\u0002\u0010\u0012J\u0018\u0010Í\u0001\u001a\u00030Ì\u00012\u0006\u0010Y\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J0\u0010Î\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ï\u00010m0F2\u0011\b\u0002\u0010y\u001a\u000b\u0012\u0004\u0012\u00020)\u0018\u00010Ð\u0001H\u0086@¢\u0006\u0003\u0010Ñ\u0001Je\u0010Ò\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010v2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\t\u0010Ó\u0001\u001a\u0004\u0018\u00010)2\r\u0010y\u001a\t\u0012\u0004\u0012\u00020)0Ð\u00012\u000e\u0010Ô\u0001\u001a\t\u0012\u0004\u0012\u00020)0Ð\u00012\u000e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020)0Ð\u0001H\u0086@¢\u0006\u0003\u0010Ö\u0001J\u001f\u0010×\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010F2\u0007\u0010Ø\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0019\u0010Ù\u0001\u001a\u00020X2\u0007\u0010~\u001a\u00030Ú\u0001H\u0086@¢\u0006\u0003\u0010Û\u0001J)\u0010Ü\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010F2\u0007\u0010Ø\u0001\u001a\u00020)2\u0007\u0010e\u001a\u00030Ý\u0001H\u0086@¢\u0006\u0003\u0010Þ\u0001J#\u0010ß\u0001\u001a\t\u0012\u0005\u0012\u00030à\u00010F2\u000b\b\u0002\u0010á\u0001\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010*J \u0010â\u0001\u001a\t\u0012\u0005\u0012\u00030ã\u00010F2\u0007\u0010e\u001a\u00030ä\u0001H\u0086@¢\u0006\u0003\u0010å\u0001J&\u0010æ\u0001\u001a\u00030ç\u00012\b\u0010è\u0001\u001a\u00030±\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0003\u0010é\u0001J\u0019\u0010ê\u0001\u001a\u00020X2\u0007\u0010~\u001a\u00030ë\u0001H\u0086@¢\u0006\u0003\u0010ì\u0001J$\u0010í\u0001\u001a\u00030î\u00012\u0007\u0010ï\u0001\u001a\u00020)2\t\u0010á\u0001\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010kJ)\u0010ð\u0001\u001a\u00020X2 \u0010Ã\u0001\u001a\u001b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010\\\u0018\u00010[\u0018\u00010Ä\u0001J$\u0010ñ\u0001\u001a\u00020X2\u0007\u0010ò\u0001\u001a\u00020)2\u0012\u0010Ã\u0001\u001a\r\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010Ä\u0001J\u0016\u0010ó\u0001\u001a\t\u0012\u0005\u0012\u00030ô\u00010FH\u0086@¢\u0006\u0002\u0010\u0012J(\u0010õ\u0001\u001a\t\u0012\u0005\u0012\u00030ö\u00010m2\u000f\u0010÷\u0001\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010mH\u0086@¢\u0006\u0003\u0010ø\u0001J\u001b\u0010ù\u0001\u001a\u0005\u0018\u00010ú\u00012\u0007\u0010û\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J@\u0010ü\u0001\u001a\u00030ý\u00012\u000f\u0010y\u001a\u000b\u0012\u0005\u0012\u00030þ\u0001\u0018\u00010m2\u0010\u0010÷\u0001\u001a\u000b\u0012\u0005\u0012\u00030ÿ\u0001\u0018\u00010m2\n\u0010\u0080\u0002\u001a\u0005\u0018\u00010\u0081\u0002H\u0086@¢\u0006\u0003\u0010\u0082\u0002J\u0010\u0010\u0083\u0002\u001a\u00030\u0084\u0002H\u0086@¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0085\u0002\u001a\u00030\u0086\u0002H\u0086@¢\u0006\u0002\u0010\u0012J\u0019\u0010\u0087\u0002\u001a\u00030\u0088\u00022\u0007\u0010\u0089\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J,\u0010\u008a\u0002\u001a\u00030\u008b\u00022\u0007\u0010\u0089\u0002\u001a\u00020)2\u0007\u0010\u008c\u0002\u001a\u00020)2\u0007\u0010\u008d\u0002\u001a\u00020)H\u0086@¢\u0006\u0003\u0010¡\u0001J\u0016\u0010\u008e\u0002\u001a\t\u0012\u0005\u0012\u00030\u008f\u00020mH\u0086@¢\u0006\u0002\u0010\u0012J$\u0010\u0090\u0002\u001a\u00030\u0091\u00022\u0007\u0010\u0086\u0001\u001a\u00020)2\b\u0010\u0092\u0002\u001a\u00030\u0093\u0002H\u0086@¢\u0006\u0003\u0010\u0094\u0002J$\u0010\u0095\u0002\u001a\u00030\u0085\u00012\u0007\u0010\u0086\u0001\u001a\u00020)2\b\u0010\u0092\u0002\u001a\u00030\u0096\u0002H\u0086@¢\u0006\u0003\u0010\u0097\u0002J\"\u0010\u0098\u0002\u001a\u00030\u0099\u00022\u0007\u0010\u009a\u0002\u001a\u00020)2\u0007\u0010ï\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJD\u0010\u009b\u0002\u001a\u00030\u009c\u00022\u0007\u0010\u009a\u0002\u001a\u00020)2\u0007\u0010\u009d\u0002\u001a\u00020I2\n\u0010\u009e\u0002\u001a\u0005\u0018\u00010\u009f\u00022\n\u0010 \u0002\u001a\u0005\u0018\u00010\u009f\u00022\u0007\u0010ï\u0001\u001a\u00020)H\u0086@¢\u0006\u0003\u0010¡\u0002J#\u0010¢\u0002\u001a\u00030£\u00022\u0007\u0010¤\u0002\u001a\u00020)2\u0007\u0010~\u001a\u00030¥\u0002H\u0086@¢\u0006\u0003\u0010¦\u0002J!\u0010§\u0002\u001a\u00030£\u00022\u0007\u0010¤\u0002\u001a\u00020)2\u0006\u0010-\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJ8\u0010¨\u0002\u001a\u00030©\u00022\u0007\u0010¤\u0002\u001a\u00020)2\r\u0010ª\u0002\u001a\b\u0012\u0004\u0012\u00020I0m2\r\u0010«\u0002\u001a\b\u0012\u0004\u0012\u00020)0mH\u0086@¢\u0006\u0003\u0010\u0090\u0001J\u0019\u0010¬\u0002\u001a\u00030\u00ad\u00022\u0007\u0010¤\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J)\u0010®\u0002\u001a\t\u0012\u0005\u0012\u00030¯\u00020m2\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010y\u001a\u00030°\u0002H\u0086@¢\u0006\u0003\u0010±\u0002J$\u0010²\u0002\u001a\u00030¯\u00022\u0007\u0010\u0086\u0001\u001a\u00020)2\b\u0010³\u0002\u001a\u00030\u009f\u0002H\u0086@¢\u0006\u0003\u0010´\u0002J\"\u0010µ\u0002\u001a\u00030¯\u00022\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010¶\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJ\u001a\u0010·\u0002\u001a\u00030¸\u00022\u0007\u0010~\u001a\u00030¹\u0002H\u0086@¢\u0006\u0003\u0010º\u0002Jh\u0010»\u0002\u001a\t\u0012\u0005\u0012\u00030¸\u00020v2\u000f\u0010\u0086\u0001\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010m2\u000e\u0010y\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010m2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010m2\n\u0010¼\u0002\u001a\u0005\u0018\u00010½\u00022\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010IH\u0086@¢\u0006\u0003\u0010¾\u0002J\u0019\u0010¿\u0002\u001a\u00030¸\u00022\u0007\u0010À\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0019\u0010Á\u0002\u001a\u00030Â\u00022\u0007\u0010À\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J)\u0010Ã\u0002\u001a\t\u0012\u0005\u0012\u00030Â\u00020m2\u0007\u0010À\u0002\u001a\u00020)2\b\u0010y\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010kJZ\u0010Ä\u0002\u001a\t\u0012\u0005\u0012\u00030Å\u00020v2\u0007\u0010á\u0001\u001a\u00020)2\t\u0010Æ\u0002\u001a\u0004\u0018\u00010)2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\b\u0010x\u001a\u0004\u0018\u00010)2\u000f\u0010Ç\u0002\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010mH\u0086@¢\u0006\u0003\u0010È\u0002JN\u0010É\u0002\u001a\t\u0012\u0005\u0012\u00030Å\u00020v2\u0007\u0010Ê\u0002\u001a\u00020)2\u0007\u0010á\u0001\u001a\u00020)2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\u000f\u0010Ç\u0002\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010mH\u0086@¢\u0006\u0003\u0010Ë\u0002J+\u0010Ì\u0002\u001a\u00030Í\u00022\u0007\u0010á\u0001\u001a\u00020)2\u000f\u0010Ç\u0002\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010mH\u0086@¢\u0006\u0003\u0010Î\u0002J\u0019\u0010Ï\u0002\u001a\u00030Ð\u00022\u0007\u0010Ñ\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001a\u0010Ò\u0002\u001a\u00030Ó\u00022\u0007\u0010~\u001a\u00030¹\u0002H\u0087@¢\u0006\u0003\u0010º\u0002J\u001a\u0010Ô\u0002\u001a\u00030Õ\u00022\u0007\u0010~\u001a\u00030Ö\u0002H\u0086@¢\u0006\u0003\u0010×\u0002J\u001a\u0010Ø\u0002\u001a\u00030Ù\u00022\u0007\u0010~\u001a\u00030Ú\u0002H\u0086@¢\u0006\u0003\u0010Û\u0002J\u001a\u0010Ü\u0002\u001a\u00030Ý\u00022\u0007\u0010~\u001a\u00030Þ\u0002H\u0086@¢\u0006\u0003\u0010ß\u0002J\u001a\u0010à\u0002\u001a\u00030á\u00022\u0007\u0010~\u001a\u00030â\u0002H\u0086@¢\u0006\u0003\u0010ã\u0002J\u0019\u0010ä\u0002\u001a\u00030á\u00022\u0007\u0010å\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J#\u0010æ\u0002\u001a\u00030á\u00022\u0007\u0010å\u0002\u001a\u00020)2\u0007\u0010~\u001a\u00030ç\u0002H\u0086@¢\u0006\u0003\u0010è\u0002J\u0019\u0010é\u0002\u001a\u00030á\u00022\u0007\u0010å\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0010\u0010ê\u0002\u001a\u00030ë\u0002H\u0086@¢\u0006\u0002\u0010\u0012J\u001a\u0010ì\u0002\u001a\u00030ë\u00022\u0007\u0010~\u001a\u00030í\u0002H\u0086@¢\u0006\u0003\u0010î\u0002J\u0019\u0010ï\u0002\u001a\u00030á\u00022\u0007\u0010å\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0019\u0010ð\u0002\u001a\u00030á\u00022\u0007\u0010å\u0002\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J1\u0010ñ\u0002\u001a\t\u0012\u0005\u0012\u00030ò\u00020m2\u000e\u0010ó\u0002\u001a\t\u0012\u0005\u0012\u00030®\u00010m2\b\u0010ô\u0002\u001a\u00030õ\u0002H\u0086@¢\u0006\u0003\u0010ö\u0002J$\u0010÷\u0002\u001a\u00030ø\u00022\u0007\u0010\u0089\u0002\u001a\u00020)2\b\u0010ù\u0002\u001a\u00030ú\u0002H\u0086@¢\u0006\u0003\u0010û\u0002J \u0010ü\u0002\u001a\t\u0012\u0005\u0012\u00030ý\u00020v2\b\u0010y\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010*J\u001a\u0010þ\u0002\u001a\u00030ý\u00022\u0007\u0010~\u001a\u00030ÿ\u0002H\u0086@¢\u0006\u0003\u0010\u0080\u0003J\u0018\u0010\u0081\u0003\u001a\u00020X2\u0007\u0010\u0082\u0003\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0019\u0010\u0083\u0003\u001a\u00030ý\u00022\u0007\u0010\u0082\u0003\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0010\u0010\u0084\u0003\u001a\u00030\u0085\u0003H\u0086@¢\u0006\u0002\u0010\u0012J\u0019\u0010\u0086\u0003\u001a\u00020X2\u0007\u0010~\u001a\u00030\u0085\u0003H\u0086@¢\u0006\u0003\u0010\u0087\u0003J\u0019\u0010\u0088\u0003\u001a\u00020X2\u0007\u0010~\u001a\u00030\u0089\u0003H\u0086@¢\u0006\u0003\u0010\u008a\u0003J\u0016\u0010\u008b\u0003\u001a\t\u0012\u0005\u0012\u00030\u008c\u00030vH\u0086@¢\u0006\u0002\u0010\u0012J\u0019\u0010\u008d\u0003\u001a\u00030\u008c\u00032\u0007\u0010\u008e\u0003\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001f\u0010\u008f\u0003\u001a\t\u0012\u0005\u0012\u00030\u0090\u00030v2\u0007\u0010\u008e\u0003\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J$\u0010\u0091\u0003\u001a\u00030\u0090\u00032\u0007\u0010\u008e\u0003\u001a\u00020)2\b\u0010\u0092\u0003\u001a\u00030\u0093\u0003H\u0086@¢\u0006\u0003\u0010\u0094\u0003J\u0010\u0010\u0095\u0003\u001a\u00030\u0096\u0003H\u0086@¢\u0006\u0002\u0010\u0012JJ\u0010\u0097\u0003\u001a\t\u0012\u0005\u0012\u00030\u0098\u00030v2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010)2\b\u0010y\u001a\u0004\u0018\u00010)2\b\u00100\u001a\u0004\u0018\u00010)2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010IH\u0086@¢\u0006\u0003\u0010\u0099\u0003J\u001a\u0010\u009a\u0003\u001a\u00030\u0098\u00032\u0007\u0010~\u001a\u00030\u009b\u0003H\u0086@¢\u0006\u0003\u0010\u009c\u0003J\"\u0010\u009d\u0003\u001a\u00030\u0098\u00032\u0006\u0010Y\u001a\u00020)2\u0007\u0010~\u001a\u00030\u009e\u0003H\u0086@¢\u0006\u0003\u0010\u009f\u0003J\u0017\u0010 \u0003\u001a\u00020X2\u0006\u0010Y\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001b\u0010¡\u0003\u001a\u00030¢\u00032\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0002\u0010*J\u001a\u0010£\u0003\u001a\u00020X2\b\u0010¤\u0003\u001a\u00030¥\u0003H\u0086@¢\u0006\u0003\u0010¦\u0003J\u0019\u0010§\u0003\u001a\u00030¨\u00032\u0007\u0010©\u0003\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J?\u0010ª\u0003\u001a\t\u0012\u0005\u0012\u00030«\u00030v2\u0007\u0010¬\u0003\u001a\u00020)2\b\u0010H\u001a\u0004\u0018\u00010I2\b\u0010J\u001a\u0004\u0018\u00010I2\t\u0010\u00ad\u0003\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0003\u0010®\u0003J\u001a\u0010¯\u0003\u001a\u00030°\u00032\u0007\u0010e\u001a\u00030±\u0003H\u0086@¢\u0006\u0003\u0010²\u0003J\u0010\u0010³\u0003\u001a\u00030´\u0003H\u0086@¢\u0006\u0002\u0010\u0012J\"\u0010µ\u0003\u001a\u00030¶\u00032\u0007\u0010·\u0003\u001a\u00020)2\u0007\u0010¸\u0003\u001a\u00020)H\u0086@¢\u0006\u0002\u0010kJ-\u0010¹\u0003\u001a\u00030º\u00032\u0007\u0010\u0086\u0001\u001a\u00020)2\u0007\u0010»\u0003\u001a\u00020)2\b\u00100\u001a\u0004\u0018\u00010)H\u0086@¢\u0006\u0003\u0010¡\u0001J\u0018\u0010¼\u0003\u001a\u00020X2\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0019\u0010½\u0003\u001a\u00030¾\u00032\u0007\u0010\u0086\u0001\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u001a\u0010¿\u0003\u001a\u00030À\u00032\u0007\u0010~\u001a\u00030Á\u0003H\u0086@¢\u0006\u0003\u0010Â\u0003J\u0018\u0010Ã\u0003\u001a\u00030Ä\u00032\u0006\u0010-\u001a\u00020)H\u0086@¢\u0006\u0002\u0010*J\u0013\u0010Å\u0003\u001a\u0004\u0018\u00010)*\u00060^j\u0002`_H\u0002J*\u0010Æ\u0003\u001a\u00020X2\u001f\u0010Ç\u0003\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bj\u0004\u0018\u0001`\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0006\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bj\u0004\u0018\u0001`\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006È\u0003"}, d2 = {"Lcom/moneyfarm/data/network/client/MfClientApiPublic;", "Lcom/moneyfarm/data/network/AbsMfClient;", "api", "Lcom/moneyfarm/data/network/service/MfApiPublic;", "<init>", "(Lcom/moneyfarm/data/network/service/MfApiPublic;)V", "_errorFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlin/Pair;", "Landroid/app/Activity;", "Lcom/moneyfarm/data/network/model/MfError;", "Lcom/moneyfarm/data/network/model/ClientError;", "errorFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getErrorFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "getUser", "Lcom/moneyfarm/data/publicApi/user/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserLoginDetails", "Lcom/moneyfarm/data/publicApi/user/LoginDetails;", "getUserConsultant", "Lcom/moneyfarm/data/publicApi/user/Consultant;", "getUserContacts", "Lcom/moneyfarm/data/publicApi/user/Contacts;", "putUserContacts", "contacts", "(Lcom/moneyfarm/data/publicApi/user/Contacts;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserPersonalDetails", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "getUserInvestorProfile", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "getUserFinancialSummary", "Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "getUserRequiredActions", "Lcom/moneyfarm/data/publicApi/user/RequiredActionResponse;", "getUserTaxResidence", "Lcom/moneyfarm/data/publicApi/user/TaxResidenceResponse;", "generateForeignTaxReliefDocument", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "documentType", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForeignTaxReliefDocument", "submitForeignTaxReliefDocument", "documentId", "getTaxReliefAgreements", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefAgreementResponse;", "instrumentId", "getUserCitizenships", "Lcom/moneyfarm/data/publicApi/user/CitizenshipResponse;", "getAccount", "Lcom/moneyfarm/data/publicApi/Account;", "accountId", "getHistoricalMarketValueSeries", "Lcom/moneyfarm/data/publicApi/Series;", "getHistoricalNetContributionSeries", "getAllowanceISA", "Lcom/moneyfarm/data/publicApi/Allowance;", "getAllowanceJISA", "beneficiaryId", "getProducts", "Lcom/moneyfarm/data/publicApi/Products;", "getCustomerSegment", "Lcom/moneyfarm/data/publicApi/CustomerSegment;", "getCustomerPackages", "Lcom/moneyfarm/data/publicApi/CustomerPackages;", "getUserCustomerPackage", "Lcom/moneyfarm/data/publicApi/user/CustomerPackage;", "getActivities", "Lcom/moneyfarm/data/utils/ApiResult;", "Lcom/moneyfarm/data/publicApi/Activities;", MessageType.PAGE, "", "pageSize", "fromDate", "cashFlowMetadataType", "", "Lcom/moneyfarm/data/publicApi/Activities$Entry$Metadata$Type;", "(IILjava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointments", "Lcom/moneyfarm/data/publicApi/Appointments;", "bookAppointment", "Lcom/moneyfarm/data/publicApi/Appointment;", "appointmentRequest", "Lcom/moneyfarm/data/publicApi/AppointmentRequest;", "(Lcom/moneyfarm/data/publicApi/AppointmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAppointment", "", "id", "getAppointmentsAvailability", "", "", "epochTime", "", "Lcom/moneyfarm/domain/entities/DateTime;", "category", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsCategories", "Lcom/moneyfarm/data/publicApi/AppointmentCategories;", "bookImmediateCallback", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/data/publicApi/ImmediateCallback;", "(Lcom/moneyfarm/data/publicApi/ImmediateCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstrument", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "language", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstrumentTickSize", "", "Lcom/moneyfarm/data/publicApi/instruments/TickSizeResponse;", "getSeriesOfHistoryMarketPrice", "Lcom/moneyfarm/data/publicApi/HistoryMarketPrice;", "from", TypedValues.TransitionType.S_TO, "frequency", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateActions", "Lcom/moneyfarm/data/publicApi/PaginateResponse;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "sort", "status", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateAction", "calculateElectionOptions", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "request", "Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "electCorporateAction", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolio", "Lcom/moneyfarm/data/publicApi/Portfolio;", "portfolioId", "updatePortfolio", Message.JsonKeys.PARAMS, "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getPortfolioPerformances", "Lcom/moneyfarm/data/publicApi/PortfolioPerformances;", "performanceTypes", "periods", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalMarketValueSeries", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries;", "performanceType", "exclusions", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries$Exclusion;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/data/publicApi/HistoricalAnnualizedPerformance;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioMarketValueBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivePortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "productIds", "statuses", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "applicationId", "postPortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "(Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "product", "Lcom/moneyfarm/data/publicApi/Product;", "portfolioName", ProductIntroRoute.ProductIntroName.IS_TRANSFER, "", ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Product;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolioApplications", "getPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "portfolioIds", "", "criteria", "(Ljava/util/Collection;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioPromotionInterests", "Lcom/moneyfarm/data/publicApi/PortfolioPromotionInterests;", "getAppPreferences", "Lcom/moneyfarm/data/publicApi/AppPreferences;", "updateAppPreferences", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postKycSdkToken", "activity", "callback", "Lcom/moneyfarm/data/network/client/MfClientManager$MFCallback;", "updatePushToken", "deviceId", "fcmToken", "deletePushToken", "getMFAEnrollments", "Lcom/moneyfarm/data/publicApi/AuthEnrollment;", "getBankAccounts", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "getBankAccount", "getPaymentOrders", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "", "([Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentOrdersPaginated", "portfolioID", "frequencyType", "paymentMethod", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPaymentOrder", "paymentId", "createPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/ConfirmPaymentOrderRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/payment/ConfirmPaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentsCoordinates", "Lcom/moneyfarm/data/publicApi/PayeeDetails;", "productId", "createPaymentReference", "Lcom/moneyfarm/data/publicApi/PaymentReferenceResponse;", "Lcom/moneyfarm/data/publicApi/PaymentReferenceRequest;", "(Lcom/moneyfarm/data/publicApi/PaymentReferenceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvestmentOrders", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvestmentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioSatellites", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "legalEntityId", "getUserNotificationsReference", "sendOTP", "bearer", "videoCallParams", "Lcom/moneyfarm/data/publicApi/VideoCallParams;", "getDocuments", "Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "documentTypes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocument", "Lokhttp3/ResponseBody;", "uuid", "getUserIdentificationDocuments", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocumentsResponse;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "requestType", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromotions", "Lcom/moneyfarm/data/publicApi/promotions/PromotionsResponse;", "getPromotionsReferralCodes", "Lcom/moneyfarm/data/publicApi/promotions/ReferralCodesResponse;", "postPromotionsApplyCode", "Lcom/moneyfarm/data/publicApi/promotions/ApplyPromoResponse;", "code", "postPromotionsVerifyCode", "Lcom/moneyfarm/data/publicApi/promotions/VerifyCodeResponse;", MediaCallbackResultReceiver.KEY_COUNTRY, "partner", "getFees", "Lcom/moneyfarm/data/publicApi/ManagementFees;", "askPortfolioRecommendations", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "payload", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePortfolioModel", "Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolio", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "modelPortfolioId", "getProjectedValues", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "years", "initialPortfolioValue", "", "monthlyContribution", "(Ljava/lang/String;ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportGenerate", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReport;", "recommendationId", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportAccept", "postRecommendationExAnteCostsAndCharges", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "periodYears", "modelPortfolioIds", "verifyRecommendationSustainability", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsSustainability;", "getPortfolioDisinvestmentRequests", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioDisinvestmentRequests", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "(Ljava/lang/String;Ljava/lang/Number;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPortfolioDisinvestmentRequests", "disinvestmentRequestId", "createTradingOrder", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrder", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderById", "orderId", "cancelTradingOrderById", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderCancelStatus;", "getTradingCancellationRequest", "getTradingOrderInstrument", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "collectionId", "assetTypes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrumentDiscover", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCollections", "Lcom/moneyfarm/data/publicApi/trading/TradingCollectionsResponse;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentExchangeStatus", "Lcom/moneyfarm/data/publicApi/ExchangeStatus;", "exchangeId", "calculateMarketFees", "Lcom/moneyfarm/data/publicApi/MarketFees;", "getMarketsFees", "Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTaxes", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesResponse;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTradingRules", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLifeInsurance", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "patchLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFillLifeInsurance", "getLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse;", "updateLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAcceptLifeInsuranceProposal", "postSignLifeInsuranceApplication", "getBenchmarks", "Lcom/moneyfarm/data/publicApi/Benchmark;", ECommerceParamNames.PRODUCTS, "currency", "Lcom/moneyfarm/data/publicApi/Benchmark$Currency;", "(Ljava/util/List;Lcom/moneyfarm/data/publicApi/Benchmark$Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory;", "timeFrameSize", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferRequests", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "postFindCheckAndTransferRequest", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "(Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFindCheckAndTransferRequest", "findCheckTransferId", "confirmFindCheckAndTransferRequest", "getUserSignature", "Lcom/moneyfarm/data/publicApi/user/UserSignature;", "postUserSignature", "(Lcom/moneyfarm/data/publicApi/user/UserSignature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postUserSignatureAddPermissions", "Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;", "(Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferConversations", "Lcom/moneyfarm/data/publicApi/pension/PensionConversation;", "postFindCheckAndTransferConversationMarkAsRead", "conversationId", "getFindCheckAndTransferConversationMessages", "Lcom/moneyfarm/data/publicApi/pension/PensionConversationMessage;", "postFindCheckAndTransferConversationMessage", "newPensionConversationMessage", "Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/data/publicApi/TermsAndConditionsStatus;", "getRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRecurringTradingOrder", "getRecurringTradingOrdersSummary", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrdersSummary;", "updateRecurringTradingOrderDayOfMonth", "updateOrderDayOfMonthRequest", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromoFreeFees", "Lcom/moneyfarm/data/publicApi/trading/PromoFreeFees;", "url", "getProviders", "Lcom/moneyfarm/data/publicApi/Provider;", "investmentType", "searchByName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTransferIsa", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransferIsaList", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaListResponse;", "getFxRate", "Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "baseCurrency", "quoteCurrency", "getPortfolioHoldings", "Lcom/moneyfarm/data/publicApi/Holdings;", "strategy", "createPortfolioReport", "getPortfolioReport", "Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "generateExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportResponse;", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;", "(Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse;", "toServerWithTimeFormat", "notifyError", "error", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfClientApiPublic implements AbsMfClient {
    private final MutableSharedFlow<Pair<Activity, MfError>> _errorFlow;
    private final MfApiPublic api;

    public MfClientApiPublic(MfApiPublic api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
        this._errorFlow = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_LATEST, 1, null);
    }

    @Override // com.moneyfarm.data.network.AbsMfClient
    public <T> Object handleApiCall(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super ApiResult<? extends T>> continuation) {
        return super.handleApiCall(function1, continuation);
    }

    public final SharedFlow<Pair<Activity, MfError>> getErrorFlow() {
        return this._errorFlow;
    }

    public final Object getUser(Continuation<? super User> continuation) {
        return this.api.getUser(continuation);
    }

    public final Object getUserLoginDetails(Continuation<? super LoginDetails> continuation) {
        return this.api.getUserLoginDetails(continuation);
    }

    public final Object getUserConsultant(Continuation<? super Consultant> continuation) {
        return this.api.getUserConsultant(continuation);
    }

    public final Object getUserContacts(Continuation<? super Contacts> continuation) {
        return this.api.getUserContacts(continuation);
    }

    public final Object putUserContacts(Contacts contacts, Continuation<? super Contacts> continuation) {
        return this.api.putUserContacts(contacts, continuation);
    }

    public final Object getUserPersonalDetails(Continuation<? super PersonalDetails> continuation) {
        return this.api.getUserPersonalDetails(continuation);
    }

    public final Object getUserInvestorProfile(Continuation<? super InvestorProfile> continuation) {
        return this.api.getUserInvestorProfile(continuation);
    }

    public final Object getUserFinancialSummary(Continuation<? super FinancialSummary> continuation) {
        return this.api.getUserFinancialSummary(continuation);
    }

    public final Object getUserRequiredActions(Continuation<? super RequiredActionResponse> continuation) {
        return this.api.getUserRequiredActions(continuation);
    }

    public final Object getUserTaxResidence(Continuation<? super TaxResidenceResponse> continuation) {
        return this.api.getUserTaxResidence(continuation);
    }

    public final Object generateForeignTaxReliefDocument(String str, Continuation<? super TaxReliefResponse> continuation) {
        return this.api.generateForeignTaxReliefDocument(str, continuation);
    }

    public final Object getForeignTaxReliefDocument(String str, Continuation<? super TaxReliefResponse> continuation) {
        return this.api.getForeignTaxReliefDocument(str, continuation);
    }

    public final Object submitForeignTaxReliefDocument(String str, Continuation<? super TaxReliefResponse> continuation) {
        return this.api.submitForeignTaxReliefDocument(str, continuation);
    }

    public final Object getTaxReliefAgreements(String str, Continuation<? super TaxReliefAgreementResponse> continuation) {
        return this.api.getTaxReliefAgreements(str, continuation);
    }

    public final Object getUserCitizenships(Continuation<? super CitizenshipResponse> continuation) {
        return this.api.getUserCitizenships(continuation);
    }

    public final Object getAccount(String str, Continuation<? super Account> continuation) {
        return this.api.getAccount(str, continuation);
    }

    public final Object getHistoricalMarketValueSeries(Continuation<? super Series> continuation) {
        return this.api.getHistoricalMarketValueSeries(continuation);
    }

    public final Object getHistoricalNetContributionSeries(Continuation<? super Series> continuation) {
        return this.api.getHistoricalNetContributionSeries(continuation);
    }

    public final Object getAllowanceISA(Continuation<? super Allowance> continuation) {
        return this.api.getAllowanceISA(continuation);
    }

    public final Object getAllowanceJISA(String str, Continuation<? super Allowance> continuation) {
        return this.api.getAllowanceJISA(str, continuation);
    }

    public final Object getProducts(Continuation<? super Products> continuation) {
        return this.api.getProducts(continuation);
    }

    public final Object getCustomerSegment(Continuation<? super CustomerSegment> continuation) {
        return this.api.getCustomerSegment(continuation);
    }

    public final Object getCustomerPackages(Continuation<? super CustomerPackages> continuation) {
        return this.api.getCustomerPackages(continuation);
    }

    public final Object getUserCustomerPackage(Continuation<? super CustomerPackage> continuation) {
        return this.api.getUserCustomerPackage(continuation);
    }

    public static /* synthetic */ Object getActivities$default(MfClientApiPublic mfClientApiPublic, int i, int i2, String str, Set set, Continuation continuation, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            set = SetsKt.emptySet();
        }
        return mfClientApiPublic.getActivities(i, i2, str, set, continuation);
    }

    public final Object getActivities(int i, int i2, String str, Set<? extends Activities.Entry.Metadata.Type> set, Continuation<? super ApiResult<Activities>> continuation) {
        return handleApiCall(new MfClientApiPublic$getActivities$2(this, i, i2, str, set, null), continuation);
    }

    public final Object getAppointments(Continuation<? super Appointments> continuation) {
        return this.api.getAppointments(continuation);
    }

    public final Object bookAppointment(AppointmentRequest appointmentRequest, Continuation<? super Appointment> continuation) {
        return this.api.bookAppointment(appointmentRequest, continuation);
    }

    public final Object deleteAppointment(String str, Continuation<? super Unit> continuation) {
        Object deleteAppointment = this.api.deleteAppointment(str, continuation);
        return deleteAppointment == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteAppointment : Unit.INSTANCE;
    }

    public final Object getAppointmentsAvailability(long j, String str, Continuation<? super Map<String, ? extends Object>> continuation) {
        MfApiPublic mfApiPublic = this.api;
        MfDateUtils mfDateUtils = MfDateUtils.INSTANCE;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        Unit unit = Unit.INSTANCE;
        String parseServerDate = mfDateUtils.parseServerDate(calendar);
        if (parseServerDate == null) {
            parseServerDate = "";
        }
        if (str == null) {
            str = "";
        }
        return mfApiPublic.getAppointmentsAvailability(parseServerDate, str, continuation);
    }

    public static /* synthetic */ Object getAppointmentsCategories$default(MfClientApiPublic mfClientApiPublic, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return mfClientApiPublic.getAppointmentsCategories(str, continuation);
    }

    public final Object getAppointmentsCategories(String str, Continuation<? super AppointmentCategories> continuation) {
        return this.api.getAppointmentsCategories(str, continuation);
    }

    public final Object bookImmediateCallback(ImmediateCallback immediateCallback, Continuation<? super Unit> continuation) {
        Object bookImmediateCallback = this.api.bookImmediateCallback(immediateCallback, continuation);
        return bookImmediateCallback == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? bookImmediateCallback : Unit.INSTANCE;
    }

    public final Object getInstrument(String str, String str2, Continuation<? super DetailedInstrument> continuation) {
        return this.api.getInstrument(str, str2, continuation);
    }

    public final Object getInstrumentTickSize(String str, Continuation<? super List<TickSizeResponse>> continuation) {
        return this.api.getInstrumentTickSize(str, continuation);
    }

    public final Object getSeriesOfHistoryMarketPrice(String str, Long l, Long l2, String str2, Continuation<? super HistoryMarketPrice> continuation) {
        return this.api.getSeriesOfHistoryMarketPrice(str, l != null ? toServerWithTimeFormat(l.longValue()) : null, l2 != null ? toServerWithTimeFormat(l2.longValue()) : null, str2, continuation);
    }

    public final Object getCorporateActions(String str, Integer num, Integer num2, String str2, String str3, Continuation<? super PaginateResponse<CorporateAction>> continuation) {
        return this.api.getCorporateActions(str, num, num2, str2, str3, continuation);
    }

    public final Object getCorporateAction(String str, String str2, Continuation<? super CorporateAction> continuation) {
        return this.api.getCorporateAction(str, str2, continuation);
    }

    public final Object calculateElectionOptions(String str, String str2, CalculateElectionOptionsRequest calculateElectionOptionsRequest, Continuation<? super List<CorporateActionElectionOption>> continuation) {
        return this.api.calculateElectionOptions(str, str2, calculateElectionOptionsRequest, continuation);
    }

    public final Object electCorporateAction(String str, String str2, CorporateActionElectRequest corporateActionElectRequest, Continuation<? super Unit> continuation) {
        Object electCorporateAction = this.api.electCorporateAction(str, str2, corporateActionElectRequest, continuation);
        return electCorporateAction == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? electCorporateAction : Unit.INSTANCE;
    }

    public final Object getPortfolio(String str, Continuation<? super Portfolio> continuation) {
        return this.api.getPortfolio(str, continuation);
    }

    public final Object updatePortfolio(String str, Map<String, String> map, Continuation<? super Unit> continuation) {
        Object updatePortfolio = this.api.updatePortfolio(str, map, continuation);
        return updatePortfolio == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updatePortfolio : Unit.INSTANCE;
    }

    public final Object closePortfolio(String str, Continuation<? super Unit> continuation) {
        Object closePortfolio = this.api.closePortfolio(str, continuation);
        return closePortfolio == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? closePortfolio : Unit.INSTANCE;
    }

    public final Object getPortfolioPerformances(String str, List<String> list, List<String> list2, Continuation<? super PortfolioPerformances> continuation) {
        return this.api.getPortfolioPerformances(str, CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null), CollectionsKt.joinToString$default(list2, ",", null, null, 0, null, null, 62, null), continuation);
    }

    public final Object getPortfolioHistoricalMarketValueSeries(String str, Continuation<? super Series> continuation) {
        return this.api.getPortfolioHistoricalMarketValueSeries(str, continuation);
    }

    public final Object getPortfolioHistoricalNetContributionSeries(String str, Continuation<? super Series> continuation) {
        return this.api.getPortfolioHistoricalNetContributionSeries(str, continuation);
    }

    public final Object getPortfolioHistoricalPerformanceSeries(String str, String str2, String str3, String str4, Continuation<? super Series> continuation) {
        return this.api.getPortfolioHistoricalPerformanceSeries(str, str2, str3, str4, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getPortfolioHistoricalPerformanceTimeFramedSeries$lambda$1(TimeFramedSeries.Exclusion it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public final Object getPortfolioHistoricalPerformanceTimeFramedSeries(String str, String str2, String str3, String str4, List<? extends TimeFramedSeries.Exclusion> list, Continuation<? super TimeFramedSeries> continuation) {
        return this.api.getPortfolioHistoricalPerformanceTimeFramedSeries(str, str2, str3, str4, list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.network.client.MfClientApiPublic$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence portfolioHistoricalPerformanceTimeFramedSeries$lambda$1;
                portfolioHistoricalPerformanceTimeFramedSeries$lambda$1 = MfClientApiPublic.getPortfolioHistoricalPerformanceTimeFramedSeries$lambda$1((TimeFramedSeries.Exclusion) obj);
                return portfolioHistoricalPerformanceTimeFramedSeries$lambda$1;
            }
        }, 30, null) : null, continuation);
    }

    public final Object getPortfolioHistoricalAnnualizedPerformances(String str, String str2, List<String> list, Continuation<? super List<HistoricalAnnualizedPerformance>> continuation) {
        return this.api.getPortfolioHistoricalAnnualizedPerformances(str, str2, CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null), continuation);
    }

    public final Object getPortfolioMarketValueBreakdown(String str, String str2, String str3, Continuation<? super PortfolioMarketValueBreakdown> continuation) {
        return this.api.getPortfolioMarketValueBreakdown(str, str2, str3, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getActivePortfolioApplications(List<String> list, List<String> list2, Continuation<? super List<PortfolioApplication>> continuation) {
        MfClientApiPublic$getActivePortfolioApplications$1 mfClientApiPublic$getActivePortfolioApplications$1;
        int i;
        if (continuation instanceof MfClientApiPublic$getActivePortfolioApplications$1) {
            mfClientApiPublic$getActivePortfolioApplications$1 = (MfClientApiPublic$getActivePortfolioApplications$1) continuation;
            if ((mfClientApiPublic$getActivePortfolioApplications$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$getActivePortfolioApplications$1.label -= Integer.MIN_VALUE;
                MfClientApiPublic$getActivePortfolioApplications$1 mfClientApiPublic$getActivePortfolioApplications$12 = mfClientApiPublic$getActivePortfolioApplications$1;
                Object obj = mfClientApiPublic$getActivePortfolioApplications$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$getActivePortfolioApplications$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    String joinToString$default = CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null);
                    String joinToString$default2 = CollectionsKt.joinToString$default(list2, ",", null, null, 0, null, null, 62, null);
                    mfClientApiPublic$getActivePortfolioApplications$12.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    mfClientApiPublic$getActivePortfolioApplications$12.L$1 = SpillingKt.nullOutSpilledVariable(list2);
                    mfClientApiPublic$getActivePortfolioApplications$12.label = 1;
                    obj = MfApiPublic.getActivePortfolioApplications$default(mfApiPublic, joinToString$default, joinToString$default2, 0, 0, mfClientApiPublic$getActivePortfolioApplications$12, 12, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((PortfolioApplicationsResponse) obj).getItems();
            }
        }
        mfClientApiPublic$getActivePortfolioApplications$1 = new MfClientApiPublic$getActivePortfolioApplications$1(this, continuation);
        MfClientApiPublic$getActivePortfolioApplications$1 mfClientApiPublic$getActivePortfolioApplications$122 = mfClientApiPublic$getActivePortfolioApplications$1;
        Object obj2 = mfClientApiPublic$getActivePortfolioApplications$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$getActivePortfolioApplications$122.label;
        if (i != 0) {
        }
        return ((PortfolioApplicationsResponse) obj2).getItems();
    }

    public final Object getPortfolioApplication(String str, Continuation<? super PortfolioApplication> continuation) {
        return this.api.getPortfolioApplication(str, continuation);
    }

    public final Object postPortfolioApplications(PortfolioApplicationRequest portfolioApplicationRequest, Continuation<? super PortfolioApplication> continuation) {
        return this.api.postPortfolioApplications(portfolioApplicationRequest, continuation);
    }

    public static /* synthetic */ Object patchPortfolioApplications$default(MfClientApiPublic mfClientApiPublic, String str, Product product, String str2, Boolean bool, Boolean bool2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            product = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        }
        return mfClientApiPublic.patchPortfolioApplications(str, product, str2, bool, bool2, continuation);
    }

    public final Object patchPortfolioApplications(String str, Product product, String str2, Boolean bool, Boolean bool2, Continuation<? super PortfolioApplication> continuation) {
        MfApiPublic mfApiPublic = this.api;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 != null) {
            linkedHashMap.put("portfolioName", str2);
        }
        if (bool != null || bool2 != null) {
            Map createMapBuilder = MapsKt.createMapBuilder();
            if (product != null) {
                createMapBuilder.put("id", product.getKey());
            }
            Map createMapBuilder2 = MapsKt.createMapBuilder();
            if (bool != null) {
                createMapBuilder2.put(ProductIntroRoute.ProductIntroName.IS_TRANSFER, Boxing.boxBoolean(bool.booleanValue()));
            }
            if (bool2 != null) {
                createMapBuilder2.put(ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, Boxing.boxBoolean(bool2.booleanValue()));
            }
            Unit unit = Unit.INSTANCE;
            createMapBuilder.put("details", MapsKt.build(createMapBuilder2));
            Unit unit2 = Unit.INSTANCE;
            linkedHashMap.put("product", MapsKt.build(createMapBuilder));
        }
        Unit unit3 = Unit.INSTANCE;
        return mfApiPublic.patchPortfolioApplications(str, linkedHashMap, continuation);
    }

    public final Object closePortfolioApplications(String str, Continuation<? super Unit> continuation) {
        Object closePortfolioApplications = this.api.closePortfolioApplications(str, continuation);
        return closePortfolioApplications == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? closePortfolioApplications : Unit.INSTANCE;
    }

    public final Object getPortfolioBreakdown(Collection<String> collection, List<String> list, Continuation<? super PortfolioBreakdown> continuation) {
        return this.api.getPortfolioBreakdown(collection != null ? CollectionsKt.joinToString$default(collection, ",", null, null, 0, null, null, 62, null) : null, list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null, continuation);
    }

    public final Object getPortfolioPromotionInterests(String str, Continuation<? super PortfolioPromotionInterests> continuation) {
        return this.api.getPortfolioPromotionInterests(str, continuation);
    }

    public final Object getAppPreferences(Continuation<? super ApiResult<AppPreferences>> continuation) {
        return handleApiCall(new MfClientApiPublic$getAppPreferences$2(this, null), continuation);
    }

    public final Object updateAppPreferences(Map<String, String> map, Continuation<? super ApiResult<AppPreferences>> continuation) {
        return handleApiCall(new MfClientApiPublic$updateAppPreferences$2(this, map, null), continuation);
    }

    public final void postKycSdkToken(Activity activity, String applicationId, MfClientManager.MFCallback<? super Map<String, ? extends Object>> callback) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.api.postKycSdkToken(MapsKt.mapOf(TuplesKt.to("applicationId", applicationId))).enqueue(new MfClientApiPublic$postKycSdkToken$1(activity, callback, this));
    }

    public final Object updatePushToken(String str, String str2, Continuation<? super ApiResult<Unit>> continuation) {
        return handleApiCall(new MfClientApiPublic$updatePushToken$2(this, str, str2, null), continuation);
    }

    public final Object deletePushToken(String str, Continuation<? super ApiResult<Unit>> continuation) {
        return handleApiCall(new MfClientApiPublic$deletePushToken$2(this, str, null), continuation);
    }

    public final Object getMFAEnrollments(Continuation<? super ApiResult<? extends List<AuthEnrollment>>> continuation) {
        return handleApiCall(new MfClientApiPublic$getMFAEnrollments$2(this, null), continuation);
    }

    public final Object getBankAccounts(Continuation<? super PaginateResponse<BankAccount>> continuation) {
        return this.api.getBankAccounts(continuation);
    }

    public final Object getBankAccount(String str, Continuation<? super BankAccount> continuation) {
        return this.api.getBankAccount(str, continuation);
    }

    public static /* synthetic */ Object getPaymentOrders$default(MfClientApiPublic mfClientApiPublic, String[] strArr, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            strArr = null;
        }
        return mfClientApiPublic.getPaymentOrders(strArr, continuation);
    }

    public final Object getPaymentOrders(String[] strArr, Continuation<? super ApiResult<? extends List<PaymentOrder>>> continuation) {
        return handleApiCall(new MfClientApiPublic$getPaymentOrders$2(this, strArr, null), continuation);
    }

    public final Object getPaymentOrdersPaginated(Integer num, Integer num2, String str, String[] strArr, String[] strArr2, String[] strArr3, Continuation<? super PaginateResponse<PaymentOrder>> continuation) {
        MfApiPublic mfApiPublic = this.api;
        String[] strArr4 = !(strArr.length == 0) ? strArr : null;
        String joinToString$default = strArr4 != null ? ArraysKt.joinToString$default(strArr4, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
        String[] strArr5 = !(strArr2.length == 0) ? strArr2 : null;
        String joinToString$default2 = strArr5 != null ? ArraysKt.joinToString$default(strArr5, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
        String[] strArr6 = strArr3;
        if (strArr6.length == 0) {
            strArr6 = null;
        }
        return mfApiPublic.getPaymentOrdersPaginated(num, num2, str, joinToString$default, joinToString$default2, strArr6 != null ? ArraysKt.joinToString$default(strArr6, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null, continuation);
    }

    public final Object cancelPaymentOrder(String str, Continuation<? super ApiResult<PaymentOrder>> continuation) {
        return handleApiCall(new MfClientApiPublic$cancelPaymentOrder$2(this, str, null), continuation);
    }

    public final Object createPaymentOrder(CreatePaymentOrderRequest createPaymentOrderRequest, Continuation<? super Unit> continuation) {
        Object createPaymentOrder = this.api.createPaymentOrder(createPaymentOrderRequest, continuation);
        return createPaymentOrder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? createPaymentOrder : Unit.INSTANCE;
    }

    public final Object confirmPaymentOrder(String str, ConfirmPaymentOrderRequest confirmPaymentOrderRequest, Continuation<? super ApiResult<PaymentOrder>> continuation) {
        return handleApiCall(new MfClientApiPublic$confirmPaymentOrder$2(this, str, confirmPaymentOrderRequest, null), continuation);
    }

    public static /* synthetic */ Object getPaymentsCoordinates$default(MfClientApiPublic mfClientApiPublic, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return mfClientApiPublic.getPaymentsCoordinates(str, continuation);
    }

    public final Object getPaymentsCoordinates(String str, Continuation<? super ApiResult<PayeeDetails>> continuation) {
        return handleApiCall(new MfClientApiPublic$getPaymentsCoordinates$2(this, str, null), continuation);
    }

    public final Object createPaymentReference(PaymentReferenceRequest paymentReferenceRequest, Continuation<? super ApiResult<PaymentReferenceResponse>> continuation) {
        return handleApiCall(new MfClientApiPublic$createPaymentReference$2(this, paymentReferenceRequest, null), continuation);
    }

    public final Object getInvestmentOrders(boolean z, String str, Continuation<? super InvestmentOrders> continuation) {
        return this.api.getInvestmentOrders(z, str, continuation);
    }

    public final Object createInvestmentOrder(CreateInvestmentOrderRequest createInvestmentOrderRequest, Continuation<? super Unit> continuation) {
        Object createInvestmentOrder = this.api.createInvestmentOrder(createInvestmentOrderRequest, continuation);
        return createInvestmentOrder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? createInvestmentOrder : Unit.INSTANCE;
    }

    public final Object getPortfolioSatellites(String str, String str2, Continuation<? super ModelPortfolioComponents> continuation) {
        return this.api.getModelPortfolioComponents(str, "satellite", str2, continuation);
    }

    public final void getUserNotificationsReference(MfClientManager.MFCallback<? super Map<String, ? extends Object>> callback) {
        this.api.getUserNotificationsReference().enqueue(new MfClientApiPublic$getUserNotificationsReference$1(callback, this));
    }

    public final void sendOTP(String bearer, MfClientManager.MFCallback<? super Unit> callback) {
        Intrinsics.checkNotNullParameter(bearer, "bearer");
        this.api.sendOTP("Bearer " + bearer).enqueue(new MfClientApiPublic$sendOTP$1(callback, this));
    }

    public final Object videoCallParams(Continuation<? super ApiResult<VideoCallParams>> continuation) {
        return handleApiCall(new MfClientApiPublic$videoCallParams$2(this, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getDocuments(List<String> list, Continuation<? super List<Documents.Document>> continuation) {
        MfClientApiPublic$getDocuments$1 mfClientApiPublic$getDocuments$1;
        int i;
        List<Documents.Document> items;
        if (continuation instanceof MfClientApiPublic$getDocuments$1) {
            mfClientApiPublic$getDocuments$1 = (MfClientApiPublic$getDocuments$1) continuation;
            if ((mfClientApiPublic$getDocuments$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$getDocuments$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientApiPublic$getDocuments$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$getDocuments$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    String joinToString$default = list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null;
                    mfClientApiPublic$getDocuments$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    mfClientApiPublic$getDocuments$1.label = 1;
                    obj = mfApiPublic.getDocuments(joinToString$default, 1000, mfClientApiPublic$getDocuments$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Documents documents = (Documents) obj;
                return (documents != null || (items = documents.getItems()) == null) ? CollectionsKt.emptyList() : items;
            }
        }
        mfClientApiPublic$getDocuments$1 = new MfClientApiPublic$getDocuments$1(this, continuation);
        Object obj2 = mfClientApiPublic$getDocuments$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$getDocuments$1.label;
        if (i != 0) {
        }
        Documents documents2 = (Documents) obj2;
        if (documents2 != null) {
        }
    }

    public final Object getDocument(String str, Continuation<? super ResponseBody> continuation) {
        return this.api.getDocument(str, continuation);
    }

    public final Object getUserIdentificationDocuments(List<? extends IdentificationDocument.Status> list, List<? extends IdentificationDocument.Type> list2, IdentificationDocument.RequestType requestType, Continuation<? super IdentificationDocumentsResponse> continuation) {
        return this.api.getUserIdentificationDocuments(list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.network.client.MfClientApiPublic$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence userIdentificationDocuments$lambda$12;
                userIdentificationDocuments$lambda$12 = MfClientApiPublic.getUserIdentificationDocuments$lambda$12((IdentificationDocument.Status) obj);
                return userIdentificationDocuments$lambda$12;
            }
        }, 30, null) : null, list2 != null ? CollectionsKt.joinToString$default(list2, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.network.client.MfClientApiPublic$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence userIdentificationDocuments$lambda$13;
                userIdentificationDocuments$lambda$13 = MfClientApiPublic.getUserIdentificationDocuments$lambda$13((IdentificationDocument.Type) obj);
                return userIdentificationDocuments$lambda$13;
            }
        }, 30, null) : null, requestType, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getUserIdentificationDocuments$lambda$12(IdentificationDocument.Status it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getUserIdentificationDocuments$lambda$13(IdentificationDocument.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public final Object getPromotions(Continuation<? super PromotionsResponse> continuation) {
        return this.api.getPromotions(continuation);
    }

    public final Object getPromotionsReferralCodes(Continuation<? super ReferralCodesResponse> continuation) {
        return this.api.getPromotionsReferralCodes(continuation);
    }

    public final Object postPromotionsApplyCode(String str, Continuation<? super ApplyPromoResponse> continuation) {
        return this.api.postPromotionsApplyCode(MapsKt.mapOf(TuplesKt.to("code", str)), continuation);
    }

    public final Object postPromotionsVerifyCode(String str, String str2, String str3, Continuation<? super VerifyCodeResponse> continuation) {
        return this.api.postPromotionsVerifyCode(MapsKt.mapOf(TuplesKt.to("code", str), TuplesKt.to(MediaCallbackResultReceiver.KEY_COUNTRY, str2), TuplesKt.to("partner", str3)), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFees(Continuation<? super List<ManagementFees>> continuation) {
        MfClientApiPublic$getFees$1 mfClientApiPublic$getFees$1;
        int i;
        List<ManagementFees> items;
        if (continuation instanceof MfClientApiPublic$getFees$1) {
            mfClientApiPublic$getFees$1 = (MfClientApiPublic$getFees$1) continuation;
            if ((mfClientApiPublic$getFees$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$getFees$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientApiPublic$getFees$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$getFees$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    mfClientApiPublic$getFees$1.label = 1;
                    obj = mfApiPublic.getFees(mfClientApiPublic$getFees$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                ManagementFeesResponse managementFeesResponse = (ManagementFeesResponse) obj;
                return (managementFeesResponse != null || (items = managementFeesResponse.getItems()) == null) ? CollectionsKt.emptyList() : items;
            }
        }
        mfClientApiPublic$getFees$1 = new MfClientApiPublic$getFees$1(this, continuation);
        Object obj2 = mfClientApiPublic$getFees$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$getFees$1.label;
        if (i != 0) {
        }
        ManagementFeesResponse managementFeesResponse2 = (ManagementFeesResponse) obj2;
        if (managementFeesResponse2 != null) {
        }
    }

    public final Object askPortfolioRecommendations(String str, PortfolioRecommendationsRequest portfolioRecommendationsRequest, Continuation<? super PortfolioRecommendations> continuation) {
        return this.api.askPortfolioRecommendations(str, portfolioRecommendationsRequest, continuation);
    }

    public final Object changePortfolioModel(String str, ChangePortfolioModelRequest changePortfolioModelRequest, Continuation<? super Portfolio> continuation) {
        return this.api.changePortfolioModel(str, changePortfolioModelRequest, continuation);
    }

    public final Object getModelPortfolio(String str, String str2, Continuation<? super ModelPortfolio> continuation) {
        return this.api.getModelPortfolio(str, str2, continuation);
    }

    public final Object getProjectedValues(String str, int i, Number number, Number number2, String str2, Continuation<? super ModelPortfolio.ExpectedPerformances> continuation) {
        return this.api.getProjectedValues(str, i, number, number2, str2, continuation);
    }

    public final Object postRecommendationExAnteSuitabilityReportGenerate(String str, PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation) {
        return this.api.postRecommendationExAnteSuitabilityReportGenerate(str, portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, continuation);
    }

    public final Object postRecommendationExAnteSuitabilityReportAccept(String str, String str2, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation) {
        return this.api.postRecommendationExAnteSuitabilityReportAccept(str, str2, continuation);
    }

    public final Object postRecommendationExAnteCostsAndCharges(String str, List<Integer> list, List<String> list2, Continuation<? super PortfolioRecommendationsCostsAndCharges> continuation) {
        MfApiPublic mfApiPublic = this.api;
        List<Integer> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((Number) it.next()).intValue() + "Y");
        }
        return mfApiPublic.postRecommendationExAnteCostsAndCharges(str, new PortfolioRecommendationsCostsAndCharges.RequestBody(arrayList, list2), continuation);
    }

    public final Object verifyRecommendationSustainability(String str, Continuation<? super PortfolioRecommendationsSustainability> continuation) {
        return this.api.verifyRecommendationSustainability(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPortfolioDisinvestmentRequests(String str, PortfolioDisinvestmentRequest.Status status, Continuation<? super List<PortfolioDisinvestmentRequest>> continuation) {
        MfClientApiPublic$getPortfolioDisinvestmentRequests$1 mfClientApiPublic$getPortfolioDisinvestmentRequests$1;
        int i;
        if (continuation instanceof MfClientApiPublic$getPortfolioDisinvestmentRequests$1) {
            mfClientApiPublic$getPortfolioDisinvestmentRequests$1 = (MfClientApiPublic$getPortfolioDisinvestmentRequests$1) continuation;
            if ((mfClientApiPublic$getPortfolioDisinvestmentRequests$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$getPortfolioDisinvestmentRequests$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientApiPublic$getPortfolioDisinvestmentRequests$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$getPortfolioDisinvestmentRequests$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    String key = status.getKey();
                    mfClientApiPublic$getPortfolioDisinvestmentRequests$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    mfClientApiPublic$getPortfolioDisinvestmentRequests$1.L$1 = SpillingKt.nullOutSpilledVariable(status);
                    mfClientApiPublic$getPortfolioDisinvestmentRequests$1.label = 1;
                    obj = mfApiPublic.getPortfolioDisinvestmentRequests(str, 1000, key, mfClientApiPublic$getPortfolioDisinvestmentRequests$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((PortfolioDisinvestmentRequestsResponse) obj).getItems();
            }
        }
        mfClientApiPublic$getPortfolioDisinvestmentRequests$1 = new MfClientApiPublic$getPortfolioDisinvestmentRequests$1(this, continuation);
        Object obj2 = mfClientApiPublic$getPortfolioDisinvestmentRequests$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$getPortfolioDisinvestmentRequests$1.label;
        if (i != 0) {
        }
        return ((PortfolioDisinvestmentRequestsResponse) obj2).getItems();
    }

    public final Object createPortfolioDisinvestmentRequests(String str, Number number, Continuation<? super PortfolioDisinvestmentRequest> continuation) {
        return this.api.createPortfolioDisinvestmentRequests(str, new PortfolioDisinvestmentCreationRequest(false, number, null), continuation);
    }

    public final Object cancelPortfolioDisinvestmentRequests(String str, String str2, Continuation<? super PortfolioDisinvestmentRequest> continuation) {
        return this.api.cancelPortfolioDisinvestmentRequests(str, str2, continuation);
    }

    public final Object createTradingOrder(TradingOrderRequest tradingOrderRequest, Continuation<? super TradingOrder> continuation) {
        return this.api.createTradingOrder(tradingOrderRequest, continuation);
    }

    public final Object getTradingOrder(List<String> list, List<String> list2, List<String> list3, TradingSide tradingSide, Integer num, Integer num2, Continuation<? super PaginateResponse<TradingOrder>> continuation) {
        return this.api.getTradingOrder(list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null, list2 != null ? CollectionsKt.joinToString$default(list2, ",", null, null, 0, null, null, 62, null) : null, list3 != null ? CollectionsKt.joinToString$default(list3, ",", null, null, 0, null, null, 62, null) : null, tradingSide != null ? tradingSide.getKey() : null, num, num2, continuation);
    }

    public final Object getTradingOrderById(String str, Continuation<? super TradingOrder> continuation) {
        return this.api.getTradingOrderById(str, continuation);
    }

    public final Object cancelTradingOrderById(String str, Continuation<? super TradingOrderCancelStatus> continuation) {
        return this.api.cancelTradingOrderById(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getTradingCancellationRequest(String str, String str2, Continuation<? super List<TradingOrderCancelStatus>> continuation) {
        MfClientApiPublic$getTradingCancellationRequest$1 mfClientApiPublic$getTradingCancellationRequest$1;
        int i;
        if (continuation instanceof MfClientApiPublic$getTradingCancellationRequest$1) {
            mfClientApiPublic$getTradingCancellationRequest$1 = (MfClientApiPublic$getTradingCancellationRequest$1) continuation;
            if ((mfClientApiPublic$getTradingCancellationRequest$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$getTradingCancellationRequest$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientApiPublic$getTradingCancellationRequest$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$getTradingCancellationRequest$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    mfClientApiPublic$getTradingCancellationRequest$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    mfClientApiPublic$getTradingCancellationRequest$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    mfClientApiPublic$getTradingCancellationRequest$1.label = 1;
                    obj = mfApiPublic.getTradingCancellationRequest(str, str2, mfClientApiPublic$getTradingCancellationRequest$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return ((TradingOrderCancelStatusResponse) obj).getItems();
            }
        }
        mfClientApiPublic$getTradingCancellationRequest$1 = new MfClientApiPublic$getTradingCancellationRequest$1(this, continuation);
        Object obj2 = mfClientApiPublic$getTradingCancellationRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$getTradingCancellationRequest$1.label;
        if (i != 0) {
        }
        return ((TradingOrderCancelStatusResponse) obj2).getItems();
    }

    public final Object getTradingOrderInstrument(String str, String str2, Integer num, Integer num2, String str3, List<String> list, Continuation<? super PaginateResponse<Instrument>> continuation) {
        return this.api.getTradingOrderInstrument(str, str2, num, num2, str3, list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null, continuation);
    }

    public final Object getTradingOrderInstrumentDiscover(String str, String str2, Integer num, Integer num2, List<String> list, Continuation<? super PaginateResponse<Instrument>> continuation) {
        return this.api.getTradingOrderInstrumentDiscover(str, str2, num, num2, list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null, continuation);
    }

    public final Object getTradingCollections(String str, List<String> list, Continuation<? super TradingCollectionsResponse> continuation) {
        return this.api.getTradingCollections(str, list != null ? CollectionsKt.joinToString$default(list, ",", null, null, 0, null, null, 62, null) : null, continuation);
    }

    public final Object getCurrentExchangeStatus(String str, Continuation<? super ExchangeStatus> continuation) {
        return this.api.getCurrentExchangeStatus(str, continuation);
    }

    @Deprecated(message = "We have to use this api for recurring orders until be will be ready", replaceWith = @ReplaceWith(expression = "getMarketsFees()", imports = {}))
    public final Object calculateMarketFees(TradingOrderRequest tradingOrderRequest, Continuation<? super MarketFees> continuation) {
        return this.api.calculateMarketFees(tradingOrderRequest, continuation);
    }

    public final Object getMarketsFees(EstimateFeesRequest estimateFeesRequest, Continuation<? super EstimateFees> continuation) {
        return this.api.getEstimateFees(estimateFeesRequest, continuation);
    }

    public final Object calculateInstrumentTaxes(InstrumentTaxesRequest instrumentTaxesRequest, Continuation<? super InstrumentTaxesResponse> continuation) {
        return this.api.calculateInstrumentTaxes(instrumentTaxesRequest, continuation);
    }

    public final Object calculateInstrumentTradingRules(InstrumentTradingRulesRequest instrumentTradingRulesRequest, Continuation<? super InstrumentTradingRules> continuation) {
        return this.api.calculateInstrumentTradingRules(instrumentTradingRulesRequest, continuation);
    }

    public final Object createLifeInsurance(CreateLifeInsuranceRequest createLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.api.createLifeInsurance(createLifeInsuranceRequest, continuation);
    }

    public final Object getLifeInsurance(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.api.getLifeInsurance(str, continuation);
    }

    public final Object patchLifeInsurance(String str, PatchLifeInsuranceRequest patchLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.api.patchLifeInsurance(str, patchLifeInsuranceRequest, continuation);
    }

    public final Object postFillLifeInsurance(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.api.postFillLifeInsurance(str, continuation);
    }

    public final Object getLifeInsuranceLegalRequirements(Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation) {
        return this.api.getLifeInsuranceLegalRequirements(continuation);
    }

    public final Object updateLifeInsuranceLegalRequirements(UpdateLifeInsuranceLegalRequirementsRequest updateLifeInsuranceLegalRequirementsRequest, Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation) {
        return this.api.updateLifeInsuranceLegalRequirements(updateLifeInsuranceLegalRequirementsRequest, continuation);
    }

    public final Object postAcceptLifeInsuranceProposal(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.api.postAcceptLifeInsuranceProposal(str, continuation);
    }

    public final Object postSignLifeInsuranceApplication(String str, Continuation<? super LifeInsuranceResponse> continuation) {
        return this.api.postSignLifeInsuranceApplication(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getBenchmarks$lambda$15(Product it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public final Object getBenchmarks(List<? extends Product> list, Benchmark.Currency currency, Continuation<? super List<Benchmark>> continuation) {
        return this.api.getBenchmarks(CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.network.client.MfClientApiPublic$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence benchmarks$lambda$15;
                benchmarks$lambda$15 = MfClientApiPublic.getBenchmarks$lambda$15((Product) obj);
                return benchmarks$lambda$15;
            }
        }, 30, null), currency.getKey(), continuation);
    }

    public final Object getBenchmarkHistoricalPerformance(String str, BenchmarkPerformanceHistory.TimeFrameSize timeFrameSize, Continuation<? super BenchmarkPerformanceHistory> continuation) {
        return this.api.getBenchmarkHistoricalPerformance(str, timeFrameSize.getKey(), continuation);
    }

    public final Object getFindCheckAndTransferRequests(String str, Continuation<? super PaginateResponse<FindCheckTransferResponse>> continuation) {
        return this.api.getFindCheckAndTransferRequests(str, continuation);
    }

    public final Object postFindCheckAndTransferRequest(FindCheckTransferRequest findCheckTransferRequest, Continuation<? super FindCheckTransferResponse> continuation) {
        return this.api.postFindCheckAndTransferRequest(findCheckTransferRequest, continuation);
    }

    public final Object deleteFindCheckAndTransferRequest(String str, Continuation<? super Unit> continuation) {
        Object deleteFindCheckAndTransferRequest = this.api.deleteFindCheckAndTransferRequest(str, continuation);
        return deleteFindCheckAndTransferRequest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? deleteFindCheckAndTransferRequest : Unit.INSTANCE;
    }

    public final Object confirmFindCheckAndTransferRequest(String str, Continuation<? super FindCheckTransferResponse> continuation) {
        return this.api.confirmFindCheckAndTransferRequest(str, continuation);
    }

    public final Object getUserSignature(Continuation<? super UserSignature> continuation) {
        return this.api.getUserSignature(continuation);
    }

    public final Object postUserSignature(UserSignature userSignature, Continuation<? super Unit> continuation) {
        Object postUserSignature = this.api.postUserSignature(userSignature, continuation);
        return postUserSignature == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? postUserSignature : Unit.INSTANCE;
    }

    public final Object postUserSignatureAddPermissions(UserSignaturePermissions userSignaturePermissions, Continuation<? super Unit> continuation) {
        Object postUserSignatureAddPermissions = this.api.postUserSignatureAddPermissions(userSignaturePermissions, continuation);
        return postUserSignatureAddPermissions == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? postUserSignatureAddPermissions : Unit.INSTANCE;
    }

    public final Object getFindCheckAndTransferConversations(Continuation<? super PaginateResponse<PensionConversation>> continuation) {
        return this.api.getFindCheckAndTransferConversations(continuation);
    }

    public final Object postFindCheckAndTransferConversationMarkAsRead(String str, Continuation<? super PensionConversation> continuation) {
        return this.api.postFindCheckAndTransferConversationMarkAsRead(str, continuation);
    }

    public final Object getFindCheckAndTransferConversationMessages(String str, Continuation<? super PaginateResponse<PensionConversationMessage>> continuation) {
        return this.api.getFindCheckAndTransferConversationMessages(str, continuation);
    }

    public final Object postFindCheckAndTransferConversationMessage(String str, NewPensionConversationMessage newPensionConversationMessage, Continuation<? super PensionConversationMessage> continuation) {
        return this.api.postFindCheckAndTransferConversationMessage(str, newPensionConversationMessage, continuation);
    }

    public final Object getUserTermsAndConditionsStatus(Continuation<? super TermsAndConditionsStatus> continuation) {
        return this.api.getUserTermsAndConditionsStatus(continuation);
    }

    public final Object getRecurringTradingOrders(String str, String str2, String str3, Integer num, Integer num2, Continuation<? super PaginateResponse<TradingRecurringOrder>> continuation) {
        return this.api.getRecurringTradingOrders(str, str2, str3, num, num2, continuation);
    }

    public final Object postRecurringTradingOrders(TradingRecurringOrderRequest tradingRecurringOrderRequest, Continuation<? super TradingRecurringOrder> continuation) {
        return this.api.postRecurringTradingOrders(tradingRecurringOrderRequest, continuation);
    }

    public final Object patchRecurringTradingOrders(String str, TradingRecurringOrderUpdateRequest tradingRecurringOrderUpdateRequest, Continuation<? super TradingRecurringOrder> continuation) {
        return this.api.patchRecurringTradingOrder(str, tradingRecurringOrderUpdateRequest, continuation);
    }

    public final Object cancelRecurringTradingOrder(String str, Continuation<? super Unit> continuation) {
        Object cancelRecurringTradingOrder = this.api.cancelRecurringTradingOrder(str, continuation);
        return cancelRecurringTradingOrder == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? cancelRecurringTradingOrder : Unit.INSTANCE;
    }

    public final Object getRecurringTradingOrdersSummary(String str, Continuation<? super TradingRecurringOrdersSummary> continuation) {
        return this.api.getRecurringTradingOrdersSummary(str, continuation);
    }

    public final Object updateRecurringTradingOrderDayOfMonth(TradingRecurringOrderDayOfMonthRequest tradingRecurringOrderDayOfMonthRequest, Continuation<? super Unit> continuation) {
        Object updateRecurringTradingOrderDayOfMonth = this.api.updateRecurringTradingOrderDayOfMonth(tradingRecurringOrderDayOfMonthRequest, continuation);
        return updateRecurringTradingOrderDayOfMonth == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateRecurringTradingOrderDayOfMonth : Unit.INSTANCE;
    }

    public final Object getPromoFreeFees(String str, Continuation<? super PromoFreeFees> continuation) {
        return this.api.getPromoFreeFees(str, continuation);
    }

    public final Object getProviders(String str, Integer num, Integer num2, String str2, Continuation<? super PaginateResponse<Provider>> continuation) {
        return this.api.getProviders(str, num, num2, str2, continuation);
    }

    public final Object postTransferIsa(TransferIsaRequest transferIsaRequest, Continuation<? super TransferIsaResponse> continuation) {
        return this.api.postTransferIsa(transferIsaRequest, continuation);
    }

    public final Object getTransferIsaList(Continuation<? super TransferIsaListResponse> continuation) {
        return this.api.getTransferIsaList(continuation);
    }

    public final Object getFxRate(String str, String str2, Continuation<? super FxRateResponse> continuation) {
        return this.api.getFxRates(str, str2, continuation);
    }

    public final Object getPortfolioHoldings(String str, String str2, String str3, Continuation<? super Holdings> continuation) {
        return this.api.getPortfolioHoldings(str, str2, str3, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createPortfolioReport(String str, Continuation<? super Unit> continuation) {
        MfClientApiPublic$createPortfolioReport$1 mfClientApiPublic$createPortfolioReport$1;
        int i;
        Response response;
        if (continuation instanceof MfClientApiPublic$createPortfolioReport$1) {
            mfClientApiPublic$createPortfolioReport$1 = (MfClientApiPublic$createPortfolioReport$1) continuation;
            if ((mfClientApiPublic$createPortfolioReport$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$createPortfolioReport$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientApiPublic$createPortfolioReport$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$createPortfolioReport$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    mfClientApiPublic$createPortfolioReport$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    mfClientApiPublic$createPortfolioReport$1.label = 1;
                    obj = mfApiPublic.createPortfolioReport(str, mfClientApiPublic$createPortfolioReport$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                response = (Response) obj;
                if (response.isSuccessful()) {
                    throw new HttpException(response);
                }
                return Unit.INSTANCE;
            }
        }
        mfClientApiPublic$createPortfolioReport$1 = new MfClientApiPublic$createPortfolioReport$1(this, continuation);
        Object obj2 = mfClientApiPublic$createPortfolioReport$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$createPortfolioReport$1.label;
        if (i != 0) {
        }
        response = (Response) obj2;
        if (response.isSuccessful()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPortfolioReport(String str, Continuation<? super PortfolioReportResponse> continuation) {
        MfClientApiPublic$getPortfolioReport$1 mfClientApiPublic$getPortfolioReport$1;
        int i;
        PortfolioReportResponse portfolioReportResponse;
        if (continuation instanceof MfClientApiPublic$getPortfolioReport$1) {
            mfClientApiPublic$getPortfolioReport$1 = (MfClientApiPublic$getPortfolioReport$1) continuation;
            if ((mfClientApiPublic$getPortfolioReport$1.label & Integer.MIN_VALUE) != 0) {
                mfClientApiPublic$getPortfolioReport$1.label -= Integer.MIN_VALUE;
                Object obj = mfClientApiPublic$getPortfolioReport$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = mfClientApiPublic$getPortfolioReport$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    MfApiPublic mfApiPublic = this.api;
                    mfClientApiPublic$getPortfolioReport$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    mfClientApiPublic$getPortfolioReport$1.label = 1;
                    obj = mfApiPublic.getPortfolioReport(str, mfClientApiPublic$getPortfolioReport$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                portfolioReportResponse = (PortfolioReportResponse) response.body();
                if (portfolioReportResponse == null) {
                    return portfolioReportResponse;
                }
                throw new HttpException(response);
            }
        }
        mfClientApiPublic$getPortfolioReport$1 = new MfClientApiPublic$getPortfolioReport$1(this, continuation);
        Object obj2 = mfClientApiPublic$getPortfolioReport$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = mfClientApiPublic$getPortfolioReport$1.label;
        if (i != 0) {
        }
        Response response2 = (Response) obj2;
        portfolioReportResponse = (PortfolioReportResponse) response2.body();
        if (portfolioReportResponse == null) {
        }
    }

    public final Object generateExAnteReport(ExAnteGenerateReportRequest exAnteGenerateReportRequest, Continuation<? super ExAnteGenerateReportResponse> continuation) {
        return this.api.generateExAnteReport(exAnteGenerateReportRequest, continuation);
    }

    public final Object acceptExAnteReport(String str, Continuation<? super ExAnteAcceptReportResponse> continuation) {
        return this.api.acceptExAnteReport(str, continuation);
    }

    private final String toServerWithTimeFormat(long j) {
        MfDateUtils mfDateUtils = MfDateUtils.INSTANCE;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return mfDateUtils.parseServerDateWithTime(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyError(Pair<? extends Activity, MfError> error) {
        this._errorFlow.tryEmit(error);
    }
}

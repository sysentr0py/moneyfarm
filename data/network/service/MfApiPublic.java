package com.moneyfarm.data.network.service;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.data.network.model.PortfolioReportResponse;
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
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.MessageType;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.SentryLogEvent;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import org.apache.commons.text.lookup.StringLookupFactory;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* compiled from: MfApiPublic.kt */
@Metadata(d1 = {"\u0000¬\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\nH§@¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u0011H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0012\u001a\u00020\u0013H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0014\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0016\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0018\u001a\u00020\u0019H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u001c\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u001b2\b\b\u0001\u0010\u001c\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010 \u001a\u00020\u001b2\b\b\u0001\u0010!\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\"\u001a\u00020#2\b\b\u0001\u0010$\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010%\u001a\u00020&2\b\b\u0001\u0010'\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u000e\u0010(\u001a\u00020)H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010*\u001a\u00020)H§@¢\u0006\u0002\u0010\u0004J\u000e\u0010+\u001a\u00020,H§@¢\u0006\u0002\u0010\u0004J\u0018\u0010-\u001a\u00020,2\b\b\u0001\u0010.\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u000e\u0010/\u001a\u000200H§@¢\u0006\u0002\u0010\u0004J\u000e\u00101\u001a\u000202H§@¢\u0006\u0002\u0010\u0004J\u000e\u00103\u001a\u000204H§@¢\u0006\u0002\u0010\u0004J\u000e\u00105\u001a\u000206H§@¢\u0006\u0002\u0010\u0004JF\u00107\u001a\u0002082\b\b\u0001\u00109\u001a\u00020:2\b\b\u0001\u0010;\u001a\u00020:2\n\b\u0001\u0010<\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010=\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010>\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010?J\u000e\u0010@\u001a\u00020AH§@¢\u0006\u0002\u0010\u0004J\u0018\u0010B\u001a\u00020C2\b\b\u0001\u0010D\u001a\u00020EH§@¢\u0006\u0002\u0010FJ\u0018\u0010G\u001a\u00020H2\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ0\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010K2\b\b\u0001\u0010L\u001a\u00020\u001d2\b\b\u0001\u0010M\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ\u001a\u0010O\u001a\u00020P2\n\b\u0003\u0010M\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010Q\u001a\u00020H2\b\b\u0001\u0010R\u001a\u00020SH§@¢\u0006\u0002\u0010TJ\"\u0010U\u001a\u00020V2\b\b\u0001\u0010W\u001a\u00020\u001d2\b\b\u0001\u0010$\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ\u001e\u0010X\u001a\b\u0012\u0004\u0012\u00020Z0Y2\b\b\u0001\u0010$\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ:\u0010[\u001a\u00020\\2\b\b\u0001\u0010I\u001a\u00020\u001d2\n\b\u0001\u0010]\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010^\u001a\u0004\u0018\u00010\u001d2\b\b\u0001\u0010_\u001a\u00020\u001dH§@¢\u0006\u0002\u0010`JN\u0010a\u001a\b\u0012\u0004\u0012\u00020c0b2\b\b\u0001\u0010$\u001a\u00020\u001d2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010d\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010fJ\"\u0010g\u001a\u00020c2\b\b\u0001\u0010$\u001a\u00020\u001d2\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ2\u0010h\u001a\b\u0012\u0004\u0012\u00020i0Y2\b\b\u0001\u0010$\u001a\u00020\u001d2\b\b\u0001\u0010I\u001a\u00020\u001d2\b\b\u0001\u0010D\u001a\u00020jH§@¢\u0006\u0002\u0010kJ,\u0010l\u001a\u00020H2\b\b\u0001\u0010$\u001a\u00020\u001d2\b\b\u0001\u0010I\u001a\u00020\u001d2\b\b\u0001\u0010D\u001a\u00020mH§@¢\u0006\u0002\u0010nJ\u0018\u0010o\u001a\u00020p2\b\b\u0001\u0010q\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ2\u0010r\u001a\u00020H2\n\b\u0001\u0010I\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0001\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001d0sH§@¢\u0006\u0002\u0010tJ\u0018\u0010u\u001a\u00020H2\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ,\u0010v\u001a\u00020w2\b\b\u0001\u0010q\u001a\u00020\u001d2\b\b\u0001\u0010x\u001a\u00020\u001d2\b\b\u0001\u0010y\u001a\u00020\u001dH§@¢\u0006\u0002\u0010zJ\u0018\u0010{\u001a\u00020)2\b\b\u0001\u0010q\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0018\u0010|\u001a\u00020)2\b\b\u0001\u0010q\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ:\u0010}\u001a\u00020)2\b\b\u0001\u0010q\u001a\u00020\u001d2\b\b\u0001\u0010=\u001a\u00020\u001d2\n\b\u0001\u0010]\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010^\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010`JG\u0010~\u001a\u00020\u007f2\b\b\u0001\u0010q\u001a\u00020\u001d2\b\b\u0001\u0010=\u001a\u00020\u001d2\t\b\u0001\u0010\u0080\u0001\u001a\u00020\u001d2\n\b\u0001\u0010]\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010\u0082\u0001J4\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010Y2\b\b\u0001\u0010q\u001a\u00020\u001d2\b\b\u0001\u0010=\u001a\u00020\u001d2\b\b\u0001\u0010y\u001a\u00020\u001dH§@¢\u0006\u0002\u0010zJ2\u0010\u0085\u0001\u001a\u00030\u0086\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\n\b\u0001\u0010]\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010^\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010zJ?\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u000b\b\u0003\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0003\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u001d2\b\b\u0003\u00109\u001a\u00020:2\b\b\u0003\u0010;\u001a\u00020:H§@¢\u0006\u0003\u0010\u008b\u0001J\u001b\u0010\u008c\u0001\u001a\u00030\u008d\u00012\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010\u008f\u0001\u001a\u00030\u008d\u00012\t\b\u0001\u0010R\u001a\u00030\u0090\u0001H§@¢\u0006\u0003\u0010\u0091\u0001J1\u0010\u0092\u0001\u001a\u00030\u008d\u00012\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u001d2\u0014\b\u0001\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010sH§@¢\u0006\u0002\u0010tJ\u001a\u0010\u0093\u0001\u001a\u00020H2\t\b\u0001\u0010\u008e\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ1\u0010\u0094\u0001\u001a\u00030\u0095\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\b\b\u0001\u0010;\u001a\u00020:2\n\b\u0003\u0010e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010\u0096\u0001J'\u0010\u0097\u0001\u001a\u00030\u0098\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\n\b\u0001\u0010\u0099\u0001\u001a\u00030\u009a\u0001H§@¢\u0006\u0003\u0010\u009b\u0001J%\u0010\u009c\u0001\u001a\u00030\u0098\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\t\b\u0001\u0010\u009d\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ)\u0010\u009e\u0001\u001a\u00030\u009f\u00012\n\b\u0001\u0010q\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010 \u0001\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010NJ\u001a\u0010¡\u0001\u001a\u00030¢\u00012\b\b\u0001\u0010q\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ1\u0010£\u0001\u001a\u00030¤\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\t\b\u0001\u0010¥\u0001\u001a\u00020\u001d2\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010zJ \u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020H0§\u00012\b\b\u0001\u0010q\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ!\u0010¨\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010§\u00012\b\b\u0001\u0010q\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0010\u0010ª\u0001\u001a\u00030«\u0001H§@¢\u0006\u0002\u0010\u0004J)\u0010¬\u0001\u001a\u00030«\u00012\u0016\b\u0001\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010KH§@¢\u0006\u0003\u0010\u00ad\u0001J8\u0010®\u0001\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010K0¯\u00012\u0016\b\u0001\u0010R\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010KH'J&\u0010°\u0001\u001a\u00020H2\u0014\b\u0001\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0KH§@¢\u0006\u0003\u0010\u00ad\u0001J\u001a\u0010±\u0001\u001a\u00020H2\t\b\u0001\u0010²\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0010\u0010³\u0001\u001a\u00030´\u0001H§@¢\u0006\u0002\u0010\u0004J\u0016\u0010µ\u0001\u001a\t\u0012\u0005\u0012\u00030¶\u00010bH§@¢\u0006\u0002\u0010\u0004J\u001a\u0010·\u0001\u001a\u00030¶\u00012\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\"\u0010¸\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u00010b2\n\b\u0003\u0010e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010\u001eJb\u0010º\u0001\u001a\t\u0012\u0005\u0012\u00030¹\u00010b2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:2\u000b\b\u0001\u0010»\u0001\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010¼\u0001\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010½\u0001\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010¾\u0001J\u001b\u0010¿\u0001\u001a\u00030¹\u00012\t\b\u0001\u0010À\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001b\u0010Á\u0001\u001a\u00020H2\t\b\u0001\u0010D\u001a\u00030Â\u0001H§@¢\u0006\u0003\u0010Ã\u0001J'\u0010Ä\u0001\u001a\u00030¹\u00012\t\b\u0001\u0010À\u0001\u001a\u00020\u001d2\t\b\u0001\u0010R\u001a\u00030Å\u0001H§@¢\u0006\u0003\u0010Æ\u0001J\u001d\u0010Ç\u0001\u001a\u00030È\u00012\u000b\b\u0003\u0010É\u0001\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010Ê\u0001\u001a\u00030Ë\u00012\t\b\u0001\u0010R\u001a\u00030Ì\u0001H§@¢\u0006\u0003\u0010Í\u0001J \u0010Î\u0001\u001a\u0019\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010K0¯\u0001H'J\u001b\u0010Ï\u0001\u001a\t\u0012\u0004\u0012\u00020H0¯\u00012\t\b\u0001\u0010Ð\u0001\u001a\u00020\u001dH'J\u0010\u0010Ñ\u0001\u001a\u00030Ò\u0001H§@¢\u0006\u0002\u0010\u0004J)\u0010Ó\u0001\u001a\u0005\u0018\u00010Ô\u00012\n\b\u0001\u0010=\u001a\u0004\u0018\u00010\u001d2\b\b\u0001\u0010;\u001a\u00020:H§@¢\u0006\u0003\u0010Õ\u0001J\u001d\u0010Ö\u0001\u001a\u0005\u0018\u00010×\u00012\t\b\u0001\u0010Ø\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ8\u0010Ù\u0001\u001a\u00030Ú\u00012\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010Û\u0001\u001a\u0004\u0018\u00010\u001d2\f\b\u0001\u0010Ü\u0001\u001a\u0005\u0018\u00010Ý\u0001H§@¢\u0006\u0003\u0010Þ\u0001J\u0010\u0010ß\u0001\u001a\u00030à\u0001H§@¢\u0006\u0002\u0010\u0004J\u0010\u0010á\u0001\u001a\u00030â\u0001H§@¢\u0006\u0002\u0010\u0004J'\u0010ã\u0001\u001a\u00030ä\u00012\u0014\b\u0001\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0KH§@¢\u0006\u0003\u0010\u00ad\u0001J'\u0010å\u0001\u001a\u00030æ\u00012\u0014\b\u0001\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0KH§@¢\u0006\u0003\u0010\u00ad\u0001J\u0012\u0010ç\u0001\u001a\u0005\u0018\u00010è\u0001H§@¢\u0006\u0002\u0010\u0004J'\u0010é\u0001\u001a\u00030ê\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\n\b\u0001\u0010ë\u0001\u001a\u00030ì\u0001H§@¢\u0006\u0003\u0010í\u0001J&\u0010î\u0001\u001a\u00030ï\u00012\t\b\u0001\u0010ð\u0001\u001a\u00020\u001d2\t\b\u0001\u0010ñ\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ&\u0010ò\u0001\u001a\u00020p2\b\b\u0001\u0010q\u001a\u00020\u001d2\n\b\u0001\u0010ë\u0001\u001a\u00030ó\u0001H§@¢\u0006\u0003\u0010ô\u0001JM\u0010õ\u0001\u001a\u00030ö\u00012\b\b\u0001\u0010q\u001a\u00020\u001d2\t\b\u0001\u0010÷\u0001\u001a\u00020:2\f\b\u0001\u0010ø\u0001\u001a\u0005\u0018\u00010ù\u00012\f\b\u0001\u0010ú\u0001\u001a\u0005\u0018\u00010ù\u00012\t\b\u0001\u0010ñ\u0001\u001a\u00020\u001dH§@¢\u0006\u0003\u0010û\u0001J'\u0010ü\u0001\u001a\u00030ý\u00012\t\b\u0001\u0010þ\u0001\u001a\u00020\u001d2\t\b\u0001\u0010D\u001a\u00030ÿ\u0001H§@¢\u0006\u0003\u0010\u0080\u0002J%\u0010\u0081\u0002\u001a\u00030ý\u00012\t\b\u0001\u0010þ\u0001\u001a\u00020\u001d2\b\b\u0001\u0010!\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ(\u0010\u0082\u0002\u001a\u00030\u0083\u00022\t\b\u0001\u0010þ\u0001\u001a\u00020\u001d2\n\b\u0001\u0010\u0084\u0002\u001a\u00030\u0085\u0002H§@¢\u0006\u0003\u0010\u0086\u0002J\u001b\u0010\u0087\u0002\u001a\u00030\u0088\u00022\t\b\u0001\u0010þ\u0001\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ*\u0010\u0089\u0002\u001a\u00030\u008a\u00022\n\b\u0001\u0010\u008b\u0002\u001a\u00030\u008c\u00022\u000b\b\u0001\u0010»\u0001\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010\u008d\u0002J\u001b\u0010\u008e\u0002\u001a\u00020H2\t\b\u0001\u0010D\u001a\u00030\u008f\u0002H§@¢\u0006\u0003\u0010\u0090\u0002J2\u0010\u0091\u0002\u001a\u00030\u0092\u00022\t\b\u0001\u0010ñ\u0001\u001a\u00020\u001d2\b\b\u0001\u0010M\u001a\u00020\u001d2\u000b\b\u0001\u0010É\u0001\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010zJ\u001d\u0010\u0093\u0002\u001a\u00030\u0094\u00022\n\b\u0001\u0010\u0095\u0002\u001a\u00030\u0096\u0002H§@¢\u0006\u0003\u0010\u0097\u0002J`\u0010\u0098\u0002\u001a\t\u0012\u0005\u0012\u00030\u0094\u00020b2\n\b\u0001\u0010q\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010\u0099\u0002\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:H§@¢\u0006\u0003\u0010\u009a\u0002J\u001b\u0010\u009b\u0002\u001a\u00030\u0094\u00022\t\b\u0001\u0010\u009c\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ'\u0010\u009d\u0002\u001a\u00030\u009e\u00022\t\b\u0001\u0010\u009c\u0002\u001a\u00020\u001d2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010NJ\u001b\u0010\u009f\u0002\u001a\u00030 \u00022\t\b\u0001\u0010\u009c\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010¡\u0002\u001a\u00030¢\u00022\t\b\u0001\u0010D\u001a\u00030£\u0002H§@¢\u0006\u0003\u0010¤\u0002J\u001a\u0010¥\u0002\u001a\u00030¦\u00022\b\b\u0001\u0010!\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010§\u0002\u001a\u00030¨\u00022\t\b\u0001\u0010D\u001a\u00030©\u0002H§@¢\u0006\u0003\u0010ª\u0002J`\u0010«\u0002\u001a\t\u0012\u0005\u0012\u00030¬\u00020b2\t\b\u0001\u0010É\u0001\u001a\u00020\u001d2\u000b\b\u0001\u0010\u00ad\u0002\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010d\u001a\u0004\u0018\u00010\u001d2\u000b\b\u0001\u0010®\u0002\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010¯\u0002JT\u0010°\u0002\u001a\t\u0012\u0005\u0012\u00030¬\u00020b2\t\b\u0001\u0010±\u0002\u001a\u00020\u001d2\u000b\b\u0001\u0010É\u0001\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:2\u000b\b\u0001\u0010®\u0002\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010²\u0002J(\u0010³\u0002\u001a\u00030´\u00022\t\b\u0001\u0010É\u0001\u001a\u00020\u001d2\u000b\b\u0001\u0010®\u0002\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010NJ\u001b\u0010µ\u0002\u001a\u00030¶\u00022\t\b\u0001\u0010·\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010¸\u0002\u001a\u00030¹\u00022\t\b\u0001\u0010D\u001a\u00030\u0096\u0002H§@¢\u0006\u0003\u0010\u0097\u0002J\u001c\u0010º\u0002\u001a\u00030»\u00022\t\b\u0001\u0010D\u001a\u00030¼\u0002H§@¢\u0006\u0003\u0010½\u0002J\u001c\u0010¾\u0002\u001a\u00030¿\u00022\t\b\u0001\u0010D\u001a\u00030À\u0002H§@¢\u0006\u0003\u0010Á\u0002J\u001c\u0010Â\u0002\u001a\u00030Ã\u00022\t\b\u0001\u0010D\u001a\u00030Ä\u0002H§@¢\u0006\u0003\u0010Å\u0002J\u001b\u0010Æ\u0002\u001a\u00030Ã\u00022\t\b\u0001\u0010Ç\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ'\u0010È\u0002\u001a\u00030Ã\u00022\t\b\u0001\u0010Ç\u0002\u001a\u00020\u001d2\t\b\u0001\u0010D\u001a\u00030É\u0002H§@¢\u0006\u0003\u0010Ê\u0002J\u001b\u0010Ë\u0002\u001a\u00030Ã\u00022\t\b\u0001\u0010Ç\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0010\u0010Ì\u0002\u001a\u00030Í\u0002H§@¢\u0006\u0002\u0010\u0004J\u001c\u0010Î\u0002\u001a\u00030Í\u00022\t\b\u0001\u0010D\u001a\u00030Ï\u0002H§@¢\u0006\u0003\u0010Ð\u0002J\u001b\u0010Ñ\u0002\u001a\u00030Ã\u00022\t\b\u0001\u0010Ç\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001b\u0010Ò\u0002\u001a\u00030Ã\u00022\t\b\u0001\u0010Ç\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ,\u0010Ó\u0002\u001a\t\u0012\u0005\u0012\u00030Ô\u00020Y2\t\b\u0001\u0010Õ\u0002\u001a\u00020\u001d2\t\b\u0001\u0010Ö\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ&\u0010×\u0002\u001a\u00030Ø\u00022\t\b\u0001\u0010Ù\u0002\u001a\u00020\u001d2\t\b\u0001\u0010Ú\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010NJ\"\u0010Û\u0002\u001a\t\u0012\u0005\u0012\u00030Ü\u00020b2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010Ý\u0002\u001a\u00030Ü\u00022\t\b\u0001\u0010D\u001a\u00030Þ\u0002H§@¢\u0006\u0003\u0010ß\u0002J\u001a\u0010à\u0002\u001a\u00020H2\t\b\u0001\u0010á\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001b\u0010â\u0002\u001a\u00030Ü\u00022\t\b\u0001\u0010á\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u0010\u0010ã\u0002\u001a\u00030ä\u0002H§@¢\u0006\u0002\u0010\u0004J\u001b\u0010å\u0002\u001a\u00020H2\t\b\u0001\u0010D\u001a\u00030ä\u0002H§@¢\u0006\u0003\u0010æ\u0002J\u001b\u0010ç\u0002\u001a\u00020H2\t\b\u0001\u0010D\u001a\u00030è\u0002H§@¢\u0006\u0003\u0010é\u0002J\u0016\u0010ê\u0002\u001a\t\u0012\u0005\u0012\u00030ë\u00020bH§@¢\u0006\u0002\u0010\u0004J\u001b\u0010ì\u0002\u001a\u00030ë\u00022\t\b\u0001\u0010í\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ!\u0010î\u0002\u001a\t\u0012\u0005\u0012\u00030ï\u00020b2\t\b\u0001\u0010í\u0002\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ(\u0010ð\u0002\u001a\u00030ï\u00022\t\b\u0001\u0010í\u0002\u001a\u00020\u001d2\n\b\u0001\u0010ñ\u0002\u001a\u00030ò\u0002H§@¢\u0006\u0003\u0010ó\u0002J\u0010\u0010ô\u0002\u001a\u00030õ\u0002H§@¢\u0006\u0002\u0010\u0004JS\u0010ö\u0002\u001a\t\u0012\u0005\u0012\u00030÷\u00020b2\n\b\u0001\u0010q\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u0010$\u001a\u0004\u0018\u00010\u001d2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:H§@¢\u0006\u0003\u0010ø\u0002J\u001c\u0010ù\u0002\u001a\u00030÷\u00022\t\b\u0001\u0010D\u001a\u00030ú\u0002H§@¢\u0006\u0003\u0010û\u0002J&\u0010ü\u0002\u001a\u00030÷\u00022\b\b\u0001\u0010I\u001a\u00020\u001d2\t\b\u0001\u0010D\u001a\u00030ý\u0002H§@¢\u0006\u0003\u0010þ\u0002J\u0019\u0010ÿ\u0002\u001a\u00020H2\b\b\u0001\u0010I\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001c\u0010\u0080\u0003\u001a\u00030\u0081\u00032\n\b\u0001\u0010q\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010\u001eJ\u001b\u0010\u0082\u0003\u001a\u00020H2\t\b\u0001\u0010D\u001a\u00030\u0083\u0003H§@¢\u0006\u0003\u0010\u0084\u0003J\u001d\u0010\u0085\u0003\u001a\u00030\u0086\u00032\u000b\b\u0001\u0010\u0087\u0003\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0002\u0010\u001eJG\u0010\u0088\u0003\u001a\t\u0012\u0005\u0012\u00030\u0089\u00030b2\t\b\u0001\u0010\u008a\u0003\u001a\u00020\u001d2\n\b\u0001\u00109\u001a\u0004\u0018\u00010:2\n\b\u0001\u0010;\u001a\u0004\u0018\u00010:2\u000b\b\u0001\u0010\u008b\u0003\u001a\u0004\u0018\u00010\u001dH§@¢\u0006\u0003\u0010\u008c\u0003J\u001c\u0010\u008d\u0003\u001a\u00030\u008e\u00032\t\b\u0001\u0010R\u001a\u00030\u008f\u0003H§@¢\u0006\u0003\u0010\u0090\u0003J\u0010\u0010\u0091\u0003\u001a\u00030\u0092\u0003H§@¢\u0006\u0002\u0010\u0004J&\u0010\u0093\u0003\u001a\u00030\u0094\u00032\t\b\u0001\u0010\u0095\u0003\u001a\u00020\u001d2\t\b\u0001\u0010\u0096\u0003\u001a\u00020\u001dH§@¢\u0006\u0002\u0010N¨\u0006\u0097\u0003À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/network/service/MfApiPublic;", "", "getUser", "Lcom/moneyfarm/data/publicApi/user/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserLoginDetails", "Lcom/moneyfarm/data/publicApi/user/LoginDetails;", "getUserConsultant", "Lcom/moneyfarm/data/publicApi/user/Consultant;", "getUserContacts", "Lcom/moneyfarm/data/publicApi/user/Contacts;", "putUserContacts", "contacts", "(Lcom/moneyfarm/data/publicApi/user/Contacts;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserPersonalDetails", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "getUserInvestorProfile", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "getUserFinancialSummary", "Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "getUserRequiredActions", "Lcom/moneyfarm/data/publicApi/user/RequiredActionResponse;", "getUserCitizenships", "Lcom/moneyfarm/data/publicApi/user/CitizenshipResponse;", "getUserTaxResidence", "Lcom/moneyfarm/data/publicApi/user/TaxResidenceResponse;", "getForeignTaxReliefDocument", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "documentType", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateForeignTaxReliefDocument", "submitForeignTaxReliefDocument", "documentId", "getTaxReliefAgreements", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefAgreementResponse;", "instrumentId", "getAccount", "Lcom/moneyfarm/data/publicApi/Account;", "accountId", "getHistoricalMarketValueSeries", "Lcom/moneyfarm/data/publicApi/Series;", "getHistoricalNetContributionSeries", "getAllowanceISA", "Lcom/moneyfarm/data/publicApi/Allowance;", "getAllowanceJISA", "beneficiaryId", "getProducts", "Lcom/moneyfarm/data/publicApi/Products;", "getCustomerSegment", "Lcom/moneyfarm/data/publicApi/CustomerSegment;", "getCustomerPackages", "Lcom/moneyfarm/data/publicApi/CustomerPackages;", "getUserCustomerPackage", "Lcom/moneyfarm/data/publicApi/user/CustomerPackage;", "getActivities", "Lcom/moneyfarm/data/publicApi/Activities;", MessageType.PAGE, "", "pageSize", "fromDate", "type", "cashFlowMetadataType", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointments", "Lcom/moneyfarm/data/publicApi/Appointments;", "bookAppointment", "Lcom/moneyfarm/data/publicApi/Appointment;", "request", "Lcom/moneyfarm/data/publicApi/AppointmentRequest;", "(Lcom/moneyfarm/data/publicApi/AppointmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAppointment", "", "id", "getAppointmentsAvailability", "", StringLookupFactory.KEY_DATE, "category", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsCategories", "Lcom/moneyfarm/data/publicApi/AppointmentCategories;", "bookImmediateCallback", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/data/publicApi/ImmediateCallback;", "(Lcom/moneyfarm/data/publicApi/ImmediateCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstrument", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "language", "getInstrumentTickSize", "", "Lcom/moneyfarm/data/publicApi/instruments/TickSizeResponse;", "getSeriesOfHistoryMarketPrice", "Lcom/moneyfarm/data/publicApi/HistoryMarketPrice;", "from", TypedValues.TransitionType.S_TO, "frequency", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateActions", "Lcom/moneyfarm/data/publicApi/PaginateResponse;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "sort", "status", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateAction", "calculateElectionOptions", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "electCorporateAction", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolio", "Lcom/moneyfarm/data/publicApi/Portfolio;", "portfolioId", "updatePortfolio", "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getPortfolioPerformances", "Lcom/moneyfarm/data/publicApi/PortfolioPerformances;", "performanceTypes", "periods", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalMarketValueSeries", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "getPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries;", "performanceType", "exclusions", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/data/publicApi/HistoricalAnnualizedPerformance;", "getPortfolioMarketValueBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "getActivePortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationsResponse;", "productIds", "statuses", "(Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "applicationId", "postPortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "(Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "closePortfolioApplications", "getPortfolioDisinvestmentRequests", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequestsResponse;", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioDisinvestmentRequests", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "disinvestmentRequest", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentCreationRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentCreationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPortfolioDisinvestmentRequests", "disinvestmentRequestId", "getPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "criteria", "getPortfolioPromotionInterests", "Lcom/moneyfarm/data/publicApi/PortfolioPromotionInterests;", "getPortfolioHoldings", "Lcom/moneyfarm/data/publicApi/Holdings;", "strategy", "createPortfolioReport", "Lretrofit2/Response;", "getPortfolioReport", "Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "getAppPreferences", "Lcom/moneyfarm/data/publicApi/AppPreferences;", "updateAppPreferences", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postKycSdkToken", "Lretrofit2/Call;", "updatePushToken", "deletePushToken", "deviceId", "getMFAEnrollments", "Lcom/moneyfarm/data/publicApi/AuthEnrollment$Response;", "getBankAccounts", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "getBankAccount", "getPaymentOrders", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "getPaymentOrdersPaginated", "portfolioID", "frequencyType", "paymentMethod", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPaymentOrder", "paymentId", "createPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/ConfirmPaymentOrderRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/payment/ConfirmPaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPaymentsCoordinates", "Lcom/moneyfarm/data/publicApi/PayeeDetails;", "productId", "createPaymentReference", "Lcom/moneyfarm/data/publicApi/PaymentReferenceResponse;", "Lcom/moneyfarm/data/publicApi/PaymentReferenceRequest;", "(Lcom/moneyfarm/data/publicApi/PaymentReferenceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserNotificationsReference", "sendOTP", "bearer", "videoCallParams", "Lcom/moneyfarm/data/publicApi/VideoCallParams;", "getDocuments", "Lcom/moneyfarm/data/publicApi/user/Documents;", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocument", "Lokhttp3/ResponseBody;", "uuid", "getUserIdentificationDocuments", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocumentsResponse;", "documentTypes", "requestType", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromotionsReferralCodes", "Lcom/moneyfarm/data/publicApi/promotions/ReferralCodesResponse;", "getPromotions", "Lcom/moneyfarm/data/publicApi/promotions/PromotionsResponse;", "postPromotionsApplyCode", "Lcom/moneyfarm/data/publicApi/promotions/ApplyPromoResponse;", "postPromotionsVerifyCode", "Lcom/moneyfarm/data/publicApi/promotions/VerifyCodeResponse;", "getFees", "Lcom/moneyfarm/data/publicApi/ManagementFeesResponse;", "askPortfolioRecommendations", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "payload", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolio", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "modelPortfolioId", "legalEntityId", "changePortfolioModel", "Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProjectedValues", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "years", "initialPortfolioValue", "", "monthlyContribution", "(Ljava/lang/String;ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportGenerate", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReport;", "recommendationId", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportAccept", "postRecommendationExAnteCostsAndCharges", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "requestBody", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$RequestBody;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges$RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyRecommendationSustainability", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsSustainability;", "getInvestmentOrders", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvestmentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolioComponents", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "createTradingOrder", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "tradingOrderRequest", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrder", "side", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderById", "orderId", "getTradingCancellationRequest", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderCancelStatusResponse;", "cancelTradingOrderById", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderCancelStatus;", "generateExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportResponse;", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;", "(Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse;", "calculateInstrumentTradingRules", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrument", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "collectionId", "assetTypes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrumentDiscover", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCollections", "Lcom/moneyfarm/data/publicApi/trading/TradingCollectionsResponse;", "getCurrentExchangeStatus", "Lcom/moneyfarm/data/publicApi/ExchangeStatus;", "exchangeId", "calculateMarketFees", "Lcom/moneyfarm/data/publicApi/MarketFees;", "getEstimateFees", "Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTaxes", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesResponse;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLifeInsurance", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "patchLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFillLifeInsurance", "getLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse;", "updateLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAcceptLifeInsuranceProposal", "postSignLifeInsuranceApplication", "getBenchmarks", "Lcom/moneyfarm/data/publicApi/Benchmark;", ECommerceParamNames.PRODUCTS, "currency", "getBenchmarkHistoricalPerformance", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory;", "code", "timeFrameSize", "getFindCheckAndTransferRequests", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "postFindCheckAndTransferRequest", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "(Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFindCheckAndTransferRequest", "findCheckTransferId", "confirmFindCheckAndTransferRequest", "getUserSignature", "Lcom/moneyfarm/data/publicApi/user/UserSignature;", "postUserSignature", "(Lcom/moneyfarm/data/publicApi/user/UserSignature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postUserSignatureAddPermissions", "Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;", "(Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferConversations", "Lcom/moneyfarm/data/publicApi/pension/PensionConversation;", "postFindCheckAndTransferConversationMarkAsRead", "conversationId", "getFindCheckAndTransferConversationMessages", "Lcom/moneyfarm/data/publicApi/pension/PensionConversationMessage;", "postFindCheckAndTransferConversationMessage", "newPensionConversationMessage", "Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/data/publicApi/TermsAndConditionsStatus;", "getRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchRecurringTradingOrder", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRecurringTradingOrder", "getRecurringTradingOrdersSummary", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrdersSummary;", "updateRecurringTradingOrderDayOfMonth", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromoFreeFees", "Lcom/moneyfarm/data/publicApi/trading/PromoFreeFees;", "url", "getProviders", "Lcom/moneyfarm/data/publicApi/Provider;", "investmentType", "searchByName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTransferIsa", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransferIsaList", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaListResponse;", "getFxRates", "Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "baseCurrency", "quoteCurrency", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface MfApiPublic {
    @POST("v1/trading/ex-ante-reports/{reportId}/accept")
    Object acceptExAnteReport(@Path("reportId") String str, Continuation<? super ExAnteAcceptReportResponse> continuation);

    @POST("/v0/portfolios/{id}/recommendations")
    Object askPortfolioRecommendations(@Path("id") String str, @Body PortfolioRecommendationsRequest portfolioRecommendationsRequest, Continuation<? super PortfolioRecommendations> continuation);

    @POST("v1/appointments")
    Object bookAppointment(@Body AppointmentRequest appointmentRequest, Continuation<? super Appointment> continuation);

    @POST("v1/immediate-callbacks")
    Object bookImmediateCallback(@Body ImmediateCallback immediateCallback, Continuation<? super Unit> continuation);

    @POST("v1/instruments/{instrumentId}/corporate-actions/{id}/calculate-election-options")
    Object calculateElectionOptions(@Path("instrumentId") String str, @Path("id") String str2, @Body CalculateElectionOptionsRequest calculateElectionOptionsRequest, Continuation<? super List<CorporateActionElectionOption>> continuation);

    @POST("v1/instrument-taxes/calculate")
    Object calculateInstrumentTaxes(@Body InstrumentTaxesRequest instrumentTaxesRequest, Continuation<? super InstrumentTaxesResponse> continuation);

    @POST("v1/trading-orders/calculate-rules")
    Object calculateInstrumentTradingRules(@Body InstrumentTradingRulesRequest instrumentTradingRulesRequest, Continuation<? super InstrumentTradingRules> continuation);

    @Deprecated(message = "replace by getEstimateFees", replaceWith = @ReplaceWith(expression = "getEstimateFees()", imports = {}))
    @POST("v1/market-fees/calculate")
    Object calculateMarketFees(@Body TradingOrderRequest tradingOrderRequest, Continuation<? super MarketFees> continuation);

    @DELETE("v1/payment-orders/{paymentId}")
    Object cancelPaymentOrder(@Path("paymentId") String str, Continuation<? super PaymentOrder> continuation);

    @POST("v0/portfolios/{id}/disinvestment-requests/{disinvestmentRequestId}/cancel")
    Object cancelPortfolioDisinvestmentRequests(@Path("id") String str, @Path("disinvestmentRequestId") String str2, Continuation<? super PortfolioDisinvestmentRequest> continuation);

    @POST("v1/recurring-trading-orders/{id}/cancel")
    Object cancelRecurringTradingOrder(@Path("id") String str, Continuation<? super Unit> continuation);

    @POST("v1/trading-orders/{id}/cancellation-requests")
    Object cancelTradingOrderById(@Path("id") String str, Continuation<? super TradingOrderCancelStatus> continuation);

    @POST("/v1/portfolios/{id}/change-model")
    Object changePortfolioModel(@Path("id") String str, @Body ChangePortfolioModelRequest changePortfolioModelRequest, Continuation<? super Portfolio> continuation);

    @POST("v0/portfolios/{id}/close")
    Object closePortfolio(@Path("id") String str, Continuation<? super Unit> continuation);

    @POST("v1/portfolio-applications/{applicationId}/cancel")
    Object closePortfolioApplications(@Path("applicationId") String str, Continuation<? super Unit> continuation);

    @POST("v1/sipp/find-check-transfer-request/{id}/confirm")
    Object confirmFindCheckAndTransferRequest(@Path("id") String str, Continuation<? super FindCheckTransferResponse> continuation);

    @POST("v1/payment-orders/{paymentId}/confirm")
    Object confirmPaymentOrder(@Path("paymentId") String str, @Body ConfirmPaymentOrderRequest confirmPaymentOrderRequest, Continuation<? super PaymentOrder> continuation);

    @POST("v1/investment-orders")
    Object createInvestmentOrder(@Body CreateInvestmentOrderRequest createInvestmentOrderRequest, Continuation<? super Unit> continuation);

    @POST("v1/life-insurances")
    Object createLifeInsurance(@Body CreateLifeInsuranceRequest createLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation);

    @POST("v1/payment-orders")
    Object createPaymentOrder(@Body CreatePaymentOrderRequest createPaymentOrderRequest, Continuation<? super Unit> continuation);

    @POST("v0/payment-references")
    Object createPaymentReference(@Body PaymentReferenceRequest paymentReferenceRequest, Continuation<? super PaymentReferenceResponse> continuation);

    @POST("v0/portfolios/{id}/disinvestment-requests")
    Object createPortfolioDisinvestmentRequests(@Path("id") String str, @Body PortfolioDisinvestmentCreationRequest portfolioDisinvestmentCreationRequest, Continuation<? super PortfolioDisinvestmentRequest> continuation);

    @POST("v1/portfolios/{id}/portfolio-report")
    Object createPortfolioReport(@Path("id") String str, Continuation<? super Response<Unit>> continuation);

    @POST("v1/trading-orders")
    Object createTradingOrder(@Body TradingOrderRequest tradingOrderRequest, Continuation<? super TradingOrder> continuation);

    @DELETE("v1/appointments/{id}")
    Object deleteAppointment(@Path("id") String str, Continuation<? super Unit> continuation);

    @DELETE("v1/sipp/find-check-transfer-request/{id}")
    Object deleteFindCheckAndTransferRequest(@Path("id") String str, Continuation<? super Unit> continuation);

    @DELETE("v0/notifications/devices/{deviceId}")
    Object deletePushToken(@Path("deviceId") String str, Continuation<? super Unit> continuation);

    @POST("v1/instruments/{instrumentId}/corporate-actions/{id}/elect")
    Object electCorporateAction(@Path("instrumentId") String str, @Path("id") String str2, @Body CorporateActionElectRequest corporateActionElectRequest, Continuation<? super Unit> continuation);

    @POST("v1/trading/ex-ante-reports")
    Object generateExAnteReport(@Body ExAnteGenerateReportRequest exAnteGenerateReportRequest, Continuation<? super ExAnteGenerateReportResponse> continuation);

    @POST("v1/user/foreign-tax-relief/{documentType}/generate")
    Object generateForeignTaxReliefDocument(@Path("documentType") String str, Continuation<? super TaxReliefResponse> continuation);

    @GET("v1/accounts/{id}")
    Object getAccount(@Path("id") String str, Continuation<? super Account> continuation);

    @GET("v1/portfolio-applications")
    Object getActivePortfolioApplications(@Query("productId") String str, @Query("status") String str2, @Query("page") int i, @Query("pageSize") int i2, Continuation<? super PortfolioApplicationsResponse> continuation);

    @GET("v1/activities")
    Object getActivities(@Query("page") int i, @Query("pageSize") int i2, @Query("from") String str, @Query("type") String str2, @Query("metadata.type") String str3, Continuation<? super Activities> continuation);

    @GET("v1/allowances/isa")
    Object getAllowanceISA(Continuation<? super Allowance> continuation);

    @GET("v1/allowances/jisa/{beneficiaryId}")
    Object getAllowanceJISA(@Path("beneficiaryId") String str, Continuation<? super Allowance> continuation);

    @Headers({"Custom-Client-Timeout-Sec:5"})
    @GET("v0/app-preferences")
    Object getAppPreferences(Continuation<? super AppPreferences> continuation);

    @GET("v1/appointments")
    Object getAppointments(Continuation<? super Appointments> continuation);

    @GET("v1/appointments/availability")
    Object getAppointmentsAvailability(@Query("date") String str, @Query("category") String str2, Continuation<? super Map<String, ? extends Object>> continuation);

    @GET("v1/appointments/categories")
    Object getAppointmentsCategories(@Query("category") String str, Continuation<? super AppointmentCategories> continuation);

    @GET("v1/bank-accounts/{id}")
    Object getBankAccount(@Path("id") String str, Continuation<? super BankAccount> continuation);

    @GET("v1/bank-accounts")
    Object getBankAccounts(Continuation<? super PaginateResponse<BankAccount>> continuation);

    @GET("v1/benchmarks/{code}/historical-performance")
    Object getBenchmarkHistoricalPerformance(@Path("code") String str, @Query("timeFrameSize") String str2, Continuation<? super BenchmarkPerformanceHistory> continuation);

    @GET("v1/benchmarks")
    Object getBenchmarks(@Query("products") String str, @Query("currency") String str2, Continuation<? super List<Benchmark>> continuation);

    @GET("v1/instruments/{instrumentId}/corporate-actions/{id}")
    Object getCorporateAction(@Path("instrumentId") String str, @Path("id") String str2, Continuation<? super CorporateAction> continuation);

    @GET("v1/instruments/{instrumentId}/corporate-actions")
    Object getCorporateActions(@Path("instrumentId") String str, @Query("page") Integer num, @Query("pageSize") Integer num2, @Query("sort") String str2, @Query("status") String str3, Continuation<? super PaginateResponse<CorporateAction>> continuation);

    @GET("v0/exchanges/{exchangeId}/status")
    Object getCurrentExchangeStatus(@Path("exchangeId") String str, Continuation<? super ExchangeStatus> continuation);

    @GET("v1/customer-packages")
    Object getCustomerPackages(Continuation<? super CustomerPackages> continuation);

    @GET("v1/customer-segment")
    Object getCustomerSegment(Continuation<? super CustomerSegment> continuation);

    @Streaming
    @GET("v1/documents/{uuid}/file")
    Object getDocument(@Path("uuid") String str, Continuation<? super ResponseBody> continuation);

    @GET("v0/documents")
    Object getDocuments(@Query("type") String str, @Query("pageSize") int i, Continuation<? super Documents> continuation);

    @POST("v1/trading-orders/estimate-fees")
    Object getEstimateFees(@Body EstimateFeesRequest estimateFeesRequest, Continuation<? super EstimateFees> continuation);

    @GET("v1/management-fees")
    Object getFees(Continuation<? super ManagementFeesResponse> continuation);

    @GET("v1/sipp/find-check-transfer/conversations/{id}/messages")
    Object getFindCheckAndTransferConversationMessages(@Path("id") String str, Continuation<? super PaginateResponse<PensionConversationMessage>> continuation);

    @GET("v1/sipp/find-check-transfer/conversations")
    Object getFindCheckAndTransferConversations(Continuation<? super PaginateResponse<PensionConversation>> continuation);

    @GET("v1/sipp/find-check-transfer-request")
    Object getFindCheckAndTransferRequests(@Query("status") String str, Continuation<? super PaginateResponse<FindCheckTransferResponse>> continuation);

    @GET("v1/user/foreign-tax-relief/{documentType}")
    Object getForeignTaxReliefDocument(@Path("documentType") String str, Continuation<? super TaxReliefResponse> continuation);

    @GET("v1/fx-rates")
    Object getFxRates(@Query("baseCurrency") String str, @Query("quoteCurrency") String str2, Continuation<? super FxRateResponse> continuation);

    @GET("v1/accounts/historical-market-value")
    Object getHistoricalMarketValueSeries(Continuation<? super Series> continuation);

    @GET("v1/accounts/historical-net-contribution")
    Object getHistoricalNetContributionSeries(Continuation<? super Series> continuation);

    @GET("v1/instruments/{id}")
    Object getInstrument(@Header("Accept-Language") String str, @Path("id") String str2, Continuation<? super DetailedInstrument> continuation);

    @GET("v1/instruments/{id}/tick-sizes")
    Object getInstrumentTickSize(@Path("id") String str, Continuation<? super List<TickSizeResponse>> continuation);

    @GET("v1/investment-orders")
    Object getInvestmentOrders(@Query("active") boolean z, @Query("portfolioId") String str, Continuation<? super InvestmentOrders> continuation);

    @GET("v1/life-insurances/{id}")
    Object getLifeInsurance(@Path("id") String str, Continuation<? super LifeInsuranceResponse> continuation);

    @GET("v1/life-insurances/legal-requirements")
    Object getLifeInsuranceLegalRequirements(Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation);

    @GET("v0/authentication/enrollments")
    Object getMFAEnrollments(Continuation<? super AuthEnrollment.Response> continuation);

    @GET("v1/model-portfolios/{modelPortfolioId}")
    Object getModelPortfolio(@Path("modelPortfolioId") String str, @Query("legalEntityId") String str2, Continuation<? super ModelPortfolio> continuation);

    @GET("v0/model-portfolios/components")
    Object getModelPortfolioComponents(@Query("legalEntityId") String str, @Query("category") String str2, @Query("productId") String str3, Continuation<? super ModelPortfolioComponents> continuation);

    @GET("v1/payment-orders")
    Object getPaymentOrders(@Query("status") String str, Continuation<? super PaginateResponse<PaymentOrder>> continuation);

    @GET("v1/payment-orders")
    Object getPaymentOrdersPaginated(@Query("page") Integer num, @Query("pageSize") Integer num2, @Query("portfolioId") String str, @Query("status") String str2, @Query("frequency-type") String str3, @Query("payment-method") String str4, Continuation<? super PaginateResponse<PaymentOrder>> continuation);

    @GET("v1/payments/coordinates")
    Object getPaymentsCoordinates(@Query("productId") String str, Continuation<? super PayeeDetails> continuation);

    @GET("v1/portfolios/{id}")
    Object getPortfolio(@Path("id") String str, Continuation<? super Portfolio> continuation);

    @GET("v1/portfolio-applications/{applicationId}")
    Object getPortfolioApplication(@Path("applicationId") String str, Continuation<? super PortfolioApplication> continuation);

    @GET("v1/portfolios/breakdown")
    Object getPortfolioBreakdown(@Query("portfolioId") String str, @Query("criteria") String str2, Continuation<? super PortfolioBreakdown> continuation);

    @GET("v0/portfolios/{id}/disinvestment-requests")
    Object getPortfolioDisinvestmentRequests(@Path("id") String str, @Query("pageSize") int i, @Query("status") String str2, Continuation<? super PortfolioDisinvestmentRequestsResponse> continuation);

    @GET("v1/portfolios/{id}/historical-annualized-performances")
    Object getPortfolioHistoricalAnnualizedPerformances(@Path("id") String str, @Query("type") String str2, @Query("periods") String str3, Continuation<? super List<HistoricalAnnualizedPerformance>> continuation);

    @GET("v0/portfolios/{id}/historical-market-value")
    Object getPortfolioHistoricalMarketValueSeries(@Path("id") String str, Continuation<? super Series> continuation);

    @GET("v0/portfolios/{id}/historical-net-contribution")
    Object getPortfolioHistoricalNetContributionSeries(@Path("id") String str, Continuation<? super Series> continuation);

    @GET("v1/portfolios/{id}/historical-performance")
    Object getPortfolioHistoricalPerformanceSeries(@Path("id") String str, @Query("type") String str2, @Query("from") String str3, @Query("to") String str4, Continuation<? super Series> continuation);

    @GET("v1/portfolios/{id}/historical-performance")
    Object getPortfolioHistoricalPerformanceTimeFramedSeries(@Path("id") String str, @Query("type") String str2, @Query("performanceType") String str3, @Query("from") String str4, @Query("exclusions") String str5, Continuation<? super TimeFramedSeries> continuation);

    @GET("v1/portfolios/{id}/holdings")
    Object getPortfolioHoldings(@Path("id") String str, @Query("currencyStrategy") String str2, @Query("instrumentId") String str3, Continuation<? super Holdings> continuation);

    @GET("v1/portfolios/{id}/market-value-breakdown")
    Object getPortfolioMarketValueBreakdown(@Path("id") String str, @Query("from") String str2, @Query("to") String str3, Continuation<? super PortfolioMarketValueBreakdown> continuation);

    @GET("v1/portfolios/{id}/performances")
    Object getPortfolioPerformances(@Path("id") String str, @Query("performanceType") String str2, @Query("periods") String str3, Continuation<? super PortfolioPerformances> continuation);

    @GET("v1/portfolios/{id}/promotion-interests")
    Object getPortfolioPromotionInterests(@Path("id") String str, Continuation<? super PortfolioPromotionInterests> continuation);

    @GET("v1/portfolios/{id}/portfolio-report")
    Object getPortfolioReport(@Path("id") String str, Continuation<? super Response<PortfolioReportResponse>> continuation);

    @GET("v1/products")
    Object getProducts(Continuation<? super Products> continuation);

    @GET("/v0/model-portfolios/{modelPortfolioId}/projected-values")
    Object getProjectedValues(@Path("modelPortfolioId") String str, @Query("years") int i, @Query("initial-value") Number number, @Query("monthly-contribution") Number number2, @Query("legalEntityId") String str2, Continuation<? super ModelPortfolio.ExpectedPerformances> continuation);

    @GET
    Object getPromoFreeFees(@Url String str, Continuation<? super PromoFreeFees> continuation);

    @GET("v1/promotions")
    Object getPromotions(Continuation<? super PromotionsResponse> continuation);

    @GET("v1/promotions/referral-codes")
    Object getPromotionsReferralCodes(Continuation<? super ReferralCodesResponse> continuation);

    @GET("v0/providers")
    Object getProviders(@Query("investmentType") String str, @Query("page") Integer num, @Query("pageSize") Integer num2, @Query("searchByName") String str2, Continuation<? super PaginateResponse<Provider>> continuation);

    @GET("v1/recurring-trading-orders")
    Object getRecurringTradingOrders(@Query("portfolioId") String str, @Query("status") String str2, @Query("instrumentId") String str3, @Query("page") Integer num, @Query("pageSize") Integer num2, Continuation<? super PaginateResponse<TradingRecurringOrder>> continuation);

    @GET("v1/recurring-trading-orders/summary")
    Object getRecurringTradingOrdersSummary(@Query("portfolioId") String str, Continuation<? super TradingRecurringOrdersSummary> continuation);

    @GET("v1/instruments/{id}/price-history")
    Object getSeriesOfHistoryMarketPrice(@Path("id") String str, @Query(encoded = true, value = "from") String str2, @Query(encoded = true, value = "to") String str3, @Query("frequency") String str4, Continuation<? super HistoryMarketPrice> continuation);

    @GET("v1/user/foreign-tax-relief/agreements")
    Object getTaxReliefAgreements(@Query("instrumentId") String str, Continuation<? super TaxReliefAgreementResponse> continuation);

    @GET("v1/trading-orders/{id}/cancellation-requests")
    Object getTradingCancellationRequest(@Path("id") String str, @Query("status") String str2, Continuation<? super TradingOrderCancelStatusResponse> continuation);

    @GET("v1/trading/collections")
    Object getTradingCollections(@Query("productId") String str, @Query("assetType") String str2, Continuation<? super TradingCollectionsResponse> continuation);

    @GET("v1/trading-orders")
    Object getTradingOrder(@Query("portfolioId") String str, @Query("status") String str2, @Query("instrumentId") String str3, @Query("side") String str4, @Query("page") Integer num, @Query("pageSize") Integer num2, Continuation<? super PaginateResponse<TradingOrder>> continuation);

    @GET("v1/trading-orders/{id}")
    Object getTradingOrderById(@Path("id") String str, Continuation<? super TradingOrder> continuation);

    @GET("v1/trading/instruments")
    Object getTradingOrderInstrument(@Query("productId") String str, @Query("collectionId") String str2, @Query("page") Integer num, @Query("pageSize") Integer num2, @Query("sort") String str3, @Query("assetType") String str4, Continuation<? super PaginateResponse<Instrument>> continuation);

    @GET("v1/trading/instruments/discover")
    Object getTradingOrderInstrumentDiscover(@Query("queryString") String str, @Query("productId") String str2, @Query("page") Integer num, @Query("pageSize") Integer num2, @Query("assetType") String str3, Continuation<? super PaginateResponse<Instrument>> continuation);

    @GET("v0/transfers/isa")
    Object getTransferIsaList(Continuation<? super TransferIsaListResponse> continuation);

    @GET("v0/user")
    Object getUser(Continuation<? super User> continuation);

    @GET("v1/user/citizenships")
    Object getUserCitizenships(Continuation<? super CitizenshipResponse> continuation);

    @GET("v1/user/consultant")
    Object getUserConsultant(Continuation<? super Consultant> continuation);

    @GET("v0/user/contacts")
    Object getUserContacts(Continuation<? super Contacts> continuation);

    @GET("v1/user/customer-package")
    Object getUserCustomerPackage(Continuation<? super CustomerPackage> continuation);

    @GET("v0/user/financial-summary")
    Object getUserFinancialSummary(Continuation<? super FinancialSummary> continuation);

    @GET("v1/user/identification-documents")
    Object getUserIdentificationDocuments(@Query("status") String str, @Query("documentTypes") String str2, @Query("requestType") IdentificationDocument.RequestType requestType, Continuation<? super IdentificationDocumentsResponse> continuation);

    @GET("v0/user/investor-profile")
    Object getUserInvestorProfile(Continuation<? super InvestorProfile> continuation);

    @GET("v0/user/login-details")
    Object getUserLoginDetails(Continuation<? super LoginDetails> continuation);

    @GET("v0/notifications/reference")
    Call<Map<String, Object>> getUserNotificationsReference();

    @GET("v0/user/personal-details")
    Object getUserPersonalDetails(Continuation<? super PersonalDetails> continuation);

    @GET("v0/user/required-actions")
    Object getUserRequiredActions(Continuation<? super RequiredActionResponse> continuation);

    @GET("v1/user/signature")
    Object getUserSignature(Continuation<? super UserSignature> continuation);

    @GET("v1/user/tax-residence")
    Object getUserTaxResidence(Continuation<? super TaxResidenceResponse> continuation);

    @GET("v1/user/terms-and-conditions")
    Object getUserTermsAndConditionsStatus(Continuation<? super TermsAndConditionsStatus> continuation);

    @PATCH("v1/life-insurances/{id}")
    Object patchLifeInsurance(@Path("id") String str, @Body PatchLifeInsuranceRequest patchLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation);

    @PATCH("v1/portfolio-applications/{applicationId}")
    Object patchPortfolioApplications(@Path("applicationId") String str, @Body Map<String, Object> map, Continuation<? super PortfolioApplication> continuation);

    @PATCH("v1/recurring-trading-orders/{id}")
    Object patchRecurringTradingOrder(@Path("id") String str, @Body TradingRecurringOrderUpdateRequest tradingRecurringOrderUpdateRequest, Continuation<? super TradingRecurringOrder> continuation);

    @POST("v1/life-insurances/{id}/accept-investment-line")
    Object postAcceptLifeInsuranceProposal(@Path("id") String str, Continuation<? super LifeInsuranceResponse> continuation);

    @POST("v1/life-insurances/{id}/fill-proposal")
    Object postFillLifeInsurance(@Path("id") String str, Continuation<? super LifeInsuranceResponse> continuation);

    @POST("v1/sipp/find-check-transfer/conversations/{id}/mark-as-read")
    Object postFindCheckAndTransferConversationMarkAsRead(@Path("id") String str, Continuation<? super PensionConversation> continuation);

    @POST("v1/sipp/find-check-transfer/conversations/{id}/messages")
    Object postFindCheckAndTransferConversationMessage(@Path("id") String str, @Body NewPensionConversationMessage newPensionConversationMessage, Continuation<? super PensionConversationMessage> continuation);

    @POST("v1/sipp/find-check-transfer-request")
    Object postFindCheckAndTransferRequest(@Body FindCheckTransferRequest findCheckTransferRequest, Continuation<? super FindCheckTransferResponse> continuation);

    @POST("v0/user/validation/kyc-sdk-token")
    Call<Map<String, Object>> postKycSdkToken(@Body Map<String, String> body);

    @POST("v1/portfolio-applications")
    Object postPortfolioApplications(@Body PortfolioApplicationRequest portfolioApplicationRequest, Continuation<? super PortfolioApplication> continuation);

    @POST("v1/promotions/apply-code")
    Object postPromotionsApplyCode(@Body Map<String, String> map, Continuation<? super ApplyPromoResponse> continuation);

    @POST("v1/promotions/verify-code")
    Object postPromotionsVerifyCode(@Body Map<String, String> map, Continuation<? super VerifyCodeResponse> continuation);

    @POST("v1/recommendations/{recommendationId}/ex-ante/costs-and-charges")
    Object postRecommendationExAnteCostsAndCharges(@Path("recommendationId") String str, @Body PortfolioRecommendationsCostsAndCharges.RequestBody requestBody, Continuation<? super PortfolioRecommendationsCostsAndCharges> continuation);

    @POST("v1/recommendations/{recommendationId}/ex-ante/suitability-report/{documentId}/accept")
    Object postRecommendationExAnteSuitabilityReportAccept(@Path("recommendationId") String str, @Path("documentId") String str2, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation);

    @POST("v1/recommendations/{recommendationId}/ex-ante/suitability-report/generate")
    Object postRecommendationExAnteSuitabilityReportGenerate(@Path("recommendationId") String str, @Body PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation);

    @POST("v1/recurring-trading-orders")
    Object postRecurringTradingOrders(@Body TradingRecurringOrderRequest tradingRecurringOrderRequest, Continuation<? super TradingRecurringOrder> continuation);

    @POST("v1/life-insurances/{id}/sign-application")
    Object postSignLifeInsuranceApplication(@Path("id") String str, Continuation<? super LifeInsuranceResponse> continuation);

    @POST("v0/transfers/isa")
    Object postTransferIsa(@Body TransferIsaRequest transferIsaRequest, Continuation<? super TransferIsaResponse> continuation);

    @POST("v1/user/signature")
    Object postUserSignature(@Body UserSignature userSignature, Continuation<? super Unit> continuation);

    @POST("v1/user/signature/add-permissions")
    Object postUserSignatureAddPermissions(@Body UserSignaturePermissions userSignaturePermissions, Continuation<? super Unit> continuation);

    @PUT("v0/user/contacts")
    Object putUserContacts(@Body Contacts contacts, Continuation<? super Contacts> continuation);

    @POST("v1/user/send-otp")
    Call<Unit> sendOTP(@Header("Authorization") String bearer);

    @POST("v1/user/foreign-tax-relief/{id}/submit")
    Object submitForeignTaxReliefDocument(@Path("id") String str, Continuation<? super TaxReliefResponse> continuation);

    @Headers({"Custom-Client-Timeout-Sec:5"})
    @PATCH("v0/app-preferences")
    Object updateAppPreferences(@Body Map<String, String> map, Continuation<? super AppPreferences> continuation);

    @PATCH("v1/life-insurances/legal-requirements")
    Object updateLifeInsuranceLegalRequirements(@Body UpdateLifeInsuranceLegalRequirementsRequest updateLifeInsuranceLegalRequirementsRequest, Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation);

    @PATCH("v1/portfolios/{id}")
    Object updatePortfolio(@Path("id") String str, @Body Map<String, String> map, Continuation<? super Unit> continuation);

    @POST("v0/notifications/devices")
    Object updatePushToken(@Body Map<String, String> map, Continuation<? super Unit> continuation);

    @POST("v1/recurring-trading-orders/update-day-of-month")
    Object updateRecurringTradingOrderDayOfMonth(@Body TradingRecurringOrderDayOfMonthRequest tradingRecurringOrderDayOfMonthRequest, Continuation<? super Unit> continuation);

    @POST("v1/recommendations/{recommendationId}/sustainability/verify")
    Object verifyRecommendationSustainability(@Path("recommendationId") String str, Continuation<? super PortfolioRecommendationsSustainability> continuation);

    @POST("v0/user/video-call/sdk-token")
    Object videoCallParams(Continuation<? super VideoCallParams> continuation);

    /* compiled from: MfApiPublic.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getAppointmentsCategories$default(MfApiPublic mfApiPublic, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppointmentsCategories");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return mfApiPublic.getAppointmentsCategories(str, continuation);
    }

    static /* synthetic */ Object getActivePortfolioApplications$default(MfApiPublic mfApiPublic, String str, String str2, int i, int i2, Continuation continuation, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getActivePortfolioApplications");
        }
        if ((i3 & 1) != 0) {
            str = null;
        }
        if ((i3 & 2) != 0) {
            str2 = null;
        }
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = 100;
        }
        return mfApiPublic.getActivePortfolioApplications(str, str2, i, i2, continuation);
    }

    static /* synthetic */ Object getPortfolioDisinvestmentRequests$default(MfApiPublic mfApiPublic, String str, int i, String str2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPortfolioDisinvestmentRequests");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return mfApiPublic.getPortfolioDisinvestmentRequests(str, i, str2, continuation);
    }

    static /* synthetic */ Object getPaymentOrders$default(MfApiPublic mfApiPublic, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaymentOrders");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return mfApiPublic.getPaymentOrders(str, continuation);
    }

    static /* synthetic */ Object getPaymentsCoordinates$default(MfApiPublic mfApiPublic, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaymentsCoordinates");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return mfApiPublic.getPaymentsCoordinates(str, continuation);
    }
}

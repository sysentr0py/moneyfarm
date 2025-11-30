package com.moneyfarm.data.http;

import android.app.Activity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.moneyfarm.data.legacy.Invoice;
import com.moneyfarm.data.legacy.InvoiceDiscrepancy;
import com.moneyfarm.data.legacy.NewSIPPTransferIn;
import com.moneyfarm.data.legacy.Payment;
import com.moneyfarm.data.legacy.RecurringPayment;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.data.legacy.SignBrokerageMandateRequest;
import com.moneyfarm.data.legacy.Withdraw;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.network.model.PortfolioReportResponse;
import com.moneyfarm.data.publicApi.Account;
import com.moneyfarm.data.publicApi.Allowance;
import com.moneyfarm.data.publicApi.Appointment;
import com.moneyfarm.data.publicApi.AppointmentCategories;
import com.moneyfarm.data.publicApi.AppointmentRequest;
import com.moneyfarm.data.publicApi.Appointments;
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
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import com.rudderstack.android.sdk.core.MessageType;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Message;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;

/* compiled from: MfClientManagerDelegate.kt */
@Metadata(d1 = {"\u0000ø\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000e\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH¦@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0016\u001a\u00020\u0017H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0018\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001a\u001a\u00020\u001bH¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010\u0006J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001dH&J$\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H¦@¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J8\u0010)\u001a\u00020*2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010!2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010!2\b\u0010.\u001a\u0004\u0018\u00010/H¦@¢\u0006\u0002\u00100J\u000e\u00101\u001a\u000202H¦@¢\u0006\u0002\u0010\u0006J\u000e\u00103\u001a\u000204H¦@¢\u0006\u0002\u0010\u0006J\u0016\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J&\u00108\u001a\u0002092\u0006\u00107\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010<J\u000e\u0010=\u001a\u00020>H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020C0!2\u0006\u0010A\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J>\u0010D\u001a\u00020E2\u0006\u0010A\u001a\u00020\u001d2\u000e\u0010F\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`H2\u000e\u0010I\u001a\n\u0018\u00010Gj\u0004\u0018\u0001`H2\u0006\u0010J\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010KJD\u0010L\u001a\b\u0012\u0004\u0012\u00020N0M2\u0006\u0010O\u001a\u00020\u001d2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010TJ\u001e\u0010U\u001a\u00020N2\u0006\u0010O\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010VJ,\u0010W\u001a\b\u0012\u0004\u0012\u00020X0!2\u0006\u0010O\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020ZH¦@¢\u0006\u0002\u0010[J&\u0010\\\u001a\u00020]2\u0006\u0010O\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020^H¦@¢\u0006\u0002\u0010_J\u0016\u0010`\u001a\u00020]2\u0006\u0010a\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0016\u0010b\u001a\u00020]2\u0006\u0010c\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0014\u0010d\u001a\b\u0012\u0004\u0012\u00020e0!H¦@¢\u0006\u0002\u0010\u0006J\u0014\u0010f\u001a\b\u0012\u0004\u0012\u00020g0!H¦@¢\u0006\u0002\u0010\u0006J\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020i0MH¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010j\u001a\u00020i2\u0006\u0010A\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0014\u0010k\u001a\b\u0012\u0004\u0012\u00020l0!H¦@¢\u0006\u0002\u0010\u0006J\\\u0010m\u001a\b\u0012\u0004\u0012\u00020n0M2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010o\u001a\u0004\u0018\u00010\u001d2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0p2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001d0p2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u001d0pH¦@¢\u0006\u0002\u0010sJ\u0016\u0010t\u001a\u00020]2\u0006\u0010Y\u001a\u00020uH¦@¢\u0006\u0002\u0010vJ \u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020\u00032\b\u0010o\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010zJ\u0016\u0010{\u001a\u00020]2\u0006\u0010Y\u001a\u00020|H¦@¢\u0006\u0002\u0010}J\u0014\u0010~\u001a\b\u0012\u0004\u0012\u00020\u007f0!H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010!H¦@¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0082\u0001\u001a\u00020]2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H¦@¢\u0006\u0003\u0010\u0085\u0001J\u0016\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010!H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0087\u0001\u001a\u00020]2\u0007\u0010\u0088\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0016\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010!H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010!H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u008c\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010!H¦@¢\u0006\u0002\u0010\u0006J\u0019\u0010\u008e\u0001\u001a\u00030\u008f\u00012\u0007\u0010\u0090\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0010\u0010\u0091\u0001\u001a\u00030\u0092\u0001H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0093\u0001\u001a\u00030\u0092\u0001H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0094\u0001\u001a\u00030\u0095\u0001H¦@¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0096\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0010\u0010\u0098\u0001\u001a\u00030\u0099\u0001H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u009a\u0001\u001a\u00030\u009b\u0001H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u009c\u0001\u001a\u00030\u009d\u0001H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u009e\u0001\u001a\u00030\u009f\u0001H¦@¢\u0006\u0002\u0010\u0006J'\u0010 \u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010¡\u00012\u0007\u0010¢\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001b\u0010£\u0001\u001a\u00030¤\u00012\b\u0010¥\u0001\u001a\u00030¦\u0001H¦@¢\u0006\u0003\u0010§\u0001J\u001b\u0010¨\u0001\u001a\u00030¤\u00012\b\u0010¥\u0001\u001a\u00030¦\u0001H¦@¢\u0006\u0003\u0010§\u0001J\u0019\u0010©\u0001\u001a\u00030¤\u00012\u0007\u0010ª\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0018\u0010«\u0001\u001a\u00030¬\u00012\u0006\u0010O\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0018\u0010\u00ad\u0001\u001a\u00030®\u00012\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J0\u0010¯\u0001\u001a\u00020]2\u0006\u0010o\u001a\u00020\u001d2\u0016\u0010°\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001d0±\u0001H¦@¢\u0006\u0003\u0010²\u0001J\u0017\u0010³\u0001\u001a\u00020]2\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J7\u0010´\u0001\u001a\u00030µ\u00012\u0006\u0010o\u001a\u00020\u001d2\r\u0010¶\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0!2\r\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0!H¦@¢\u0006\u0003\u0010¸\u0001J(\u0010¹\u0001\u001a\t\u0012\u0005\u0012\u00030º\u00010!2\u0006\u0010o\u001a\u00020\u001d2\u0007\u0010+\u001a\u00030»\u0001H¦@¢\u0006\u0003\u0010¼\u0001J#\u0010½\u0001\u001a\u00030º\u00012\u0006\u0010o\u001a\u00020\u001d2\b\u0010¾\u0001\u001a\u00030¿\u0001H¦@¢\u0006\u0003\u0010À\u0001J!\u0010Á\u0001\u001a\u00030º\u00012\u0006\u0010o\u001a\u00020\u001d2\u0007\u0010Â\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010VJ\u0018\u0010Ã\u0001\u001a\u00030\u0092\u00012\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0018\u0010Ä\u0001\u001a\u00030\u0092\u00012\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J6\u0010Å\u0001\u001a\u00030\u0092\u00012\u0006\u0010o\u001a\u00020\u001d2\u0007\u0010Æ\u0001\u001a\u00020\u001d2\b\u0010F\u001a\u0004\u0018\u00010\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0003\u0010Ç\u0001JG\u0010È\u0001\u001a\u00030É\u00012\u0006\u0010o\u001a\u00020\u001d2\u0007\u0010Æ\u0001\u001a\u00020\u001d2\u0007\u0010Ê\u0001\u001a\u00020\u001d2\b\u0010F\u001a\u0004\u0018\u00010\u001d2\u0010\u0010Ë\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ì\u0001\u0018\u00010!H¦@¢\u0006\u0003\u0010Í\u0001J7\u0010Î\u0001\u001a\t\u0012\u0005\u0012\u00030Ï\u00010!2\u0006\u0010o\u001a\u00020\u001d2\u0007\u0010Æ\u0001\u001a\u00020\u001d2\r\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0!H¦@¢\u0006\u0003\u0010Ð\u0001J,\u0010Ñ\u0001\u001a\u00030Ò\u00012\u0006\u0010o\u001a\u00020\u001d2\b\u0010F\u001a\u0004\u0018\u00010\u001d2\b\u0010I\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010<J4\u0010Ó\u0001\u001a\u00030Ô\u00012\u0010\u0010Õ\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u001d\u0018\u00010Ö\u00012\u000f\u0010×\u0001\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H¦@¢\u0006\u0003\u0010Ø\u0001J\u0018\u0010Ù\u0001\u001a\u00030Ú\u00012\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0017\u0010Û\u0001\u001a\u00020]2\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0018\u0010Ü\u0001\u001a\u00030Ý\u00012\u0006\u0010o\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J5\u0010Þ\u0001\u001a\t\u0012\u0005\u0012\u00030ß\u00010!2\r\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0!2\r\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0!H¦@¢\u0006\u0003\u0010â\u0001J\u0019\u0010ã\u0001\u001a\u00030ß\u00012\u0007\u0010ä\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010å\u0001\u001a\u00030ß\u00012\u0007\u0010Y\u001a\u00030æ\u0001H¦@¢\u0006\u0003\u0010ç\u0001JG\u0010è\u0001\u001a\u00030ß\u00012\u0007\u0010ä\u0001\u001a\u00020\u001d2\n\u0010¢\u0001\u001a\u0005\u0018\u00010é\u00012\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u001d2\t\u0010ë\u0001\u001a\u0004\u0018\u00010\u00032\t\u0010ì\u0001\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0003\u0010í\u0001J\u0018\u0010î\u0001\u001a\u00020]2\u0007\u0010ä\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J#\u0010ï\u0001\u001a\u00030ð\u00012\u0006\u0010o\u001a\u00020\u001d2\b\u0010ñ\u0001\u001a\u00030ò\u0001H¦@¢\u0006\u0003\u0010ó\u0001J#\u0010ô\u0001\u001a\u00030®\u00012\u0006\u0010o\u001a\u00020\u001d2\b\u0010ñ\u0001\u001a\u00030õ\u0001H¦@¢\u0006\u0003\u0010ö\u0001J\"\u0010÷\u0001\u001a\u00030ø\u00012\u0007\u0010ù\u0001\u001a\u00020\u001d2\u0007\u0010ú\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010VJD\u0010û\u0001\u001a\u00030ü\u00012\u0007\u0010ù\u0001\u001a\u00020\u001d2\u0007\u0010ý\u0001\u001a\u00020Q2\n\u0010þ\u0001\u001a\u0005\u0018\u00010ÿ\u00012\n\u0010\u0080\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010ú\u0001\u001a\u00020\u001dH¦@¢\u0006\u0003\u0010\u0081\u0002J#\u0010\u0082\u0002\u001a\u00030\u0083\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u001d2\u0007\u0010Y\u001a\u00030\u0085\u0002H¦@¢\u0006\u0003\u0010\u0086\u0002J\"\u0010\u0087\u0002\u001a\u00030\u0083\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u001d2\u0007\u0010ª\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010VJ8\u0010\u0088\u0002\u001a\u00030\u0089\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u001d2\r\u0010\u008a\u0002\u001a\b\u0012\u0004\u0012\u00020Q0!2\r\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u00020\u001d0!H¦@¢\u0006\u0003\u0010¸\u0001J\u0019\u0010\u008c\u0002\u001a\u00030\u008d\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J$\u0010\u008e\u0002\u001a\u00030\u008f\u00022\u0007\u0010ú\u0001\u001a\u00020\u001d2\t\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010VJ\u0018\u0010\u0091\u0002\u001a\u00020]2\u0007\u0010\u0092\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0010\u0010\u0093\u0002\u001a\u00030\u0094\u0002H¦@¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0095\u0002\u001a\u00030\u0096\u00022\b\u0010\u0097\u0002\u001a\u00030\u0098\u0002H¦@¢\u0006\u0003\u0010\u0099\u0002J7\u0010\u009a\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010¡\u00012\u000b\u0010\u009b\u0002\u001a\u00060Gj\u0002`H2\t\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0003\u0010\u009d\u0002J\u001b\u0010\u009e\u0002\u001a\u00030\u009f\u00022\t\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010 \u0002\u001a\u00020]2\b\u0010¡\u0002\u001a\u00030¢\u0002H¦@¢\u0006\u0003\u0010£\u0002J\u001a\u0010¤\u0002\u001a\u00030¥\u00022\u0007\u0010Y\u001a\u00030¦\u0002H¦@¢\u0006\u0003\u0010§\u0002Jg\u0010¨\u0002\u001a\t\u0012\u0005\u0012\u00030¥\u00020M2\u000e\u0010o\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!2\n\u0010©\u0002\u001a\u0005\u0018\u00010ª\u00022\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010QH¦@¢\u0006\u0003\u0010«\u0002J\u0019\u0010¬\u0002\u001a\u00030¥\u00022\u0007\u0010\u00ad\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0019\u0010®\u0002\u001a\u00030¯\u00022\u0007\u0010\u00ad\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J)\u0010°\u0002\u001a\t\u0012\u0005\u0012\u00030¯\u00020!2\u0007\u0010\u00ad\u0002\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010VJZ\u0010±\u0002\u001a\t\u0012\u0005\u0012\u00030²\u00020M2\u0007\u0010\u0090\u0002\u001a\u00020\u001d2\t\u0010³\u0002\u001a\u0004\u0018\u00010\u001d2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010S\u001a\u0004\u0018\u00010\u001d2\u000f\u0010´\u0002\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H¦@¢\u0006\u0003\u0010µ\u0002JN\u0010¶\u0002\u001a\t\u0012\u0005\u0012\u00030²\u00020M2\u0007\u0010·\u0002\u001a\u00020\u001d2\u0007\u0010\u0090\u0002\u001a\u00020\u001d2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\u000f\u0010´\u0002\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H¦@¢\u0006\u0003\u0010¸\u0002J+\u0010¹\u0002\u001a\u00030º\u00022\u0007\u0010\u0090\u0002\u001a\u00020\u001d2\u000f\u0010´\u0002\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010!H¦@¢\u0006\u0003\u0010»\u0002J\u0019\u0010¼\u0002\u001a\u00030½\u00022\u0007\u0010¾\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010¿\u0002\u001a\u00030À\u00022\u0007\u0010Y\u001a\u00030¦\u0002H§@¢\u0006\u0003\u0010§\u0002J\u001a\u0010Á\u0002\u001a\u00030Â\u00022\u0007\u0010Y\u001a\u00030Ã\u0002H¦@¢\u0006\u0003\u0010Ä\u0002J\u001a\u0010Å\u0002\u001a\u00030Æ\u00022\u0007\u0010Y\u001a\u00030Ç\u0002H¦@¢\u0006\u0003\u0010È\u0002J\u001a\u0010É\u0002\u001a\u00030Ê\u00022\u0007\u0010Y\u001a\u00030Ë\u0002H¦@¢\u0006\u0003\u0010Ì\u0002J\u001a\u0010Í\u0002\u001a\u00030Î\u00022\u0007\u0010Y\u001a\u00030Ï\u0002H¦@¢\u0006\u0003\u0010Ð\u0002J\u0019\u0010Ñ\u0002\u001a\u00030Ò\u00022\u0007\u0010ª\u0001\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010Ó\u0002\u001a\u00030Ô\u00022\u0007\u0010Y\u001a\u00030Õ\u0002H¦@¢\u0006\u0003\u0010Ö\u0002J\u0019\u0010×\u0002\u001a\u00030Ô\u00022\u0007\u0010Ø\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J#\u0010Ù\u0002\u001a\u00030Ô\u00022\u0007\u0010Ø\u0002\u001a\u00020\u001d2\u0007\u0010Y\u001a\u00030Ú\u0002H¦@¢\u0006\u0003\u0010Û\u0002J\u0019\u0010Ü\u0002\u001a\u00030Ô\u00022\u0007\u0010Ø\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0010\u0010Ý\u0002\u001a\u00030Þ\u0002H¦@¢\u0006\u0002\u0010\u0006J\u001a\u0010ß\u0002\u001a\u00030Þ\u00022\u0007\u0010Y\u001a\u00030à\u0002H¦@¢\u0006\u0003\u0010á\u0002J\u0019\u0010â\u0002\u001a\u00030Ô\u00022\u0007\u0010Ø\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0019\u0010ã\u0002\u001a\u00030Ô\u00022\u0007\u0010Ø\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0019\u0010ä\u0002\u001a\u00020]2\u0007\u0010Y\u001a\u00030å\u0002H¦@¢\u0006\u0003\u0010æ\u0002J=\u0010ç\u0002\u001a\u00030è\u00022\n\u0010é\u0002\u001a\u0005\u0018\u00010ê\u00022\b\u0010ë\u0002\u001a\u00030ì\u00022\u0014\u0010í\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0¡\u0001H¦@¢\u0006\u0003\u0010î\u0002J\u0019\u0010ï\u0002\u001a\u00030ð\u00022\u0007\u0010ñ\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J1\u0010ò\u0002\u001a\t\u0012\u0005\u0012\u00030ó\u00020!2\u000e\u0010ô\u0002\u001a\t\u0012\u0005\u0012\u00030é\u00010!2\b\u0010õ\u0002\u001a\u00030ö\u0002H¦@¢\u0006\u0003\u0010÷\u0002J#\u0010ø\u0002\u001a\u00030ù\u00022\u0006\u00107\u001a\u00020\u001d2\b\u0010ú\u0002\u001a\u00030û\u0002H¦@¢\u0006\u0003\u0010ü\u0002J \u0010ý\u0002\u001a\t\u0012\u0005\u0012\u00030þ\u00020M2\b\u0010+\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010ÿ\u0002\u001a\u00030þ\u00022\u0007\u0010Y\u001a\u00030\u0080\u0003H¦@¢\u0006\u0003\u0010\u0081\u0003J\u0018\u0010\u0082\u0003\u001a\u00020]2\u0007\u0010\u0083\u0003\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0019\u0010\u0084\u0003\u001a\u00030þ\u00022\u0007\u0010\u0083\u0003\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u0010\u0010\u0085\u0003\u001a\u00030\u0086\u0003H¦@¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0087\u0003\u001a\u00020]2\u0007\u0010Y\u001a\u00030\u0086\u0003H¦@¢\u0006\u0003\u0010\u0088\u0003J\u0019\u0010\u0089\u0003\u001a\u00020]2\u0007\u0010Y\u001a\u00030\u008a\u0003H¦@¢\u0006\u0003\u0010\u008b\u0003J\u0016\u0010\u008c\u0003\u001a\t\u0012\u0005\u0012\u00030\u008d\u00030MH¦@¢\u0006\u0002\u0010\u0006J\u0019\u0010\u008e\u0003\u001a\u00030\u008d\u00032\u0007\u0010\u008f\u0003\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001f\u0010\u0090\u0003\u001a\t\u0012\u0005\u0012\u00030\u0091\u00030M2\u0007\u0010\u008f\u0003\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J$\u0010\u0092\u0003\u001a\u00030\u0091\u00032\u0007\u0010\u008f\u0003\u001a\u00020\u001d2\b\u0010\u0093\u0003\u001a\u00030\u0094\u0003H¦@¢\u0006\u0003\u0010\u0095\u0003JI\u0010\u0096\u0003\u001a\t\u0012\u0005\u0012\u00030\u0097\u00030M2\b\u0010o\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001d2\b\u0010O\u001a\u0004\u0018\u00010\u001d2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010QH¦@¢\u0006\u0003\u0010\u0098\u0003J\u001a\u0010\u0099\u0003\u001a\u00030\u0097\u00032\u0007\u0010Y\u001a\u00030\u009a\u0003H¦@¢\u0006\u0003\u0010\u009b\u0003J\"\u0010\u009c\u0003\u001a\u00030\u0097\u00032\u0006\u0010A\u001a\u00020\u001d2\u0007\u0010Y\u001a\u00030\u009d\u0003H¦@¢\u0006\u0003\u0010\u009e\u0003J\u0017\u0010\u009f\u0003\u001a\u00020]2\u0006\u0010A\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010 \u0003\u001a\u00030¡\u00032\b\u0010o\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010(J\u001a\u0010¢\u0003\u001a\u00020]2\b\u0010£\u0003\u001a\u00030¤\u0003H¦@¢\u0006\u0003\u0010¥\u0003J\u0019\u0010¦\u0003\u001a\u00030§\u00032\u0007\u0010ñ\u0002\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010(J?\u0010¨\u0003\u001a\t\u0012\u0005\u0012\u00030©\u00030M2\u0007\u0010ª\u0003\u001a\u00020\u001d2\b\u0010P\u001a\u0004\u0018\u00010Q2\b\u0010R\u001a\u0004\u0018\u00010Q2\t\u0010«\u0003\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0003\u0010¬\u0003J\u001b\u0010\u00ad\u0003\u001a\u00030®\u00032\b\u0010¡\u0002\u001a\u00030¯\u0003H¦@¢\u0006\u0003\u0010°\u0003J\u0010\u0010±\u0003\u001a\u00030²\u0003H¦@¢\u0006\u0002\u0010\u0006J+\u0010³\u0003\u001a\u00030´\u00032\u0006\u0010o\u001a\u00020\u001d2\u0007\u0010µ\u0003\u001a\u00020\u001d2\b\u0010O\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0002\u0010<J\"\u0010¶\u0003\u001a\u00030·\u00032\u0007\u0010¸\u0003\u001a\u00020\u001d2\u0007\u0010¹\u0003\u001a\u00020\u001dH¦@¢\u0006\u0002\u0010V¨\u0006º\u0003À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/data/http/MfClientManagerDelegate;", "", "isLoggedIn", "", "getUser", "Lcom/moneyfarm/data/publicApi/user/User;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserLoginDetails", "Lcom/moneyfarm/data/publicApi/user/LoginDetails;", "getUserConsultant", "Lcom/moneyfarm/data/publicApi/user/Consultant;", "getUserContacts", "Lcom/moneyfarm/data/publicApi/user/Contacts;", "putUserContacts", "contacts", "(Lcom/moneyfarm/data/publicApi/user/Contacts;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserPersonalDetails", "Lcom/moneyfarm/data/publicApi/user/PersonalDetails;", "getUserInvestorProfile", "Lcom/moneyfarm/data/publicApi/user/InvestorProfile;", "getUserFinancialSummary", "Lcom/moneyfarm/data/publicApi/user/FinancialSummary;", "getUserRequiredActions", "Lcom/moneyfarm/data/publicApi/user/RequiredActionResponse;", "getUserCitizenships", "Lcom/moneyfarm/data/publicApi/user/CitizenshipResponse;", "getUserTaxResidence", "Lcom/moneyfarm/data/publicApi/user/TaxResidenceResponse;", "getUserLegacyId", "", "getUserPlatform", "getUserJWT", "getDocuments", "", "Lcom/moneyfarm/data/publicApi/user/Documents$Document;", "documentTypes", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDocument", "Lokhttp3/ResponseBody;", "uuid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserIdentificationDocuments", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocumentsResponse;", "status", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Status;", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$Type;", "requestType", "Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/user/IdentificationDocument$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromotions", "Lcom/moneyfarm/data/publicApi/promotions/PromotionsResponse;", "getPromotionsReferralCodes", "Lcom/moneyfarm/data/publicApi/promotions/ReferralCodesResponse;", "postPromotionsApplyCode", "Lcom/moneyfarm/data/publicApi/promotions/ApplyPromoResponse;", "code", "postPromotionsVerifyCode", "Lcom/moneyfarm/data/publicApi/promotions/VerifyCodeResponse;", MediaCallbackResultReceiver.KEY_COUNTRY, "partner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/data/publicApi/TermsAndConditionsStatus;", "getInstrumentDetails", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "id", "getInstrumentTickSize", "Lcom/moneyfarm/data/publicApi/instruments/TickSizeResponse;", "getSeriesOfHistoryMarketPrice", "Lcom/moneyfarm/data/publicApi/HistoryMarketPrice;", "from", "", "Lcom/moneyfarm/domain/entities/DateTime;", TypedValues.TransitionType.S_TO, "frequency", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateActions", "Lcom/moneyfarm/data/publicApi/PaginateResponse;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "instrumentId", MessageType.PAGE, "", "pageSize", "sort", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCorporateAction", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateElectionOptions", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "request", "Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CalculateElectionOptionsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "electCorporateAction", "", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecurringPayment", "recurringPaymentId", "cancelWithdraw", "withdrawId", "getWithdrawalList", "Lcom/moneyfarm/data/legacy/Withdraw;", "getRecurringPayments", "Lcom/moneyfarm/data/legacy/RecurringPayment;", "getBankAccounts", "Lcom/moneyfarm/data/publicApi/payment/BankAccount;", "getBankAccount", "getPayments", "Lcom/moneyfarm/data/legacy/Payment;", "getPaymentOrders", "Lcom/moneyfarm/data/publicApi/payment/PaymentOrder;", "portfolioId", "", "frequencyType", "paymentMethod", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPaymentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreatePaymentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInvestmentOrders", "Lcom/moneyfarm/data/publicApi/payment/InvestmentOrders;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "(ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createInvestmentOrder", "Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;", "(Lcom/moneyfarm/data/publicApi/payment/CreateInvestmentOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getManagementFees", "Lcom/moneyfarm/data/publicApi/ManagementFees;", "getSippTransfersIn", "Lcom/moneyfarm/data/legacy/SIPPTransferIn;", "addSippTransfersIn", "sippTransfer", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "(Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSippTransfersInCurrentSession", "deleteSippTransferIn", "transferId", "submitSippTransfersIn", "invoices", "Lcom/moneyfarm/data/legacy/Invoice;", "invoicesDiscrepancies", "Lcom/moneyfarm/data/legacy/InvoiceDiscrepancy;", "getAccount", "Lcom/moneyfarm/data/publicApi/Account;", "accountId", "getHistoricalMarketValueSeries", "Lcom/moneyfarm/data/publicApi/Series;", "getHistoricalNetContributionSeries", "getAllowanceISA", "Lcom/moneyfarm/data/publicApi/Allowance;", "getAllowanceJISA", "beneficiaryId", "getProducts", "Lcom/moneyfarm/data/publicApi/Products;", "getCustomerSegment", "Lcom/moneyfarm/data/publicApi/CustomerSegment;", "getCustomerPackages", "Lcom/moneyfarm/data/publicApi/CustomerPackages;", "getUserCustomerPackage", "Lcom/moneyfarm/data/publicApi/user/CustomerPackage;", "portfolioSuggestionRules", "", "product", "generateForeignTaxReliefDocument", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefResponse;", "documentType", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;", "(Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForeignTaxReliefDocument", "submitForeignTaxReliefDocument", "documentId", "getTaxReliefAgreements", "Lcom/moneyfarm/data/publicApi/user/taxRelief/TaxReliefAgreementResponse;", "getPortfolioDetail", "Lcom/moneyfarm/data/publicApi/Portfolio;", "updatePortfolio", Message.JsonKeys.PARAMS, "", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getPortfolioPerformances", "Lcom/moneyfarm/data/publicApi/PortfolioPerformances;", "performanceTypes", "periods", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioDisinvestmentRequests", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest;", "Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioDisinvestmentRequest$Status;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioDisinvestmentRequests", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelPortfolioDisinvestmentRequests", "disinvestmentRequestId", "getPortfolioHistoricalMarketValueSeries", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "type", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalPerformanceTimeFramedSeries", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries;", "performanceType", "exclusions", "Lcom/moneyfarm/data/publicApi/TimeFramedSeries$Exclusion;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/data/publicApi/HistoricalAnnualizedPerformance;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioMarketValueBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioMarketValueBreakdown;", "getPortfolioBreakdown", "Lcom/moneyfarm/data/publicApi/PortfolioBreakdown;", "portfolioIds", "", "criteria", "(Ljava/util/Collection;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioPromotionInterests", "Lcom/moneyfarm/data/publicApi/PortfolioPromotionInterests;", "createPortfolioReport", "getPortfolioReport", "Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "getActivePortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplication;", "productIds", "statuses", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "applicationId", "postPortfolioApplications", "Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;", "(Lcom/moneyfarm/data/publicApi/PortfolioApplicationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "Lcom/moneyfarm/data/publicApi/Product;", "portfolioName", ProductIntroRoute.ProductIntroName.IS_TRANSFER, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/Product;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolioApplications", "askPortfolioRecommendations", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendations;", "payload", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePortfolioModel", "Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/ChangePortfolioModelRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getModelPortfolio", "Lcom/moneyfarm/data/publicApi/ModelPortfolio;", "modelPortfolioId", "legalEntityId", "getProjectedValues", "Lcom/moneyfarm/data/publicApi/ModelPortfolio$ExpectedPerformances;", "years", "initialPortfolioValue", "", "monthlyContribution", "(Ljava/lang/String;ILjava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportGenerate", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReport;", "recommendationId", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecommendationExAnteSuitabilityReportAccept", "postRecommendationExAnteCostsAndCharges", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsCostsAndCharges;", "periodYears", "modelPortfolioIds", "verifyRecommendationSustainability", "Lcom/moneyfarm/data/publicApi/PortfolioRecommendationsSustainability;", "getModelPortfolioComponents", "Lcom/moneyfarm/data/publicApi/ModelPortfolioComponents;", "productId", "deleteAppointment", "appointmentId", "getAppointments", "Lcom/moneyfarm/data/publicApi/Appointments;", "bookAppointment", "Lcom/moneyfarm/data/publicApi/Appointment;", "appointmentRequest", "Lcom/moneyfarm/data/publicApi/AppointmentRequest;", "(Lcom/moneyfarm/data/publicApi/AppointmentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsAvailability", "epochTime", "category", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAppointmentsCategories", "Lcom/moneyfarm/data/publicApi/AppointmentCategories;", "bookImmediateCallback", SentryLogEvent.JsonKeys.BODY, "Lcom/moneyfarm/data/publicApi/ImmediateCallback;", "(Lcom/moneyfarm/data/publicApi/ImmediateCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTradingOrder", "Lcom/moneyfarm/data/publicApi/trading/TradingOrder;", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrder", "side", "Lcom/moneyfarm/data/publicApi/trading/TradingSide;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/data/publicApi/trading/TradingSide;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderById", "orderId", "cancelTradingOrderById", "Lcom/moneyfarm/data/publicApi/trading/TradingOrderCancelStatus;", "getTradingCancellationRequest", "getTradingOrderInstrument", "Lcom/moneyfarm/data/publicApi/instruments/Instrument;", "collectionId", "assetTypes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingOrderInstrumentDiscover", "queryString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTradingCollections", "Lcom/moneyfarm/data/publicApi/trading/TradingCollectionsResponse;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentExchangeStatus", "Lcom/moneyfarm/data/publicApi/ExchangeStatus;", "exchangeId", "calculateMarketFees", "Lcom/moneyfarm/data/publicApi/MarketFees;", "getEstimateFees", "Lcom/moneyfarm/data/publicApi/trading/EstimateFees;", "Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/EstimateFeesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTaxes", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesResponse;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTaxesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateInstrumentTradingRules", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRules;", "Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;", "(Lcom/moneyfarm/data/publicApi/trading/InstrumentTradingRulesRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportResponse;", "Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;", "(Lcom/moneyfarm/data/publicApi/trading/ExAnteGenerateReportRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptExAnteReport", "Lcom/moneyfarm/data/publicApi/trading/ExAnteAcceptReportResponse;", "createLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceResponse;", "Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/CreateLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLifeInsurance", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "patchLifeInsurance", "Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/lifeinsurance/PatchLifeInsuranceRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postFillLifeInsurance", "getLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/LifeInsuranceLegalRequirementsResponse;", "updateLifeInsuranceLegalRequirements", "Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;", "(Lcom/moneyfarm/data/publicApi/lifeinsurance/UpdateLifeInsuranceLegalRequirementsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postAcceptLifeInsuranceProposal", "postSignLifeInsuranceApplication", "signBrokerageMandate", "Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;", "(Lcom/moneyfarm/data/legacy/SignBrokerageMandateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWizardFlows", "Lcom/moneyfarm/data/legacy/Wizard;", "activity", "Landroid/app/Activity;", "wizard", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "queryParams", "(Landroid/app/Activity;Lcom/moneyfarm/data/legacy/Wizard$Type;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadFileByUrl", "Ljava/io/InputStream;", "url", "getBenchmarks", "Lcom/moneyfarm/data/publicApi/Benchmark;", ECommerceParamNames.PRODUCTS, "currency", "Lcom/moneyfarm/data/publicApi/Benchmark$Currency;", "(Ljava/util/List;Lcom/moneyfarm/data/publicApi/Benchmark$Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory;", "timeFrameSize", "Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/BenchmarkPerformanceHistory$TimeFrameSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferRequests", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferResponse;", "postFindCheckAndTransferRequest", "Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;", "(Lcom/moneyfarm/data/publicApi/pension/FindCheckTransferRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteFindCheckAndTransferRequest", "findCheckTransferId", "confirmFindCheckAndTransferRequest", "getUserSignature", "Lcom/moneyfarm/data/publicApi/user/UserSignature;", "postUserSignature", "(Lcom/moneyfarm/data/publicApi/user/UserSignature;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postUserSignatureAddPermissions", "Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;", "(Lcom/moneyfarm/data/publicApi/user/UserSignaturePermissions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFindCheckAndTransferConversations", "Lcom/moneyfarm/data/publicApi/pension/PensionConversation;", "postFindCheckAndTransferConversationMarkAsRead", "conversationId", "getFindCheckAndTransferConversationMessages", "Lcom/moneyfarm/data/publicApi/pension/PensionConversationMessage;", "postFindCheckAndTransferConversationMessage", "newPensionConversationMessage", "Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/pension/NewPensionConversationMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrder;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchRecurringTradingOrders", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;", "(Ljava/lang/String;Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderUpdateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelRecurringTradingOrder", "getRecurringTradingOrdersSummary", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrdersSummary;", "updateRecurringTradingOrderDayOfMonth", "updateOrderDayOfMonthRequest", "Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;", "(Lcom/moneyfarm/data/publicApi/trading/TradingRecurringOrderDayOfMonthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPromoFreeFees", "Lcom/moneyfarm/data/publicApi/trading/PromoFreeFees;", "getProviders", "Lcom/moneyfarm/data/publicApi/Provider;", "investmentType", "searchByName", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postTransferIsa", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaResponse;", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;", "(Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransferIsaList", "Lcom/moneyfarm/data/publicApi/transferisa/TransferIsaListResponse;", "getPortfolioHoldings", "Lcom/moneyfarm/data/publicApi/Holdings;", "strategy", "getFxRate", "Lcom/moneyfarm/data/publicApi/trading/FxRateResponse;", "baseCurrency", "quoteCurrency", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface MfClientManagerDelegate {
    Object acceptExAnteReport(String str, Continuation<? super ExAnteAcceptReportResponse> continuation);

    Object addSippTransfersIn(NewSIPPTransferIn newSIPPTransferIn, Continuation<? super Unit> continuation);

    Object askPortfolioRecommendations(String str, PortfolioRecommendationsRequest portfolioRecommendationsRequest, Continuation<? super PortfolioRecommendations> continuation);

    Object bookAppointment(AppointmentRequest appointmentRequest, Continuation<? super Appointment> continuation);

    Object bookImmediateCallback(ImmediateCallback immediateCallback, Continuation<? super Unit> continuation);

    Object calculateElectionOptions(String str, String str2, CalculateElectionOptionsRequest calculateElectionOptionsRequest, Continuation<? super List<CorporateActionElectionOption>> continuation);

    Object calculateInstrumentTaxes(InstrumentTaxesRequest instrumentTaxesRequest, Continuation<? super InstrumentTaxesResponse> continuation);

    Object calculateInstrumentTradingRules(InstrumentTradingRulesRequest instrumentTradingRulesRequest, Continuation<? super InstrumentTradingRules> continuation);

    @Deprecated(message = "We have to use this api for recurring orders until be will be ready", replaceWith = @ReplaceWith(expression = "getEstimateFees()", imports = {}))
    Object calculateMarketFees(TradingOrderRequest tradingOrderRequest, Continuation<? super MarketFees> continuation);

    Object cancelPortfolioDisinvestmentRequests(String str, String str2, Continuation<? super PortfolioDisinvestmentRequest> continuation);

    Object cancelRecurringTradingOrder(String str, Continuation<? super Unit> continuation);

    Object cancelTradingOrderById(String str, Continuation<? super TradingOrderCancelStatus> continuation);

    Object cancelWithdraw(String str, Continuation<? super Unit> continuation);

    Object changePortfolioModel(String str, ChangePortfolioModelRequest changePortfolioModelRequest, Continuation<? super Portfolio> continuation);

    Object closePortfolio(String str, Continuation<? super Unit> continuation);

    Object closePortfolioApplications(String str, Continuation<? super Unit> continuation);

    Object confirmFindCheckAndTransferRequest(String str, Continuation<? super FindCheckTransferResponse> continuation);

    Object createInvestmentOrder(CreateInvestmentOrderRequest createInvestmentOrderRequest, Continuation<? super Unit> continuation);

    Object createLifeInsurance(CreateLifeInsuranceRequest createLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation);

    Object createPaymentOrder(CreatePaymentOrderRequest createPaymentOrderRequest, Continuation<? super Unit> continuation);

    Object createPortfolioDisinvestmentRequests(String str, double d, Continuation<? super PortfolioDisinvestmentRequest> continuation);

    Object createPortfolioReport(String str, Continuation<? super Unit> continuation);

    Object createTradingOrder(TradingOrderRequest tradingOrderRequest, Continuation<? super TradingOrder> continuation);

    Object deleteAppointment(String str, Continuation<? super Unit> continuation);

    Object deleteFindCheckAndTransferRequest(String str, Continuation<? super Unit> continuation);

    Object deleteRecurringPayment(String str, Continuation<? super Unit> continuation);

    Object deleteSippTransferIn(String str, Continuation<? super Unit> continuation);

    Object downloadFileByUrl(String str, Continuation<? super InputStream> continuation);

    Object electCorporateAction(String str, String str2, CorporateActionElectRequest corporateActionElectRequest, Continuation<? super Unit> continuation);

    Object generateExAnteReport(ExAnteGenerateReportRequest exAnteGenerateReportRequest, Continuation<? super ExAnteGenerateReportResponse> continuation);

    Object generateForeignTaxReliefDocument(TaxReliefDocumentType taxReliefDocumentType, Continuation<? super TaxReliefResponse> continuation);

    Object getAccount(String str, Continuation<? super Account> continuation);

    Object getActivePortfolioApplications(List<String> list, List<String> list2, Continuation<? super List<PortfolioApplication>> continuation);

    Object getAllowanceISA(Continuation<? super Allowance> continuation);

    Object getAllowanceJISA(String str, Continuation<? super Allowance> continuation);

    Object getAppointments(Continuation<? super Appointments> continuation);

    Object getAppointmentsAvailability(long j, String str, Continuation<? super Map<String, ? extends Object>> continuation);

    Object getAppointmentsCategories(String str, Continuation<? super AppointmentCategories> continuation);

    Object getBankAccount(String str, Continuation<? super BankAccount> continuation);

    Object getBankAccounts(Continuation<? super PaginateResponse<BankAccount>> continuation);

    Object getBenchmarkHistoricalPerformance(String str, BenchmarkPerformanceHistory.TimeFrameSize timeFrameSize, Continuation<? super BenchmarkPerformanceHistory> continuation);

    Object getBenchmarks(List<? extends Product> list, Benchmark.Currency currency, Continuation<? super List<Benchmark>> continuation);

    Object getCorporateAction(String str, String str2, Continuation<? super CorporateAction> continuation);

    Object getCorporateActions(String str, Integer num, Integer num2, String str2, String str3, Continuation<? super PaginateResponse<CorporateAction>> continuation);

    Object getCurrentExchangeStatus(String str, Continuation<? super ExchangeStatus> continuation);

    Object getCustomerPackages(Continuation<? super CustomerPackages> continuation);

    Object getCustomerSegment(Continuation<? super CustomerSegment> continuation);

    Object getDocument(String str, Continuation<? super ResponseBody> continuation);

    Object getDocuments(List<String> list, Continuation<? super List<Documents.Document>> continuation);

    Object getEstimateFees(EstimateFeesRequest estimateFeesRequest, Continuation<? super EstimateFees> continuation);

    Object getFindCheckAndTransferConversationMessages(String str, Continuation<? super PaginateResponse<PensionConversationMessage>> continuation);

    Object getFindCheckAndTransferConversations(Continuation<? super PaginateResponse<PensionConversation>> continuation);

    Object getFindCheckAndTransferRequests(String str, Continuation<? super PaginateResponse<FindCheckTransferResponse>> continuation);

    Object getForeignTaxReliefDocument(TaxReliefDocumentType taxReliefDocumentType, Continuation<? super TaxReliefResponse> continuation);

    Object getFxRate(String str, String str2, Continuation<? super FxRateResponse> continuation);

    Object getHistoricalMarketValueSeries(Continuation<? super Series> continuation);

    Object getHistoricalNetContributionSeries(Continuation<? super Series> continuation);

    Object getInstrumentDetails(String str, Continuation<? super DetailedInstrument> continuation);

    Object getInstrumentTickSize(String str, Continuation<? super List<TickSizeResponse>> continuation);

    Object getInvestmentOrders(boolean z, String str, Continuation<? super InvestmentOrders> continuation);

    Object getLifeInsurance(String str, Continuation<? super LifeInsuranceResponse> continuation);

    Object getLifeInsuranceLegalRequirements(Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation);

    Object getManagementFees(Continuation<? super List<ManagementFees>> continuation);

    Object getModelPortfolio(String str, String str2, Continuation<? super ModelPortfolio> continuation);

    Object getModelPortfolioComponents(String str, String str2, Continuation<? super ModelPortfolioComponents> continuation);

    Object getPaymentOrders(Integer num, Integer num2, String str, String[] strArr, String[] strArr2, String[] strArr3, Continuation<? super PaginateResponse<PaymentOrder>> continuation);

    Object getPayments(Continuation<? super List<Payment>> continuation);

    Object getPortfolioApplication(String str, Continuation<? super PortfolioApplication> continuation);

    Object getPortfolioBreakdown(Collection<String> collection, List<String> list, Continuation<? super PortfolioBreakdown> continuation);

    Object getPortfolioDetail(String str, Continuation<? super Portfolio> continuation);

    Object getPortfolioDisinvestmentRequests(String str, PortfolioDisinvestmentRequest.Status status, Continuation<? super List<PortfolioDisinvestmentRequest>> continuation);

    Object getPortfolioHistoricalAnnualizedPerformances(String str, String str2, List<String> list, Continuation<? super List<HistoricalAnnualizedPerformance>> continuation);

    Object getPortfolioHistoricalMarketValueSeries(String str, Continuation<? super Series> continuation);

    Object getPortfolioHistoricalNetContributionSeries(String str, Continuation<? super Series> continuation);

    Object getPortfolioHistoricalPerformanceSeries(String str, String str2, String str3, String str4, Continuation<? super Series> continuation);

    Object getPortfolioHistoricalPerformanceTimeFramedSeries(String str, String str2, String str3, String str4, List<? extends TimeFramedSeries.Exclusion> list, Continuation<? super TimeFramedSeries> continuation);

    Object getPortfolioHoldings(String str, String str2, String str3, Continuation<? super Holdings> continuation);

    Object getPortfolioMarketValueBreakdown(String str, String str2, String str3, Continuation<? super PortfolioMarketValueBreakdown> continuation);

    Object getPortfolioPerformances(String str, List<String> list, List<String> list2, Continuation<? super PortfolioPerformances> continuation);

    Object getPortfolioPromotionInterests(String str, Continuation<? super PortfolioPromotionInterests> continuation);

    Object getPortfolioReport(String str, Continuation<? super PortfolioReportResponse> continuation);

    Object getProducts(Continuation<? super Products> continuation);

    Object getProjectedValues(String str, int i, Number number, Number number2, String str2, Continuation<? super ModelPortfolio.ExpectedPerformances> continuation);

    Object getPromoFreeFees(String str, Continuation<? super PromoFreeFees> continuation);

    Object getPromotions(Continuation<? super PromotionsResponse> continuation);

    Object getPromotionsReferralCodes(Continuation<? super ReferralCodesResponse> continuation);

    Object getProviders(String str, Integer num, Integer num2, String str2, Continuation<? super PaginateResponse<Provider>> continuation);

    Object getRecurringPayments(Continuation<? super List<RecurringPayment>> continuation);

    Object getRecurringTradingOrders(String str, String str2, String str3, Integer num, Integer num2, Continuation<? super PaginateResponse<TradingRecurringOrder>> continuation);

    Object getRecurringTradingOrdersSummary(String str, Continuation<? super TradingRecurringOrdersSummary> continuation);

    Object getSeriesOfHistoryMarketPrice(String str, Long l, Long l2, String str2, Continuation<? super HistoryMarketPrice> continuation);

    Object getSippTransfersIn(Continuation<? super List<SIPPTransferIn>> continuation);

    Object getSippTransfersInCurrentSession(Continuation<? super List<SIPPTransferIn>> continuation);

    Object getTaxReliefAgreements(String str, Continuation<? super TaxReliefAgreementResponse> continuation);

    Object getTradingCancellationRequest(String str, String str2, Continuation<? super List<TradingOrderCancelStatus>> continuation);

    Object getTradingCollections(String str, List<String> list, Continuation<? super TradingCollectionsResponse> continuation);

    Object getTradingOrder(List<String> list, List<String> list2, List<String> list3, TradingSide tradingSide, Integer num, Integer num2, Continuation<? super PaginateResponse<TradingOrder>> continuation);

    Object getTradingOrderById(String str, Continuation<? super TradingOrder> continuation);

    Object getTradingOrderInstrument(String str, String str2, Integer num, Integer num2, String str3, List<String> list, Continuation<? super PaginateResponse<Instrument>> continuation);

    Object getTradingOrderInstrumentDiscover(String str, String str2, Integer num, Integer num2, List<String> list, Continuation<? super PaginateResponse<Instrument>> continuation);

    Object getTransferIsaList(Continuation<? super TransferIsaListResponse> continuation);

    Object getUser(Continuation<? super User> continuation);

    Object getUserCitizenships(Continuation<? super CitizenshipResponse> continuation);

    Object getUserConsultant(Continuation<? super Consultant> continuation);

    Object getUserContacts(Continuation<? super Contacts> continuation);

    Object getUserCustomerPackage(Continuation<? super CustomerPackage> continuation);

    Object getUserFinancialSummary(Continuation<? super FinancialSummary> continuation);

    Object getUserIdentificationDocuments(List<? extends IdentificationDocument.Status> list, List<? extends IdentificationDocument.Type> list2, IdentificationDocument.RequestType requestType, Continuation<? super IdentificationDocumentsResponse> continuation);

    Object getUserInvestorProfile(Continuation<? super InvestorProfile> continuation);

    String getUserJWT();

    Object getUserLegacyId(Continuation<? super String> continuation);

    Object getUserLoginDetails(Continuation<? super LoginDetails> continuation);

    Object getUserPersonalDetails(Continuation<? super PersonalDetails> continuation);

    Object getUserPlatform(Continuation<? super String> continuation);

    Object getUserRequiredActions(Continuation<? super RequiredActionResponse> continuation);

    Object getUserSignature(Continuation<? super UserSignature> continuation);

    Object getUserTaxResidence(Continuation<? super TaxResidenceResponse> continuation);

    Object getUserTermsAndConditionsStatus(Continuation<? super TermsAndConditionsStatus> continuation);

    Object getWithdrawalList(Continuation<? super List<Withdraw>> continuation);

    Object getWizardFlows(Activity activity, Wizard.Type type, Map<String, String> map, Continuation<? super Wizard> continuation);

    Object invoices(Continuation<? super List<Invoice>> continuation);

    Object invoicesDiscrepancies(Continuation<? super List<InvoiceDiscrepancy>> continuation);

    boolean isLoggedIn();

    Object patchLifeInsurance(String str, PatchLifeInsuranceRequest patchLifeInsuranceRequest, Continuation<? super LifeInsuranceResponse> continuation);

    Object patchPortfolioApplications(String str, Product product, String str2, Boolean bool, Boolean bool2, Continuation<? super PortfolioApplication> continuation);

    Object patchRecurringTradingOrders(String str, TradingRecurringOrderUpdateRequest tradingRecurringOrderUpdateRequest, Continuation<? super TradingRecurringOrder> continuation);

    Object portfolioSuggestionRules(String str, Continuation<? super Map<String, ? extends Object>> continuation);

    Object postAcceptLifeInsuranceProposal(String str, Continuation<? super LifeInsuranceResponse> continuation);

    Object postFillLifeInsurance(String str, Continuation<? super LifeInsuranceResponse> continuation);

    Object postFindCheckAndTransferConversationMarkAsRead(String str, Continuation<? super PensionConversation> continuation);

    Object postFindCheckAndTransferConversationMessage(String str, NewPensionConversationMessage newPensionConversationMessage, Continuation<? super PensionConversationMessage> continuation);

    Object postFindCheckAndTransferRequest(FindCheckTransferRequest findCheckTransferRequest, Continuation<? super FindCheckTransferResponse> continuation);

    Object postPortfolioApplications(PortfolioApplicationRequest portfolioApplicationRequest, Continuation<? super PortfolioApplication> continuation);

    Object postPromotionsApplyCode(String str, Continuation<? super ApplyPromoResponse> continuation);

    Object postPromotionsVerifyCode(String str, String str2, String str3, Continuation<? super VerifyCodeResponse> continuation);

    Object postRecommendationExAnteCostsAndCharges(String str, List<Integer> list, List<String> list2, Continuation<? super PortfolioRecommendationsCostsAndCharges> continuation);

    Object postRecommendationExAnteSuitabilityReportAccept(String str, String str2, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation);

    Object postRecommendationExAnteSuitabilityReportGenerate(String str, PortfolioRecommendationsExAnteSuitabilityReportGenerateRequest portfolioRecommendationsExAnteSuitabilityReportGenerateRequest, Continuation<? super PortfolioRecommendationsExAnteSuitabilityReport> continuation);

    Object postRecurringTradingOrders(TradingRecurringOrderRequest tradingRecurringOrderRequest, Continuation<? super TradingRecurringOrder> continuation);

    Object postSignLifeInsuranceApplication(String str, Continuation<? super LifeInsuranceResponse> continuation);

    Object postTransferIsa(TransferIsaRequest transferIsaRequest, Continuation<? super TransferIsaResponse> continuation);

    Object postUserSignature(UserSignature userSignature, Continuation<? super Unit> continuation);

    Object postUserSignatureAddPermissions(UserSignaturePermissions userSignaturePermissions, Continuation<? super Unit> continuation);

    Object putUserContacts(Contacts contacts, Continuation<? super Contacts> continuation);

    Object signBrokerageMandate(SignBrokerageMandateRequest signBrokerageMandateRequest, Continuation<? super Unit> continuation);

    Object submitForeignTaxReliefDocument(String str, Continuation<? super TaxReliefResponse> continuation);

    Object submitSippTransfersIn(Continuation<? super List<SIPPTransferIn>> continuation);

    Object updateLifeInsuranceLegalRequirements(UpdateLifeInsuranceLegalRequirementsRequest updateLifeInsuranceLegalRequirementsRequest, Continuation<? super LifeInsuranceLegalRequirementsResponse> continuation);

    Object updatePortfolio(String str, Map<String, String> map, Continuation<? super Unit> continuation);

    Object updateRecurringTradingOrderDayOfMonth(TradingRecurringOrderDayOfMonthRequest tradingRecurringOrderDayOfMonthRequest, Continuation<? super Unit> continuation);

    Object verifyRecommendationSustainability(String str, Continuation<? super PortfolioRecommendationsSustainability> continuation);
}

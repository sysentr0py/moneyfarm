package com.moneyfarm.data.datasource;

import androidx.autofill.HintConstants;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.IterableKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.data.mappers.product.ProductMapper;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.cache.CachePolicy;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkEntity;
import com.moneyfarm.domain.entities.portfolio.BenchmarkPerformanceHistoryEntity;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolio.Currency;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioMarketValueBreakdownEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioReportEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.series.PerformanceSeriesPerformanceType;
import com.moneyfarm.domain.entities.series.PerformanceSeriesType;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.domain.entities.series.TimeFramedSeriesEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.DocumentEntity;
import com.moneyfarm.domain.entities.user.DocumentEntityType;
import com.moneyfarm.domain.entities.user.IdentificationDocumentEntity;
import com.moneyfarm.domain.entities.user.PersonalDetailsStatusEntity;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.TermsAndConditionsStatusEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AccountRepository;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.domain.repository.ProductsRepository;
import com.moneyfarm.domain.repository.UserRepository;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: UserDataSourceImpl.kt */
@Metadata(d1 = {"\u0000¼\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u001f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00110 H\u0096@¢\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$0 H\u0096@¢\u0006\u0002\u0010\"J \u0010%\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0 H\u0096@¢\u0006\u0002\u0010\"J\"\u0010(\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020)0 2\u0006\u0010*\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010\"J0\u0010.\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0&0 2\u000e\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0096@¢\u0006\u0002\u00103JJ\u00104\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u0002050&0 2\u000e\u00106\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010&2\u000e\u00108\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010&2\b\u0010:\u001a\u0004\u0018\u00010;H\u0096@¢\u0006\u0002\u0010<J\u001a\u0010=\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020>0 H\u0096@¢\u0006\u0002\u0010\"J\u001a\u0010?\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020@0 H\u0096@¢\u0006\u0002\u0010\"J\u001a\u0010A\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190 H\u0096@¢\u0006\u0002\u0010\"J\n\u0010B\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010C\u001a\u00020\u000fH\u0016J\"\u0010U\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020F0 2\u0006\u0010V\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J \u0010W\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0&0 H\u0096@¢\u0006\u0002\u0010\"J,\u0010X\u001a \u0012\u0004\u0012\u00020!\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020F0 0&0 H\u0096@¢\u0006\u0002\u0010\"J\u0014\u0010Y\u001a\b\u0012\u0004\u0012\u00020F0ZH\u0096@¢\u0006\u0002\u0010\"J\u0010\u0010[\u001a\u00020\u000f2\u0006\u0010V\u001a\u00020$H\u0016J\b\u0010\\\u001a\u00020\u000fH\u0016J\u001a\u0010]\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020K0 H\u0096@¢\u0006\u0002\u0010\"J\b\u0010^\u001a\u00020\u000fH\u0016J\u001a\u0010_\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020K0 H\u0096@¢\u0006\u0002\u0010\"J\b\u0010`\u001a\u00020\u000fH\u0016J\u001e\u0010\u009a\u0001\u001a\u00020$2\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$H\u0007J:\u0010\u009e\u0001\u001a\u00020$2\b\u0010\u009f\u0001\u001a\u00030\u009c\u00012\b\u0010\u009b\u0001\u001a\u00030 \u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\u0010\u0010¡\u0001\u001a\u000b\u0012\u0005\u0012\u00030¢\u0001\u0018\u00010&H\u0007J(\u0010£\u0001\u001a\u00020$2\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020x0&2\u000e\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010&H\u0007J\u001f\u0010§\u0001\u001a\u00020$2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\t\u0010¨\u0001\u001a\u0004\u0018\u00010$H\u0007J#\u0010©\u0001\u001a\u00020$2\u000e\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010&2\b\u0010«\u0001\u001a\u00030¬\u0001H\u0007J\u001c\u0010\u00ad\u0001\u001a\u00020$2\u0007\u0010®\u0001\u001a\u00020$2\b\u0010¯\u0001\u001a\u00030°\u0001H\u0007J$\u0010±\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020b0 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J)\u0010³\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0&0 2\u0006\u0010V\u001a\u00020$H\u0082@¢\u0006\u0002\u0010+J@\u0010³\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0&0 2\u0006\u0010V\u001a\u00020$2\u0014\u0010´\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020$0µ\u0001\"\u00020$H\u0096@¢\u0006\u0003\u0010¶\u0001J,\u0010³\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0&0 2\b\u0010·\u0001\u001a\u00030¸\u0001H\u0082@¢\u0006\u0003\u0010¹\u0001JD\u0010³\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0&0 2\b\u0010·\u0001\u001a\u00030¸\u00012\u0016\u0010º\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030¸\u00010µ\u0001\"\u00030¸\u0001H\u0096@¢\u0006\u0003\u0010»\u0001J!\u0010³\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0&0 H\u0096@¢\u0006\u0002\u0010\"J.\u0010¼\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020)0 2\u0007\u0010²\u0001\u001a\u00020$2\u0007\u0010½\u0001\u001a\u00020$H\u0096@¢\u0006\u0003\u0010¾\u0001J$\u0010¿\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020)0 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J=\u0010À\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0&0 2\u0007\u0010²\u0001\u001a\u00020$2\u0006\u00106\u001a\u00020f2\b\u0010Á\u0001\u001a\u00030Â\u0001H\u0096@¢\u0006\u0003\u0010Ã\u0001J/\u0010Ä\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020g0 2\u0007\u0010²\u0001\u001a\u00020$2\b\u0010Å\u0001\u001a\u00030Æ\u0001H\u0096@¢\u0006\u0003\u0010Ç\u0001J.\u0010È\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020g0 2\u0007\u0010²\u0001\u001a\u00020$2\u0007\u0010É\u0001\u001a\u00020$H\u0096@¢\u0006\u0003\u0010¾\u0001JK\u0010Ê\u0001\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010&0 2\u0007\u0010²\u0001\u001a\u00020$2\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020x0&2\u000e\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010&H\u0096@¢\u0006\u0003\u0010Ë\u0001J$\u0010Ì\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020K0 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J$\u0010Í\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020K0 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+JE\u0010Î\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020K0 2\u0007\u0010²\u0001\u001a\u00020$2\b\u0010\u009f\u0001\u001a\u00030\u009c\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\t\u0010¨\u0001\u001a\u0004\u0018\u00010$H\u0096@¢\u0006\u0003\u0010Ï\u0001JV\u0010Ð\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020t0 2\u0007\u0010²\u0001\u001a\u00020$2\b\u0010\u009f\u0001\u001a\u00030\u009c\u00012\b\u0010\u009b\u0001\u001a\u00030 \u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\u0010\u0010¡\u0001\u001a\u000b\u0012\u0005\u0012\u00030¢\u0001\u0018\u00010&H\u0096@¢\u0006\u0003\u0010Ñ\u0001JD\u0010Ò\u0001\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0&0 2\u0007\u0010²\u0001\u001a\u00020$2\u0007\u0010\u009f\u0001\u001a\u00020x2\u000e\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030Ó\u00010&H\u0096@¢\u0006\u0003\u0010Ô\u0001J;\u0010Õ\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020~0 2\u0007\u0010²\u0001\u001a\u00020$2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\t\u0010¨\u0001\u001a\u0004\u0018\u00010$H\u0096@¢\u0006\u0003\u0010Ö\u0001J%\u0010×\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u0082\u00010 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+JA\u0010Ø\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030Ù\u00010 2\u0010\u0010²\u0001\u001a\u000b\u0012\u0004\u0012\u00020$\u0018\u00010Ú\u00012\u0010\u0010Û\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ü\u0001\u0018\u00010&H\u0096@¢\u0006\u0003\u0010Ý\u0001J3\u0010Þ\u0001\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008b\u00010&0 2\u000e\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010&H\u0096@¢\u0006\u0003\u0010ß\u0001J%\u0010à\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u008b\u00010 2\u0007\u0010á\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+Ji\u0010â\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u008b\u00010 2\u0007\u0010ã\u0001\u001a\u00020$2\b\u0010ä\u0001\u001a\u00030\u008a\u00012\t\u0010å\u0001\u001a\u0004\u0018\u00010-2\t\u0010æ\u0001\u001a\u0004\u0018\u00010-2\t\u0010ç\u0001\u001a\u0004\u0018\u00010$2\n\u0010è\u0001\u001a\u0005\u0018\u00010é\u00012\n\u0010ê\u0001\u001a\u0005\u0018\u00010ë\u0001H\u0096@¢\u0006\u0003\u0010ì\u0001JS\u0010í\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u008b\u00010 2\u0007\u0010á\u0001\u001a\u00020$2\n\u0010ä\u0001\u001a\u0005\u0018\u00010\u008a\u00012\t\u0010ã\u0001\u001a\u0004\u0018\u00010$2\t\u0010å\u0001\u001a\u0004\u0018\u00010-2\t\u0010æ\u0001\u001a\u0004\u0018\u00010-H\u0096@¢\u0006\u0003\u0010î\u0001J$\u0010ï\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020)0 2\u0007\u0010á\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J=\u0010ð\u0001\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0091\u00010&0 2\u000e\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010&2\b\u0010«\u0001\u001a\u00030¬\u0001H\u0096@¢\u0006\u0003\u0010ñ\u0001J0\u0010ò\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u0096\u00010 2\u0007\u0010®\u0001\u001a\u00020$2\b\u0010¯\u0001\u001a\u00030°\u0001H\u0096@¢\u0006\u0003\u0010ó\u0001JA\u0010ô\u0001\u001a\u0015\u0012\u0004\u0012\u00020!\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030õ\u00010&0 2\u0007\u0010²\u0001\u001a\u00020$2\b\u0010ö\u0001\u001a\u00030÷\u00012\t\u0010ç\u0001\u001a\u0004\u0018\u00010$H\u0096@¢\u0006\u0003\u0010ø\u0001J$\u0010ù\u0001\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020)0 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J%\u0010ú\u0001\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030û\u00010 2\u0007\u0010²\u0001\u001a\u00020$H\u0096@¢\u0006\u0002\u0010+J\u0014\u0010ü\u0001\u001a\u0004\u0018\u00010b2\u0007\u0010²\u0001\u001a\u00020$H\u0016J:\u0010ý\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0086\u0001\u0018\u00010&2\u0007\u0010²\u0001\u001a\u00020$2\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020x0&2\u000e\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010&H\u0016J\u0014\u0010þ\u0001\u001a\u0004\u0018\u00010K2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\u0014\u0010ÿ\u0001\u001a\u0004\u0018\u00010K2\u0007\u0010²\u0001\u001a\u00020$H\u0016J)\u0010\u0080\u0002\u001a\u0004\u0018\u00010K2\u0007\u0010²\u0001\u001a\u00020$2\b\u0010\u009f\u0001\u001a\u00030\u009c\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$H\u0016JE\u0010\u0081\u0002\u001a\u0004\u0018\u00010t2\u0007\u0010²\u0001\u001a\u00020$2\b\u0010\u009f\u0001\u001a\u00030\u009c\u00012\b\u0010\u009b\u0001\u001a\u00030 \u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\u0010\u0010¡\u0001\u001a\u000b\u0012\u0005\u0012\u00030¢\u0001\u0018\u00010&H\u0016J1\u0010\u0082\u0002\u001a\b\u0012\u0004\u0012\u00020z0&2\u0007\u0010²\u0001\u001a\u00020$2\u0007\u0010\u009f\u0001\u001a\u00020x2\u000e\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030Ó\u00010&H\u0016J*\u0010\u0083\u0002\u001a\u0004\u0018\u00010~2\u0007\u0010²\u0001\u001a\u00020$2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010$2\t\u0010¨\u0001\u001a\u0004\u0018\u00010$H\u0016J\u0015\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0082\u00012\u0007\u0010²\u0001\u001a\u00020$H\u0016J\"\u0010\u0085\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u008b\u0001\u0018\u00010&2\u000e\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010&H\u0016J,\u0010\u0086\u0002\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u00010&2\u000e\u0010ª\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010&2\b\u0010«\u0001\u001a\u00030¬\u0001H\u0016J\u001f\u0010\u0087\u0002\u001a\u0005\u0018\u00010\u0096\u00012\u0007\u0010®\u0001\u001a\u00020$2\b\u0010¯\u0001\u001a\u00030°\u0001H\u0016J\u0012\u0010\u0088\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\t\u0010\u0089\u0002\u001a\u00020\u000fH\u0016J\u001b\u0010\u008a\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$2\u0007\u0010É\u0001\u001a\u00020$H\u0016J\t\u0010\u008b\u0002\u001a\u00020\u000fH\u0016J\u0012\u0010\u008c\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\t\u0010\u008c\u0002\u001a\u00020\u000fH\u0016J\u0012\u0010\u008d\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\t\u0010\u008d\u0002\u001a\u00020\u000fH\u0016J\u0012\u0010\u008e\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\t\u0010\u008e\u0002\u001a\u00020\u000fH\u0016J\u0012\u0010\u008f\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\t\u0010\u008f\u0002\u001a\u00020\u000fH\u0016J\u0012\u0010\u0090\u0002\u001a\u00020\u000f2\u0007\u0010²\u0001\u001a\u00020$H\u0016J\t\u0010\u0090\u0002\u001a\u00020\u000fH\u0016J\t\u0010\u0091\u0002\u001a\u00020\u000fH\u0016J\t\u0010\u0092\u0002\u001a\u00020\u000fH\u0016J\t\u0010\u0093\u0002\u001a\u00020\u000fH\u0016J>\u0010\u009b\u0002\u001a\u00020-2\u0019\u0010\u009c\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020F0 0&2\b\u0010ä\u0001\u001a\u00030\u009d\u00022\u000e\u0010\u009e\u0002\u001a\t\u0012\u0005\u0012\u00030\u008b\u00010&H\u0007J-\u0010\u009f\u0002\u001a\u000f\u0012\u0004\u0012\u00020!\u0012\u0005\u0012\u00030\u0095\u00020 2\u000e\u0010 \u0002\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010&H\u0096@¢\u0006\u0003\u0010ß\u0001J\t\u0010¡\u0002\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R&\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010D\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020F0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bG\u0010\u0013\u001a\u0004\bH\u0010IR&\u0010J\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bL\u0010\u0013\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR&\u0010Q\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bR\u0010\u0013\u001a\u0004\bS\u0010N\"\u0004\bT\u0010PR(\u0010a\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020b0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bc\u0010\u0013\u001a\u0004\bd\u0010IR:\u0010e\u001a \u0012\u0004\u0012\u00020$\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020f\u0012\n\u0012\b\u0012\u0004\u0012\u00020g0&0E0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bh\u0010\u0013\u001a\u0004\bi\u0010IR(\u0010j\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020K0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bk\u0010\u0013\u001a\u0004\bl\u0010IR(\u0010m\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020K0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bn\u0010\u0013\u001a\u0004\bo\u0010IR4\u0010p\u001a\u001a\u0012\u0004\u0012\u00020$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020K0E0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bq\u0010\u0013\u001a\u0004\br\u0010IR4\u0010s\u001a\u001a\u0012\u0004\u0012\u00020$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020t0E0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bu\u0010\u0013\u001a\u0004\bv\u0010IR:\u0010w\u001a \u0012\u0004\u0012\u00020$\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020x\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0y0E0E8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b{\u0010\u0013\u001a\u0004\b|\u0010IR5\u0010}\u001a\u001a\u0012\u0004\u0012\u00020$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020~0E0E8\u0006X\u0087\u0004¢\u0006\u000f\n\u0000\u0012\u0004\b\u007f\u0010\u0013\u001a\u0005\b\u0080\u0001\u0010IR,\u0010\u0081\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0005\u0012\u00030\u0082\u00010E8\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u0083\u0001\u0010\u0013\u001a\u0005\b\u0084\u0001\u0010IR>\u0010\u0085\u0001\u001a!\u0012\u0004\u0012\u00020$\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020$\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010&0E0E8\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u0087\u0001\u0010\u0013\u001a\u0005\b\u0088\u0001\u0010IR=\u0010\u0089\u0001\u001a\u0016\u0012\u0005\u0012\u00030\u008a\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008b\u00010&0E8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0000\u0012\u0005\b\u008c\u0001\u0010\u0013\u001a\u0005\b\u008d\u0001\u0010I\"\u0006\b\u008e\u0001\u0010\u008f\u0001R<\u0010\u0090\u0001\u001a\u0015\u0012\u0004\u0012\u00020$\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0091\u00010&0E8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0000\u0012\u0005\b\u0092\u0001\u0010\u0013\u001a\u0005\b\u0093\u0001\u0010I\"\u0006\b\u0094\u0001\u0010\u008f\u0001R6\u0010\u0095\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0005\u0012\u00030\u0096\u00010E8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0000\u0012\u0005\b\u0097\u0001\u0010\u0013\u001a\u0005\b\u0098\u0001\u0010I\"\u0006\b\u0099\u0001\u0010\u008f\u0001R-\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0095\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0019\n\u0000\u0012\u0005\b\u0096\u0002\u0010\u0013\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002\"\u0006\b\u0099\u0002\u0010\u009a\u0002¨\u0006¢\u0002"}, d2 = {"Lcom/moneyfarm/data/datasource/UserDataSourceImpl;", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "userRepository", "Lcom/moneyfarm/domain/repository/UserRepository;", "accountRepository", "Lcom/moneyfarm/domain/repository/AccountRepository;", "portfolioRepository", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "productsRepository", "Lcom/moneyfarm/domain/repository/ProductsRepository;", "productMapper", "Lcom/moneyfarm/data/mappers/product/ProductMapper;", "<init>", "(Lcom/moneyfarm/domain/repository/UserRepository;Lcom/moneyfarm/domain/repository/AccountRepository;Lcom/moneyfarm/domain/repository/PortfolioRepository;Lcom/moneyfarm/domain/repository/ProductsRepository;Lcom/moneyfarm/data/mappers/product/ProductMapper;)V", "clearAll", "", "cachedUserEntity", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "getCachedUserEntity$annotations", "()V", "getCachedUserEntity", "()Lcom/moneyfarm/domain/entities/user/UserEntity;", "setCachedUserEntity", "(Lcom/moneyfarm/domain/entities/user/UserEntity;)V", "cachedConsultant", "Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "getCachedConsultant$annotations", "getCachedConsultant", "()Lcom/moneyfarm/domain/entities/user/ConsultantEntity;", "setCachedConsultant", "(Lcom/moneyfarm/domain/entities/user/ConsultantEntity;)V", "getUser", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserJWT", "", "getRequiredActions", "", "Lcom/moneyfarm/domain/entities/user/RequiredActionEntity;", "setPhoneNumber", "Lcom/moneyfarm/domain/entities/Success;", HintConstants.AUTOFILL_HINT_PHONE_NUMBER, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isUserLoggedIn", "", "getDocuments", "Lcom/moneyfarm/domain/entities/user/DocumentEntity;", "types", "", "Lcom/moneyfarm/domain/entities/user/DocumentEntityType;", "(Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserIdentificationDocuments", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity;", "status", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Status;", "documentTypes", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$Type;", "requestType", "Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;", "(Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/user/IdentificationDocumentEntity$RequestType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPersonalDetailsUpdateStatus", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;", "getUserTermsAndConditionsStatus", "Lcom/moneyfarm/domain/entities/user/TermsAndConditionsStatusEntity;", "getUserConsultant", "cachedUser", "clearUser", "cachedAccountEntities", "", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "getCachedAccountEntities$annotations", "getCachedAccountEntities", "()Ljava/util/Map;", "cachedHistoricalMarketValueSeries", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "getCachedHistoricalMarketValueSeries$annotations", "getCachedHistoricalMarketValueSeries", "()Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "setCachedHistoricalMarketValueSeries", "(Lcom/moneyfarm/domain/entities/series/SeriesEntity;)V", "cachedHistoricalNetContributionSeries", "getCachedHistoricalNetContributionSeries$annotations", "getCachedHistoricalNetContributionSeries", "setCachedHistoricalNetContributionSeries", "getAccount", "accountId", "getAccounts", "getAccountsNotBlocking", "cachedAccounts", "", "clearAccount", "clearAccounts", "getHistoricalMarketValueSeries", "clearHistoricalMarketValueSeries", "getHistoricalNetContributionSeries", "clearHistoricalNetContributionSeries", "cachedPortfolioEntities", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "getCachedPortfolioEntities$annotations", "getCachedPortfolioEntities", "cachedDisinvestmentRequestEntities", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "getCachedDisinvestmentRequestEntities$annotations", "getCachedDisinvestmentRequestEntities", "cachedHistoricalMarketValueSeriesEntities", "getCachedHistoricalMarketValueSeriesEntities$annotations", "getCachedHistoricalMarketValueSeriesEntities", "cachedHistoricalNetContributionSeriesEntities", "getCachedHistoricalNetContributionSeriesEntities$annotations", "getCachedHistoricalNetContributionSeriesEntities", "cachedHistoricalPerformanceSeriesEntities", "getCachedHistoricalPerformanceSeriesEntities$annotations", "getCachedHistoricalPerformanceSeriesEntities", "cachedHistoricalPerformanceTimeFramedSeriesEntities", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity;", "getCachedHistoricalPerformanceTimeFramedSeriesEntities$annotations", "getCachedHistoricalPerformanceTimeFramedSeriesEntities", "cachedHistoricalAnnualizedPerformancesEntities", "Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;", "", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;", "getCachedHistoricalAnnualizedPerformancesEntities$annotations", "getCachedHistoricalAnnualizedPerformancesEntities", "cachedPortfolioMarketValueBreakdownEntities", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioMarketValueBreakdownEntity;", "getCachedPortfolioMarketValueBreakdownEntities$annotations", "getCachedPortfolioMarketValueBreakdownEntities", "cachedPortfolioPromotionInterestsEntities", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "getCachedPortfolioPromotionInterestsEntities$annotations", "getCachedPortfolioPromotionInterestsEntities", "cachedPerformancesEntities", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;", "getCachedPerformancesEntities$annotations", "getCachedPerformancesEntities", "cachedPortfolioApplicationEntities", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "getCachedPortfolioApplicationEntities$annotations", "getCachedPortfolioApplicationEntities", "setCachedPortfolioApplicationEntities", "(Ljava/util/Map;)V", "cachedBenchmarkEntities", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkEntity;", "getCachedBenchmarkEntities$annotations", "getCachedBenchmarkEntities", "setCachedBenchmarkEntities", "cachedBenchmarkPerformanceHistoryEntities", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity;", "getCachedBenchmarkPerformanceHistoryEntities$annotations", "getCachedBenchmarkPerformanceHistoryEntities", "setCachedBenchmarkPerformanceHistoryEntities", "getPerformanceSeriesTypedKey", "performanceType", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;", "from", "getPerformanceTimeFramedSeriesTypedKey", "type", "Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;", "exclusions", "Lcom/moneyfarm/domain/entities/series/TimeFramedSeriesEntity$Exclusion;", "getPerformancesTypedKey", "performanceTypes", "periods", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity$Period;", "getPortfolioMarketValueBreakdownTypedKey", TypedValues.TransitionType.S_TO, "getBenchmarkTypedKey", ECommerceParamNames.PRODUCTS, "currency", "Lcom/moneyfarm/domain/entities/portfolio/Currency;", "getBenchmarkHistoricalPerformanceTypedKey", "code", "timeFrameSize", "Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;", "getPortfolioDetail", "portfolioId", "getPortfolios", "accountIds", "", "(Ljava/lang/String;[Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "investmentTypes", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;[Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renamePortfolio", "newName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolio", "getDisinvestmentRequests", "cachePolicy", "Lcom/moneyfarm/domain/cache/CachePolicy;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity$Status;Lcom/moneyfarm/domain/cache/CachePolicy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDisinvestmentRequests", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "(Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelDisinvestmentRequest", "disinvestmentId", "getPortfolioPerformances", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalMarketValueSeries", "getPortfolioHistoricalNetContributionSeries", "getPortfolioHistoricalPerformanceSeries", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalPerformanceTimeFramedSeries", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesType;Lcom/moneyfarm/domain/entities/series/PerformanceSeriesPerformanceType;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHistoricalAnnualizedPerformances", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity$Period;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PerformanceTypeEntity;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioMarketValueBreakdown", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioPromotionInterests", "getPortfolioBreakdown", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;", "", "criteria", "Lcom/moneyfarm/domain/entities/portfolio/Criteria;", "(Ljava/util/Collection;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActivePortfolioApplications", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioApplication", "applicationId", "postPortfolioApplications", "portfolioName", "product", ProductIntroRoute.ProductIntroName.IS_TRANSFER, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "initialOrderType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "initialTargetType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$TargetType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "patchPortfolioApplications", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/ProductEntity;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closePortfolioApplications", "getBenchmarks", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/Currency;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBenchmarkHistoricalPerformance", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/BenchmarkPerformanceHistoryEntity$TimeFrameSize;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPortfolioHoldings", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "strategy", "Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/HoldingCurrencyStrategyEntity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPortfolioReport", "getPortfolioReport", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity;", "cachedPortfolioDetail", "cachedPortfolioPerformances", "cachedPortfolioHistoricalMarketValueSeries", "cachedPortfolioHistoricalNetContributionSeries", "cachedPortfolioHistoricalPerformanceSeries", "cachedPortfolioHistoricalPerformanceTimeFramedSeries", "cachedHistoricalAnnualizedPerformances", "cachedPortfolioMarketValueBreakdown", "cachedPortfolioPromotionInterests", "cachedPortfolioApplications", "cachedBenchmarks", "cachedBenchmarkHistoricalPerformance", "clearPortfolio", "clearPortfolios", "clearDisinvestmentRequest", "clearDisinvestmentRequests", "clearHistoricalSeries", "clearHistoricalAnnualizedPerformances", "clearPortfolioMarketValueBreakdown", "clearPortfolioPromotionInterests", "clearPortfolioPerformances", "clearPortfolioApplications", "clearBenchmarks", "clearBenchmarkHistoricalPerformances", "cachedProductsEntity", "Lcom/moneyfarm/domain/entities/products/ProductsEntity;", "getCachedProductsEntity$annotations", "getCachedProductsEntity", "()Lcom/moneyfarm/domain/entities/products/ProductsEntity;", "setCachedProductsEntity", "(Lcom/moneyfarm/domain/entities/products/ProductsEntity;)V", "canCreateAdditionalApplications", "accountResponses", "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "applications", "getAvailableProducts", "portfolioApplicationsEnabledProducts", "clearProducts", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class UserDataSourceImpl implements UserDataSource {
    private final AccountRepository accountRepository;
    private final Map<String, AccountEntity> cachedAccountEntities;
    private Map<String, List<BenchmarkEntity>> cachedBenchmarkEntities;
    private Map<String, BenchmarkPerformanceHistoryEntity> cachedBenchmarkPerformanceHistoryEntities;
    private ConsultantEntity cachedConsultant;
    private final Map<String, Map<PortfolioDisinvestmentRequestEntity.Status, List<PortfolioDisinvestmentRequestEntity>>> cachedDisinvestmentRequestEntities;
    private final Map<String, Map<PerformanceTypeEntity, List<HistoricalAnnualizedPerformanceEntity>>> cachedHistoricalAnnualizedPerformancesEntities;
    private SeriesEntity cachedHistoricalMarketValueSeries;
    private final Map<String, SeriesEntity> cachedHistoricalMarketValueSeriesEntities;
    private SeriesEntity cachedHistoricalNetContributionSeries;
    private final Map<String, SeriesEntity> cachedHistoricalNetContributionSeriesEntities;
    private final Map<String, Map<String, SeriesEntity>> cachedHistoricalPerformanceSeriesEntities;
    private final Map<String, Map<String, TimeFramedSeriesEntity>> cachedHistoricalPerformanceTimeFramedSeriesEntities;
    private final Map<String, Map<String, List<PortfolioPerformanceEntity>>> cachedPerformancesEntities;
    private Map<ProductEntity, List<PortfolioApplicationEntity>> cachedPortfolioApplicationEntities;
    private final Map<String, PortfolioDefinition> cachedPortfolioEntities;
    private final Map<String, Map<String, PortfolioMarketValueBreakdownEntity>> cachedPortfolioMarketValueBreakdownEntities;
    private final Map<String, PortfolioPromotionInterestsEntity> cachedPortfolioPromotionInterestsEntities;
    private ProductsEntity cachedProductsEntity;
    private UserEntity cachedUserEntity;
    private final PortfolioRepository portfolioRepository;
    private final ProductMapper productMapper;
    private final ProductsRepository productsRepository;
    private final UserRepository userRepository;

    /* compiled from: UserDataSourceImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void getCachedAccountEntities$annotations() {
    }

    public static /* synthetic */ void getCachedBenchmarkEntities$annotations() {
    }

    public static /* synthetic */ void getCachedBenchmarkPerformanceHistoryEntities$annotations() {
    }

    public static /* synthetic */ void getCachedConsultant$annotations() {
    }

    public static /* synthetic */ void getCachedDisinvestmentRequestEntities$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalAnnualizedPerformancesEntities$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalMarketValueSeries$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalMarketValueSeriesEntities$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalNetContributionSeries$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalNetContributionSeriesEntities$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalPerformanceSeriesEntities$annotations() {
    }

    public static /* synthetic */ void getCachedHistoricalPerformanceTimeFramedSeriesEntities$annotations() {
    }

    public static /* synthetic */ void getCachedPerformancesEntities$annotations() {
    }

    public static /* synthetic */ void getCachedPortfolioApplicationEntities$annotations() {
    }

    public static /* synthetic */ void getCachedPortfolioEntities$annotations() {
    }

    public static /* synthetic */ void getCachedPortfolioMarketValueBreakdownEntities$annotations() {
    }

    public static /* synthetic */ void getCachedPortfolioPromotionInterestsEntities$annotations() {
    }

    public static /* synthetic */ void getCachedProductsEntity$annotations() {
    }

    public static /* synthetic */ void getCachedUserEntity$annotations() {
    }

    public UserDataSourceImpl(UserRepository userRepository, AccountRepository accountRepository, PortfolioRepository portfolioRepository, ProductsRepository productsRepository, ProductMapper productMapper) {
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        Intrinsics.checkNotNullParameter(accountRepository, "accountRepository");
        Intrinsics.checkNotNullParameter(portfolioRepository, "portfolioRepository");
        Intrinsics.checkNotNullParameter(productsRepository, "productsRepository");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.portfolioRepository = portfolioRepository;
        this.productsRepository = productsRepository;
        this.productMapper = productMapper;
        this.cachedAccountEntities = new LinkedHashMap();
        this.cachedPortfolioEntities = new LinkedHashMap();
        this.cachedDisinvestmentRequestEntities = new LinkedHashMap();
        this.cachedHistoricalMarketValueSeriesEntities = new LinkedHashMap();
        this.cachedHistoricalNetContributionSeriesEntities = new LinkedHashMap();
        this.cachedHistoricalPerformanceSeriesEntities = new LinkedHashMap();
        this.cachedHistoricalPerformanceTimeFramedSeriesEntities = new LinkedHashMap();
        this.cachedHistoricalAnnualizedPerformancesEntities = new LinkedHashMap();
        this.cachedPortfolioMarketValueBreakdownEntities = new LinkedHashMap();
        this.cachedPortfolioPromotionInterestsEntities = new LinkedHashMap();
        this.cachedPerformancesEntities = new LinkedHashMap();
        this.cachedPortfolioApplicationEntities = new LinkedHashMap();
        this.cachedBenchmarkEntities = new LinkedHashMap();
        this.cachedBenchmarkPerformanceHistoryEntities = new LinkedHashMap();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearAll() {
        clearUser();
        clearAccounts();
        clearHistoricalMarketValueSeries();
        clearHistoricalNetContributionSeries();
        clearPortfolios();
        clearDisinvestmentRequests();
        clearHistoricalSeries();
        clearPortfolioMarketValueBreakdown();
        clearPortfolioPromotionInterests();
        clearPortfolioPerformances();
        clearProducts();
        clearPortfolioApplications();
        clearBenchmarks();
        clearBenchmarkHistoricalPerformances();
    }

    public final UserEntity getCachedUserEntity() {
        return this.cachedUserEntity;
    }

    public final void setCachedUserEntity(UserEntity userEntity) {
        this.cachedUserEntity = userEntity;
    }

    public final ConsultantEntity getCachedConsultant() {
        return this.cachedConsultant;
    }

    public final void setCachedConsultant(ConsultantEntity consultantEntity) {
        this.cachedConsultant = consultantEntity;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getUser(Continuation<? super Either<? extends MfErrorEntity, UserEntity>> continuation) {
        UserDataSourceImpl$getUser$1 userDataSourceImpl$getUser$1;
        int i;
        UserEntity userEntity;
        if (continuation instanceof UserDataSourceImpl$getUser$1) {
            userDataSourceImpl$getUser$1 = (UserDataSourceImpl$getUser$1) continuation;
            if ((userDataSourceImpl$getUser$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getUser$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getUser$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getUser$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserEntity cachedUserEntity = getCachedUserEntity();
                    if (cachedUserEntity != null) {
                        return new Either.Right(cachedUserEntity);
                    }
                    UserRepository userRepository = this.userRepository;
                    userDataSourceImpl$getUser$1.label = 1;
                    obj = userRepository.getUser(userDataSourceImpl$getUser$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Either either = (Either) obj;
                userEntity = (UserEntity) either.getOrNull();
                if (userEntity == null) {
                    this.cachedConsultant = null;
                } else {
                    userEntity = null;
                }
                this.cachedUserEntity = userEntity;
                return either;
            }
        }
        userDataSourceImpl$getUser$1 = new UserDataSourceImpl$getUser$1(this, continuation);
        Object obj2 = userDataSourceImpl$getUser$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getUser$1.label;
        if (i != 0) {
        }
        Either either2 = (Either) obj2;
        userEntity = (UserEntity) either2.getOrNull();
        if (userEntity == null) {
        }
        this.cachedUserEntity = userEntity;
        return either2;
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getUserJWT(Continuation<? super Either<? extends MfErrorEntity, String>> continuation) {
        return this.userRepository.getUserJWT(continuation);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getRequiredActions(Continuation<? super Either<? extends MfErrorEntity, ? extends List<RequiredActionEntity>>> continuation) {
        return this.userRepository.getRequiredActions(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object setPhoneNumber(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        UserDataSourceImpl$setPhoneNumber$1 userDataSourceImpl$setPhoneNumber$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$setPhoneNumber$1) {
            userDataSourceImpl$setPhoneNumber$1 = (UserDataSourceImpl$setPhoneNumber$1) continuation;
            if ((userDataSourceImpl$setPhoneNumber$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$setPhoneNumber$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$setPhoneNumber$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$setPhoneNumber$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserRepository userRepository = this.userRepository;
                    userDataSourceImpl$setPhoneNumber$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userDataSourceImpl$setPhoneNumber$1.label = 1;
                    obj = userRepository.setPhoneNumber(str, userDataSourceImpl$setPhoneNumber$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    clearUser();
                }
                return either;
            }
        }
        userDataSourceImpl$setPhoneNumber$1 = new UserDataSourceImpl$setPhoneNumber$1(this, continuation);
        Object obj2 = userDataSourceImpl$setPhoneNumber$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$setPhoneNumber$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object isUserLoggedIn(Continuation<? super Boolean> continuation) {
        return this.userRepository.isUserLoggedIn(continuation);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getDocuments(Set<? extends DocumentEntityType> set, Continuation<? super Either<? extends MfErrorEntity, ? extends List<DocumentEntity>>> continuation) {
        return this.userRepository.getDocuments(set, continuation);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getUserIdentificationDocuments(List<? extends IdentificationDocumentEntity.Status> list, List<? extends IdentificationDocumentEntity.Type> list2, IdentificationDocumentEntity.RequestType requestType, Continuation<? super Either<? extends MfErrorEntity, ? extends List<IdentificationDocumentEntity>>> continuation) {
        return this.userRepository.getUserIdentificationDocuments(list, list2, requestType, continuation);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getPersonalDetailsUpdateStatus(Continuation<? super Either<? extends MfErrorEntity, ? extends PersonalDetailsStatusEntity>> continuation) {
        return this.userRepository.getPersonalDetailsUpdateStatus(continuation);
    }

    @Override // com.moneyfarm.domain.repository.UserRepository
    public Object getUserTermsAndConditionsStatus(Continuation<? super Either<? extends MfErrorEntity, TermsAndConditionsStatusEntity>> continuation) {
        return this.userRepository.getUserTermsAndConditionsStatus(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.UserRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getUserConsultant(Continuation<? super Either<? extends MfErrorEntity, ConsultantEntity>> continuation) {
        UserDataSourceImpl$getUserConsultant$1 userDataSourceImpl$getUserConsultant$1;
        int i;
        Either right;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getUserConsultant$1) {
            userDataSourceImpl$getUserConsultant$1 = (UserDataSourceImpl$getUserConsultant$1) continuation;
            if ((userDataSourceImpl$getUserConsultant$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getUserConsultant$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getUserConsultant$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getUserConsultant$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ConsultantEntity consultantEntity = this.cachedConsultant;
                    if (consultantEntity != null && (right = EitherKt.right(consultantEntity)) != null) {
                        return right;
                    }
                    UserRepository userRepository = this.userRepository;
                    userDataSourceImpl$getUserConsultant$1.label = 1;
                    obj = userRepository.getUserConsultant(userDataSourceImpl$getUserConsultant$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedConsultant = (ConsultantEntity) ((Either.Right) either).getValue();
                }
                return either;
            }
        }
        userDataSourceImpl$getUserConsultant$1 = new UserDataSourceImpl$getUserConsultant$1(this, continuation);
        Object obj2 = userDataSourceImpl$getUserConsultant$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getUserConsultant$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /* renamed from: cachedUser, reason: from getter */
    public UserEntity getCachedUserEntity() {
        return this.cachedUserEntity;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearUser() {
        this.cachedUserEntity = null;
        this.cachedConsultant = null;
    }

    public final Map<String, AccountEntity> getCachedAccountEntities() {
        return this.cachedAccountEntities;
    }

    public final SeriesEntity getCachedHistoricalMarketValueSeries() {
        return this.cachedHistoricalMarketValueSeries;
    }

    public final void setCachedHistoricalMarketValueSeries(SeriesEntity seriesEntity) {
        this.cachedHistoricalMarketValueSeries = seriesEntity;
    }

    public final SeriesEntity getCachedHistoricalNetContributionSeries() {
        return this.cachedHistoricalNetContributionSeries;
    }

    public final void setCachedHistoricalNetContributionSeries(SeriesEntity seriesEntity) {
        this.cachedHistoricalNetContributionSeries = seriesEntity;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.AccountRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAccount(String str, Continuation<? super Either<? extends MfErrorEntity, AccountEntity>> continuation) {
        UserDataSourceImpl$getAccount$1 userDataSourceImpl$getAccount$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getAccount$1) {
            userDataSourceImpl$getAccount$1 = (UserDataSourceImpl$getAccount$1) continuation;
            if ((userDataSourceImpl$getAccount$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getAccount$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getAccount$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getAccount$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    AccountEntity accountEntity = this.cachedAccountEntities.get(str);
                    if (accountEntity != null) {
                        return new Either.Right(accountEntity);
                    }
                    AccountRepository accountRepository = this.accountRepository;
                    userDataSourceImpl$getAccount$1.L$0 = str;
                    userDataSourceImpl$getAccount$1.label = 1;
                    obj = accountRepository.getAccount(str, userDataSourceImpl$getAccount$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$getAccount$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedAccountEntities.put(str, (AccountEntity) ((Either.Right) either).getValue());
                }
                return either;
            }
        }
        userDataSourceImpl$getAccount$1 = new UserDataSourceImpl$getAccount$1(this, continuation);
        Object obj2 = userDataSourceImpl$getAccount$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getAccount$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b6, code lost:
    
        if (r0 == r3) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0101 A[Catch: all -> 0x018a, RaiseCancellationException -> 0x018e, TryCatch #6 {RaiseCancellationException -> 0x018e, all -> 0x018a, blocks: (B:15:0x016e, B:16:0x00fb, B:18:0x0101, B:23:0x0190), top: B:14:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0190 A[Catch: all -> 0x018a, RaiseCancellationException -> 0x018e, TRY_LEAVE, TryCatch #6 {RaiseCancellationException -> 0x018e, all -> 0x018a, blocks: (B:15:0x016e, B:16:0x00fb, B:18:0x0101, B:23:0x0190), top: B:14:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v33, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x015c -> B:14:0x016e). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAccounts(Continuation<? super Either<? extends MfErrorEntity, ? extends List<AccountEntity>>> continuation) {
        UserDataSourceImpl$getAccounts$1 userDataSourceImpl$getAccounts$1;
        int i;
        Either either;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        List<String> accountIds;
        Iterator it;
        Either either2;
        UserEntity userEntity;
        DefaultRaise defaultRaise3;
        Object obj;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        UserDataSourceImpl$getAccounts$1 userDataSourceImpl$getAccounts$12;
        ArrayList arrayList;
        int i9;
        UserDataSourceImpl userDataSourceImpl = this;
        if (continuation instanceof UserDataSourceImpl$getAccounts$1) {
            userDataSourceImpl$getAccounts$1 = (UserDataSourceImpl$getAccounts$1) continuation;
            if ((userDataSourceImpl$getAccounts$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getAccounts$1.label -= Integer.MIN_VALUE;
                Object obj2 = userDataSourceImpl$getAccounts$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getAccounts$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    userDataSourceImpl$getAccounts$1.label = 1;
                    obj2 = userDataSourceImpl.getUser(userDataSourceImpl$getAccounts$1);
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj2);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i10 = userDataSourceImpl$getAccounts$1.I$8;
                    int i11 = userDataSourceImpl$getAccounts$1.I$7;
                    int i12 = userDataSourceImpl$getAccounts$1.I$6;
                    int i13 = userDataSourceImpl$getAccounts$1.I$5;
                    int i14 = userDataSourceImpl$getAccounts$1.I$4;
                    int i15 = userDataSourceImpl$getAccounts$1.I$3;
                    int i16 = userDataSourceImpl$getAccounts$1.I$2;
                    int i17 = userDataSourceImpl$getAccounts$1.I$1;
                    int i18 = userDataSourceImpl$getAccounts$1.I$0;
                    Raise raise = (Raise) userDataSourceImpl$getAccounts$1.L$11;
                    ?? r15 = (Collection) userDataSourceImpl$getAccounts$1.L$10;
                    Object obj3 = userDataSourceImpl$getAccounts$1.L$8;
                    Iterator it2 = (Iterator) userDataSourceImpl$getAccounts$1.L$7;
                    ?? r7 = (Collection) userDataSourceImpl$getAccounts$1.L$6;
                    Object obj4 = obj2;
                    Object obj5 = (Iterable) userDataSourceImpl$getAccounts$1.L$5;
                    ?? r0 = (Iterable) userDataSourceImpl$getAccounts$1.L$4;
                    DefaultRaise defaultRaise4 = (Raise) userDataSourceImpl$getAccounts$1.L$3;
                    defaultRaise = (DefaultRaise) userDataSourceImpl$getAccounts$1.L$2;
                    UserEntity userEntity2 = (UserEntity) userDataSourceImpl$getAccounts$1.L$1;
                    Either either3 = (Either) userDataSourceImpl$getAccounts$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj4);
                        Either either4 = either3;
                        ArrayList arrayList2 = r15;
                        int i19 = i17;
                        i5 = i15;
                        i3 = i13;
                        i9 = i12;
                        i2 = i11;
                        defaultRaise2 = defaultRaise;
                        Object obj6 = obj5;
                        int i20 = i18;
                        i6 = i16;
                        i4 = i14;
                        it = it2;
                        userDataSourceImpl$getAccounts$12 = userDataSourceImpl$getAccounts$1;
                        arrayList = r7;
                        accountIds = r0;
                        try {
                            arrayList2.add((AccountEntity) raise.bind((Either) obj4));
                            userDataSourceImpl = this;
                            i7 = i19;
                            i8 = i20;
                            either2 = either4;
                            defaultRaise3 = defaultRaise4;
                            obj = obj6;
                            userEntity = userEntity2;
                            if (it.hasNext()) {
                                Object next = it.next();
                                List<String> list = accountIds;
                                String str = (String) next;
                                userDataSourceImpl$getAccounts$12.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                                userDataSourceImpl$getAccounts$12.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                                userDataSourceImpl$getAccounts$12.L$2 = defaultRaise2;
                                userDataSourceImpl$getAccounts$12.L$3 = defaultRaise3;
                                userDataSourceImpl$getAccounts$12.L$4 = SpillingKt.nullOutSpilledVariable(list);
                                userDataSourceImpl$getAccounts$12.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                userDataSourceImpl$getAccounts$12.L$6 = arrayList;
                                userDataSourceImpl$getAccounts$12.L$7 = it;
                                userDataSourceImpl$getAccounts$12.L$8 = SpillingKt.nullOutSpilledVariable(next);
                                userDataSourceImpl$getAccounts$12.L$9 = SpillingKt.nullOutSpilledVariable(str);
                                userDataSourceImpl$getAccounts$12.L$10 = arrayList;
                                userDataSourceImpl$getAccounts$12.L$11 = defaultRaise3;
                                userDataSourceImpl$getAccounts$12.I$0 = i8;
                                userDataSourceImpl$getAccounts$12.I$1 = i7;
                                userDataSourceImpl$getAccounts$12.I$2 = i6;
                                userDataSourceImpl$getAccounts$12.I$3 = i5;
                                userDataSourceImpl$getAccounts$12.I$4 = i4;
                                userDataSourceImpl$getAccounts$12.I$5 = i3;
                                userDataSourceImpl$getAccounts$12.I$6 = i9;
                                userDataSourceImpl$getAccounts$12.I$7 = i2;
                                userDataSourceImpl$getAccounts$12.I$8 = 0;
                                userDataSourceImpl$getAccounts$12.label = 2;
                                Object account = userDataSourceImpl.getAccount(str, userDataSourceImpl$getAccounts$12);
                                coroutine_suspended = coroutine_suspended;
                                if (account != coroutine_suspended) {
                                    defaultRaise4 = defaultRaise3;
                                    userEntity2 = userEntity;
                                    arrayList2 = arrayList;
                                    either4 = either2;
                                    obj4 = account;
                                    accountIds = list;
                                    obj6 = obj;
                                    i20 = i8;
                                    i19 = i7;
                                    raise = defaultRaise4;
                                    arrayList2.add((AccountEntity) raise.bind((Either) obj4));
                                    userDataSourceImpl = this;
                                    i7 = i19;
                                    i8 = i20;
                                    either2 = either4;
                                    defaultRaise3 = defaultRaise4;
                                    obj = obj6;
                                    userEntity = userEntity2;
                                    if (it.hasNext()) {
                                        defaultRaise2.complete();
                                        return new Either.Right(arrayList);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise2;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                either = (Either) obj2;
                if (!(either instanceof Either.Right)) {
                    UserEntity userEntity3 = (UserEntity) ((Either.Right) either).getValue();
                    DefaultRaise defaultRaise5 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise6 = defaultRaise5;
                        accountIds = userEntity3.getAccountIds();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(accountIds, 10));
                        it = accountIds.iterator();
                        either2 = either;
                        userEntity = userEntity3;
                        defaultRaise2 = defaultRaise5;
                        defaultRaise3 = defaultRaise6;
                        obj = accountIds;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        userDataSourceImpl$getAccounts$12 = userDataSourceImpl$getAccounts$1;
                        arrayList = arrayList3;
                        i9 = 0;
                        if (it.hasNext()) {
                        }
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise2 = defaultRaise5;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (either instanceof Either.Left) {
                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        userDataSourceImpl$getAccounts$1 = new UserDataSourceImpl$getAccounts$1(userDataSourceImpl, continuation);
        Object obj22 = userDataSourceImpl$getAccounts$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getAccounts$1.label;
        if (i != 0) {
        }
        either = (Either) obj22;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b2, code lost:
    
        if (r0 == r3) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00fc A[Catch: all -> 0x019b, RaiseCancellationException -> 0x019f, TRY_LEAVE, TryCatch #7 {RaiseCancellationException -> 0x019f, all -> 0x019b, blocks: (B:17:0x00f6, B:19:0x00fc), top: B:16:0x00f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x018c A[Catch: all -> 0x0184, RaiseCancellationException -> 0x0188, TRY_LEAVE, TryCatch #5 {RaiseCancellationException -> 0x0188, all -> 0x0184, blocks: (B:15:0x016e, B:21:0x0130, B:26:0x018c), top: B:14:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.moneyfarm.data.datasource.UserDataSourceImpl] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x015b -> B:14:0x016e). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAccountsNotBlocking(Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends Either<? extends MfErrorEntity, AccountEntity>>>> continuation) {
        UserDataSourceImpl$getAccountsNotBlocking$1 userDataSourceImpl$getAccountsNotBlocking$1;
        int i;
        Either either;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        List<String> accountIds;
        Either either2;
        UserEntity userEntity;
        DefaultRaise defaultRaise4;
        Object obj;
        Iterator it;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Object obj2;
        DefaultRaise defaultRaise5;
        Iterator it2;
        UserEntity userEntity2;
        Either either3;
        int i10;
        int i11;
        Object obj3;
        int i12;
        Object obj4;
        if (continuation instanceof UserDataSourceImpl$getAccountsNotBlocking$1) {
            userDataSourceImpl$getAccountsNotBlocking$1 = (UserDataSourceImpl$getAccountsNotBlocking$1) continuation;
            if ((userDataSourceImpl$getAccountsNotBlocking$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getAccountsNotBlocking$1.label -= Integer.MIN_VALUE;
                Object obj5 = userDataSourceImpl$getAccountsNotBlocking$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getAccountsNotBlocking$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj5);
                    userDataSourceImpl$getAccountsNotBlocking$1.label = 1;
                    obj5 = getUser(userDataSourceImpl$getAccountsNotBlocking$1);
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj5);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = userDataSourceImpl$getAccountsNotBlocking$1.I$8;
                    int i14 = userDataSourceImpl$getAccountsNotBlocking$1.I$7;
                    int i15 = userDataSourceImpl$getAccountsNotBlocking$1.I$6;
                    int i16 = userDataSourceImpl$getAccountsNotBlocking$1.I$5;
                    int i17 = userDataSourceImpl$getAccountsNotBlocking$1.I$4;
                    int i18 = userDataSourceImpl$getAccountsNotBlocking$1.I$3;
                    int i19 = userDataSourceImpl$getAccountsNotBlocking$1.I$2;
                    int i20 = userDataSourceImpl$getAccountsNotBlocking$1.I$1;
                    int i21 = userDataSourceImpl$getAccountsNotBlocking$1.I$0;
                    ?? r14 = (Collection) userDataSourceImpl$getAccountsNotBlocking$1.L$10;
                    Object obj6 = userDataSourceImpl$getAccountsNotBlocking$1.L$8;
                    Iterator it3 = (Iterator) userDataSourceImpl$getAccountsNotBlocking$1.L$7;
                    Object obj7 = (Collection) userDataSourceImpl$getAccountsNotBlocking$1.L$6;
                    Object obj8 = (Iterable) userDataSourceImpl$getAccountsNotBlocking$1.L$5;
                    ?? r0 = (Iterable) userDataSourceImpl$getAccountsNotBlocking$1.L$4;
                    Object obj9 = (Raise) userDataSourceImpl$getAccountsNotBlocking$1.L$3;
                    defaultRaise2 = (DefaultRaise) userDataSourceImpl$getAccountsNotBlocking$1.L$2;
                    UserEntity userEntity3 = (UserEntity) userDataSourceImpl$getAccountsNotBlocking$1.L$1;
                    Either either4 = (Either) userDataSourceImpl$getAccountsNotBlocking$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj5);
                        either3 = either4;
                        obj3 = obj5;
                        i10 = i21;
                        i7 = i19;
                        i5 = i17;
                        obj2 = obj8;
                        accountIds = r0;
                        defaultRaise5 = defaultRaise2;
                        userEntity2 = userEntity3;
                        it2 = it3;
                        i11 = i20;
                        i6 = i18;
                        i4 = i16;
                        i3 = i15;
                        i12 = i14;
                        obj4 = obj7;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise = defaultRaise2;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    try {
                        try {
                            if (it.hasNext()) {
                                Object next = it.next();
                                Object obj10 = defaultRaise3;
                                String str = (String) next;
                                List<String> list = accountIds;
                                userDataSourceImpl$getAccountsNotBlocking$1.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$2 = defaultRaise4;
                                userDataSourceImpl$getAccountsNotBlocking$1.L$3 = SpillingKt.nullOutSpilledVariable(obj10);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$4 = SpillingKt.nullOutSpilledVariable(list);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$5 = SpillingKt.nullOutSpilledVariable(obj2);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$6 = obj;
                                Iterator it4 = it;
                                userDataSourceImpl$getAccountsNotBlocking$1.L$7 = it4;
                                defaultRaise5 = defaultRaise4;
                                userDataSourceImpl$getAccountsNotBlocking$1.L$8 = SpillingKt.nullOutSpilledVariable(next);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$9 = SpillingKt.nullOutSpilledVariable(str);
                                userDataSourceImpl$getAccountsNotBlocking$1.L$10 = obj;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$0 = i9;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$1 = i8;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$2 = i7;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$3 = i6;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$4 = i5;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$5 = i4;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$6 = i3;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$7 = i2;
                                userDataSourceImpl$getAccountsNotBlocking$1.I$8 = 0;
                                userDataSourceImpl$getAccountsNotBlocking$1.label = 2;
                                Object account = getAccount(str, userDataSourceImpl$getAccountsNotBlocking$1);
                                if (account != coroutine_suspended) {
                                    it2 = it4;
                                    accountIds = list;
                                    userEntity2 = userEntity;
                                    obj9 = obj10;
                                    either3 = either2;
                                    i10 = i9;
                                    i11 = i8;
                                    r14 = obj;
                                    obj3 = account;
                                    i12 = i2;
                                    obj4 = r14;
                                    r14.add((Either) obj3);
                                    obj = obj4;
                                    i2 = i12;
                                    i8 = i11;
                                    i9 = i10;
                                    defaultRaise4 = defaultRaise5;
                                    defaultRaise3 = obj9;
                                    either2 = either3;
                                    it = it2;
                                    userEntity = userEntity2;
                                    if (it.hasNext()) {
                                        defaultRaise5 = defaultRaise4;
                                        defaultRaise5.complete();
                                        return new Either.Right((List) obj);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise5 = defaultRaise4;
                            defaultRaise = defaultRaise5;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise5 = defaultRaise4;
                            defaultRaise2 = defaultRaise5;
                            defaultRaise2.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        r14.add((Either) obj3);
                        obj = obj4;
                        i2 = i12;
                        i8 = i11;
                        i9 = i10;
                        defaultRaise4 = defaultRaise5;
                        defaultRaise3 = obj9;
                        either2 = either3;
                        it = it2;
                        userEntity = userEntity2;
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise2 = defaultRaise5;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                either = (Either) obj5;
                if (!(either instanceof Either.Right)) {
                    UserEntity userEntity4 = (UserEntity) ((Either.Right) either).getValue();
                    defaultRaise = new DefaultRaise(false);
                    try {
                        defaultRaise3 = defaultRaise;
                        accountIds = userEntity4.getAccountIds();
                        either2 = either;
                        userEntity = userEntity4;
                        defaultRaise4 = defaultRaise;
                        obj = (Collection) new ArrayList(CollectionsKt.collectionSizeOrDefault(accountIds, 10));
                        it = accountIds.iterator();
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        i9 = 0;
                        obj2 = accountIds;
                        if (it.hasNext()) {
                        }
                    } catch (RaiseCancellationException e4) {
                        e = e4;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th4) {
                        th = th4;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (either instanceof Either.Left) {
                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        userDataSourceImpl$getAccountsNotBlocking$1 = new UserDataSourceImpl$getAccountsNotBlocking$1(this, continuation);
        Object obj52 = userDataSourceImpl$getAccountsNotBlocking$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getAccountsNotBlocking$1.label;
        if (i != 0) {
        }
        either = (Either) obj52;
        if (!(either instanceof Either.Right)) {
        }
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public Object cachedAccounts(Continuation<? super Collection<AccountEntity>> continuation) {
        return this.cachedAccountEntities.values();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearAccount(String accountId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        this.cachedAccountEntities.remove(accountId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearAccounts() {
        this.cachedAccountEntities.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.AccountRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getHistoricalMarketValueSeries(Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        UserDataSourceImpl$getHistoricalMarketValueSeries$1 userDataSourceImpl$getHistoricalMarketValueSeries$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getHistoricalMarketValueSeries$1) {
            userDataSourceImpl$getHistoricalMarketValueSeries$1 = (UserDataSourceImpl$getHistoricalMarketValueSeries$1) continuation;
            if ((userDataSourceImpl$getHistoricalMarketValueSeries$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getHistoricalMarketValueSeries$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getHistoricalMarketValueSeries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getHistoricalMarketValueSeries$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    SeriesEntity seriesEntity = this.cachedHistoricalMarketValueSeries;
                    if (seriesEntity != null) {
                        return new Either.Right(seriesEntity);
                    }
                    AccountRepository accountRepository = this.accountRepository;
                    userDataSourceImpl$getHistoricalMarketValueSeries$1.label = 1;
                    obj = accountRepository.getHistoricalMarketValueSeries(userDataSourceImpl$getHistoricalMarketValueSeries$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedHistoricalMarketValueSeries = (SeriesEntity) ((Either.Right) either).getValue();
                }
                return either;
            }
        }
        userDataSourceImpl$getHistoricalMarketValueSeries$1 = new UserDataSourceImpl$getHistoricalMarketValueSeries$1(this, continuation);
        Object obj2 = userDataSourceImpl$getHistoricalMarketValueSeries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getHistoricalMarketValueSeries$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearHistoricalMarketValueSeries() {
        this.cachedHistoricalMarketValueSeries = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.AccountRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getHistoricalNetContributionSeries(Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        UserDataSourceImpl$getHistoricalNetContributionSeries$1 userDataSourceImpl$getHistoricalNetContributionSeries$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getHistoricalNetContributionSeries$1) {
            userDataSourceImpl$getHistoricalNetContributionSeries$1 = (UserDataSourceImpl$getHistoricalNetContributionSeries$1) continuation;
            if ((userDataSourceImpl$getHistoricalNetContributionSeries$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getHistoricalNetContributionSeries$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getHistoricalNetContributionSeries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getHistoricalNetContributionSeries$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    SeriesEntity seriesEntity = this.cachedHistoricalNetContributionSeries;
                    if (seriesEntity != null) {
                        return new Either.Right(seriesEntity);
                    }
                    AccountRepository accountRepository = this.accountRepository;
                    userDataSourceImpl$getHistoricalNetContributionSeries$1.label = 1;
                    obj = accountRepository.getHistoricalNetContributionSeries(userDataSourceImpl$getHistoricalNetContributionSeries$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedHistoricalNetContributionSeries = (SeriesEntity) ((Either.Right) either).getValue();
                }
                return either;
            }
        }
        userDataSourceImpl$getHistoricalNetContributionSeries$1 = new UserDataSourceImpl$getHistoricalNetContributionSeries$1(this, continuation);
        Object obj2 = userDataSourceImpl$getHistoricalNetContributionSeries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getHistoricalNetContributionSeries$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearHistoricalNetContributionSeries() {
        this.cachedHistoricalNetContributionSeries = null;
    }

    public final Map<String, PortfolioDefinition> getCachedPortfolioEntities() {
        return this.cachedPortfolioEntities;
    }

    public final Map<String, Map<PortfolioDisinvestmentRequestEntity.Status, List<PortfolioDisinvestmentRequestEntity>>> getCachedDisinvestmentRequestEntities() {
        return this.cachedDisinvestmentRequestEntities;
    }

    public final Map<String, SeriesEntity> getCachedHistoricalMarketValueSeriesEntities() {
        return this.cachedHistoricalMarketValueSeriesEntities;
    }

    public final Map<String, SeriesEntity> getCachedHistoricalNetContributionSeriesEntities() {
        return this.cachedHistoricalNetContributionSeriesEntities;
    }

    public final Map<String, Map<String, SeriesEntity>> getCachedHistoricalPerformanceSeriesEntities() {
        return this.cachedHistoricalPerformanceSeriesEntities;
    }

    public final Map<String, Map<String, TimeFramedSeriesEntity>> getCachedHistoricalPerformanceTimeFramedSeriesEntities() {
        return this.cachedHistoricalPerformanceTimeFramedSeriesEntities;
    }

    public final Map<String, Map<PerformanceTypeEntity, List<HistoricalAnnualizedPerformanceEntity>>> getCachedHistoricalAnnualizedPerformancesEntities() {
        return this.cachedHistoricalAnnualizedPerformancesEntities;
    }

    public final Map<String, Map<String, PortfolioMarketValueBreakdownEntity>> getCachedPortfolioMarketValueBreakdownEntities() {
        return this.cachedPortfolioMarketValueBreakdownEntities;
    }

    public final Map<String, PortfolioPromotionInterestsEntity> getCachedPortfolioPromotionInterestsEntities() {
        return this.cachedPortfolioPromotionInterestsEntities;
    }

    public final Map<String, Map<String, List<PortfolioPerformanceEntity>>> getCachedPerformancesEntities() {
        return this.cachedPerformancesEntities;
    }

    public final Map<ProductEntity, List<PortfolioApplicationEntity>> getCachedPortfolioApplicationEntities() {
        return this.cachedPortfolioApplicationEntities;
    }

    public final void setCachedPortfolioApplicationEntities(Map<ProductEntity, List<PortfolioApplicationEntity>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cachedPortfolioApplicationEntities = map;
    }

    public final Map<String, List<BenchmarkEntity>> getCachedBenchmarkEntities() {
        return this.cachedBenchmarkEntities;
    }

    public final void setCachedBenchmarkEntities(Map<String, List<BenchmarkEntity>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cachedBenchmarkEntities = map;
    }

    public final Map<String, BenchmarkPerformanceHistoryEntity> getCachedBenchmarkPerformanceHistoryEntities() {
        return this.cachedBenchmarkPerformanceHistoryEntities;
    }

    public final void setCachedBenchmarkPerformanceHistoryEntities(Map<String, BenchmarkPerformanceHistoryEntity> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.cachedBenchmarkPerformanceHistoryEntities = map;
    }

    public final String getPerformanceSeriesTypedKey(PerformanceSeriesType performanceType, String from) {
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        String key = performanceType.getKey();
        if (from == null) {
            from = "";
        }
        return key + from;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getPerformanceTimeFramedSeriesTypedKey$lambda$20(TimeFramedSeriesEntity.Exclusion it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public final String getPerformanceTimeFramedSeriesTypedKey(PerformanceSeriesType type, PerformanceSeriesPerformanceType performanceType, String from, List<? extends TimeFramedSeriesEntity.Exclusion> exclusions) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        String key = type.getKey();
        String key2 = performanceType.getKey();
        if (from == null) {
            from = "";
        }
        return key + key2 + from + (exclusions != null ? CollectionsKt.joinToString$default(exclusions, ",", null, null, 0, null, new Function1() { // from class: com.moneyfarm.data.datasource.UserDataSourceImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence performanceTimeFramedSeriesTypedKey$lambda$20;
                performanceTimeFramedSeriesTypedKey$lambda$20 = UserDataSourceImpl.getPerformanceTimeFramedSeriesTypedKey$lambda$20((TimeFramedSeriesEntity.Exclusion) obj);
                return performanceTimeFramedSeriesTypedKey$lambda$20;
            }
        }, 30, null) : null);
    }

    public final String getPerformancesTypedKey(List<? extends PerformanceTypeEntity> performanceTypes, List<? extends PortfolioPerformanceEntity.Period> periods) {
        Intrinsics.checkNotNullParameter(performanceTypes, "performanceTypes");
        Intrinsics.checkNotNullParameter(periods, "periods");
        List<? extends PerformanceTypeEntity> list = performanceTypes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PerformanceTypeEntity) it.next()).getKey());
        }
        ArrayList arrayList2 = arrayList;
        List<? extends PortfolioPerformanceEntity.Period> list2 = periods;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((PortfolioPerformanceEntity.Period) it2.next()).getKey());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(arrayList2);
        sb.append(arrayList3);
        return sb.toString();
    }

    public final String getPortfolioMarketValueBreakdownTypedKey(String from, String to) {
        return from + to;
    }

    public final String getBenchmarkTypedKey(List<? extends ProductEntity> products, Currency currency) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(currency, "currency");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            Product mapTo = this.productMapper.mapTo((ProductEntity) it.next());
            String key = mapTo != null ? mapTo.getKey() : null;
            if (key != null) {
                arrayList.add(key);
            }
        }
        return arrayList + currency.getKey();
    }

    public final String getBenchmarkHistoricalPerformanceTypedKey(String code, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(timeFrameSize, "timeFrameSize");
        return code + timeFrameSize.getKey();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioDetail(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDefinition>> continuation) {
        UserDataSourceImpl$getPortfolioDetail$1 userDataSourceImpl$getPortfolioDetail$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioDetail$1) {
            userDataSourceImpl$getPortfolioDetail$1 = (UserDataSourceImpl$getPortfolioDetail$1) continuation;
            if ((userDataSourceImpl$getPortfolioDetail$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioDetail$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioDetail$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioDetail$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioDefinition cachedPortfolioDetail = cachedPortfolioDetail(str);
                    if (cachedPortfolioDetail != null) {
                        return new Either.Right(cachedPortfolioDetail);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioDetail$1.L$0 = str;
                    userDataSourceImpl$getPortfolioDetail$1.label = 1;
                    obj = portfolioRepository.getPortfolioDetail(str, userDataSourceImpl$getPortfolioDetail$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$getPortfolioDetail$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either.Right) either).getValue();
                    PortfolioEntity portfolioEntity = portfolioDefinition instanceof PortfolioEntity ? (PortfolioEntity) portfolioDefinition : null;
                    if (portfolioEntity != null) {
                        this.cachedPortfolioEntities.put(str, portfolioEntity);
                    }
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioDetail$1 = new UserDataSourceImpl$getPortfolioDetail$1(this, continuation);
        Object obj2 = userDataSourceImpl$getPortfolioDetail$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioDetail$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0124 A[Catch: all -> 0x01b8, RaiseCancellationException -> 0x01bc, TryCatch #6 {RaiseCancellationException -> 0x01bc, all -> 0x01b8, blocks: (B:15:0x019b, B:16:0x011e, B:18:0x0124, B:23:0x01be), top: B:14:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01be A[Catch: all -> 0x01b8, RaiseCancellationException -> 0x01bc, TRY_LEAVE, TryCatch #6 {RaiseCancellationException -> 0x01bc, all -> 0x01b8, blocks: (B:15:0x019b, B:16:0x011e, B:18:0x0124, B:23:0x01be), top: B:14:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v33, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v35, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r14v6, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0189 -> B:14:0x019b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPortfolios(String str, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation) {
        UserDataSourceImpl$getPortfolios$1 userDataSourceImpl$getPortfolios$1;
        int i;
        String str2;
        Object obj;
        Either either;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        List<AccountEntity.PortfolioPreview> portfolioPreviews;
        Iterator it;
        String str3;
        Either either2;
        AccountEntity accountEntity;
        Object obj2;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        UserDataSourceImpl$getPortfolios$1 userDataSourceImpl$getPortfolios$12;
        DefaultRaise defaultRaise3;
        int i9;
        UserDataSourceImpl userDataSourceImpl = this;
        if (continuation instanceof UserDataSourceImpl$getPortfolios$1) {
            userDataSourceImpl$getPortfolios$1 = (UserDataSourceImpl$getPortfolios$1) continuation;
            if ((userDataSourceImpl$getPortfolios$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolios$1.label -= Integer.MIN_VALUE;
                Object obj3 = userDataSourceImpl$getPortfolios$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolios$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj3);
                    userDataSourceImpl$getPortfolios$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userDataSourceImpl$getPortfolios$1.label = 1;
                    str2 = str;
                    Object account = userDataSourceImpl.getAccount(str2, userDataSourceImpl$getPortfolios$1);
                    if (account != coroutine_suspended) {
                        obj = account;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    obj = obj3;
                    str2 = (String) userDataSourceImpl$getPortfolios$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i10 = userDataSourceImpl$getPortfolios$1.I$8;
                    int i11 = userDataSourceImpl$getPortfolios$1.I$7;
                    int i12 = userDataSourceImpl$getPortfolios$1.I$6;
                    int i13 = userDataSourceImpl$getPortfolios$1.I$5;
                    int i14 = userDataSourceImpl$getPortfolios$1.I$4;
                    int i15 = userDataSourceImpl$getPortfolios$1.I$3;
                    int i16 = userDataSourceImpl$getPortfolios$1.I$2;
                    int i17 = userDataSourceImpl$getPortfolios$1.I$1;
                    int i18 = userDataSourceImpl$getPortfolios$1.I$0;
                    ?? r14 = (Raise) userDataSourceImpl$getPortfolios$1.L$12;
                    ?? r15 = (Collection) userDataSourceImpl$getPortfolios$1.L$11;
                    Object obj4 = userDataSourceImpl$getPortfolios$1.L$9;
                    Iterator it2 = (Iterator) userDataSourceImpl$getPortfolios$1.L$8;
                    ?? r7 = (Collection) userDataSourceImpl$getPortfolios$1.L$7;
                    Object obj5 = obj3;
                    Object obj6 = (Iterable) userDataSourceImpl$getPortfolios$1.L$6;
                    ?? r0 = (Iterable) userDataSourceImpl$getPortfolios$1.L$5;
                    ?? r02 = (Raise) userDataSourceImpl$getPortfolios$1.L$4;
                    defaultRaise = (DefaultRaise) userDataSourceImpl$getPortfolios$1.L$3;
                    AccountEntity accountEntity2 = (AccountEntity) userDataSourceImpl$getPortfolios$1.L$2;
                    Either either3 = (Either) userDataSourceImpl$getPortfolios$1.L$1;
                    String str4 = (String) userDataSourceImpl$getPortfolios$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj5);
                        Object obj7 = obj6;
                        str3 = str4;
                        ArrayList arrayList2 = r15;
                        DefaultRaise defaultRaise4 = r14;
                        int i19 = i15;
                        it = it2;
                        defaultRaise2 = defaultRaise;
                        userDataSourceImpl$getPortfolios$12 = userDataSourceImpl$getPortfolios$1;
                        defaultRaise3 = r02;
                        int i20 = i17;
                        i5 = i14;
                        i3 = i12;
                        i9 = i11;
                        arrayList = r7;
                        i4 = i13;
                        portfolioPreviews = r0;
                        int i21 = i16;
                        try {
                            arrayList2.add((PortfolioDefinition) defaultRaise4.bind((Either) obj5));
                            userDataSourceImpl = this;
                            i2 = i18;
                            i6 = i19;
                            i7 = i21;
                            i8 = i20;
                            obj2 = obj7;
                            accountEntity = accountEntity2;
                            either2 = either3;
                            if (it.hasNext()) {
                                Object next = it.next();
                                AccountEntity.PortfolioPreview portfolioPreview = (AccountEntity.PortfolioPreview) next;
                                List<AccountEntity.PortfolioPreview> list = portfolioPreviews;
                                String id = portfolioPreview.getId();
                                userDataSourceImpl$getPortfolios$12.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                                userDataSourceImpl$getPortfolios$12.L$1 = SpillingKt.nullOutSpilledVariable(either2);
                                userDataSourceImpl$getPortfolios$12.L$2 = SpillingKt.nullOutSpilledVariable(accountEntity);
                                userDataSourceImpl$getPortfolios$12.L$3 = defaultRaise2;
                                userDataSourceImpl$getPortfolios$12.L$4 = defaultRaise3;
                                userDataSourceImpl$getPortfolios$12.L$5 = SpillingKt.nullOutSpilledVariable(list);
                                userDataSourceImpl$getPortfolios$12.L$6 = SpillingKt.nullOutSpilledVariable(obj2);
                                userDataSourceImpl$getPortfolios$12.L$7 = arrayList;
                                userDataSourceImpl$getPortfolios$12.L$8 = it;
                                userDataSourceImpl$getPortfolios$12.L$9 = SpillingKt.nullOutSpilledVariable(next);
                                userDataSourceImpl$getPortfolios$12.L$10 = SpillingKt.nullOutSpilledVariable(portfolioPreview);
                                userDataSourceImpl$getPortfolios$12.L$11 = arrayList;
                                userDataSourceImpl$getPortfolios$12.L$12 = defaultRaise3;
                                userDataSourceImpl$getPortfolios$12.I$0 = i2;
                                userDataSourceImpl$getPortfolios$12.I$1 = i8;
                                userDataSourceImpl$getPortfolios$12.I$2 = i7;
                                userDataSourceImpl$getPortfolios$12.I$3 = i6;
                                userDataSourceImpl$getPortfolios$12.I$4 = i5;
                                userDataSourceImpl$getPortfolios$12.I$5 = i4;
                                userDataSourceImpl$getPortfolios$12.I$6 = i3;
                                userDataSourceImpl$getPortfolios$12.I$7 = i9;
                                userDataSourceImpl$getPortfolios$12.I$8 = 0;
                                userDataSourceImpl$getPortfolios$12.label = 2;
                                Object portfolioDetail = userDataSourceImpl.getPortfolioDetail(id, userDataSourceImpl$getPortfolios$12);
                                coroutine_suspended = coroutine_suspended;
                                if (portfolioDetail != coroutine_suspended) {
                                    obj7 = obj2;
                                    accountEntity2 = accountEntity;
                                    obj5 = portfolioDetail;
                                    i20 = i8;
                                    portfolioPreviews = list;
                                    defaultRaise4 = defaultRaise3;
                                    either3 = either2;
                                    i21 = i7;
                                    i19 = i6;
                                    i18 = i2;
                                    arrayList2 = arrayList;
                                    arrayList2.add((PortfolioDefinition) defaultRaise4.bind((Either) obj5));
                                    userDataSourceImpl = this;
                                    i2 = i18;
                                    i6 = i19;
                                    i7 = i21;
                                    i8 = i20;
                                    obj2 = obj7;
                                    accountEntity = accountEntity2;
                                    either2 = either3;
                                    if (it.hasNext()) {
                                        defaultRaise2.complete();
                                        return new Either.Right(arrayList);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise2;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                either = (Either) obj;
                if (!(either instanceof Either.Right)) {
                    AccountEntity accountEntity3 = (AccountEntity) ((Either.Right) either).getValue();
                    DefaultRaise defaultRaise5 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise6 = defaultRaise5;
                        portfolioPreviews = accountEntity3.getPortfolioPreviews();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(portfolioPreviews, 10));
                        it = portfolioPreviews.iterator();
                        str3 = str2;
                        either2 = either;
                        accountEntity = accountEntity3;
                        defaultRaise2 = defaultRaise5;
                        obj2 = portfolioPreviews;
                        arrayList = arrayList3;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        userDataSourceImpl$getPortfolios$12 = userDataSourceImpl$getPortfolios$1;
                        defaultRaise3 = defaultRaise6;
                        i9 = 0;
                        if (it.hasNext()) {
                        }
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise2 = defaultRaise5;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (either instanceof Either.Left) {
                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        userDataSourceImpl$getPortfolios$1 = new UserDataSourceImpl$getPortfolios$1(userDataSourceImpl, continuation);
        Object obj32 = userDataSourceImpl$getPortfolios$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolios$1.label;
        if (i != 0) {
        }
        either = (Either) obj;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00c7: MOVE (r7 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:54:0x00c7 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b5 A[Catch: all -> 0x01af, RaiseCancellationException -> 0x01b3, TRY_LEAVE, TryCatch #4 {RaiseCancellationException -> 0x01b3, all -> 0x01af, blocks: (B:15:0x018f, B:18:0x0134, B:23:0x01b5), top: B:14:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r0v31, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.moneyfarm.data.datasource.UserDataSourceImpl] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v13, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v7, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0181 -> B:14:0x018f). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolios(String str, String[] strArr, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation) {
        UserDataSourceImpl$getPortfolios$4 userDataSourceImpl$getPortfolios$4;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        String[] strArr2;
        String str2;
        DefaultRaise defaultRaise4;
        Object obj;
        DefaultRaise defaultRaise5;
        DefaultRaise defaultRaise6;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int length;
        String[] strArr3;
        String[] strArr4;
        int i6;
        String str3;
        int i7;
        int i8;
        DefaultRaise defaultRaise7;
        int i9;
        String[] strArr5;
        UserDataSourceImpl$getPortfolios$4 userDataSourceImpl$getPortfolios$42;
        int i10;
        Collection collection;
        int i11;
        int i12;
        try {
            if (continuation instanceof UserDataSourceImpl$getPortfolios$4) {
                userDataSourceImpl$getPortfolios$4 = (UserDataSourceImpl$getPortfolios$4) continuation;
                if ((userDataSourceImpl$getPortfolios$4.label & Integer.MIN_VALUE) != 0) {
                    userDataSourceImpl$getPortfolios$4.label -= Integer.MIN_VALUE;
                    Object obj2 = userDataSourceImpl$getPortfolios$4.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = userDataSourceImpl$getPortfolios$4.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        DefaultRaise defaultRaise8 = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise9 = defaultRaise8;
                            userDataSourceImpl$getPortfolios$4.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            strArr2 = strArr;
                            userDataSourceImpl$getPortfolios$4.L$1 = strArr2;
                            userDataSourceImpl$getPortfolios$4.L$2 = defaultRaise8;
                            userDataSourceImpl$getPortfolios$4.L$3 = defaultRaise9;
                            userDataSourceImpl$getPortfolios$4.L$4 = defaultRaise9;
                            userDataSourceImpl$getPortfolios$4.I$0 = 0;
                            userDataSourceImpl$getPortfolios$4.I$1 = 0;
                            userDataSourceImpl$getPortfolios$4.I$2 = 0;
                            userDataSourceImpl$getPortfolios$4.I$3 = 0;
                            userDataSourceImpl$getPortfolios$4.label = 1;
                            str2 = str;
                            Object portfolios = getPortfolios(str2, userDataSourceImpl$getPortfolios$4);
                            if (portfolios == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultRaise4 = defaultRaise8;
                            obj = portfolios;
                            defaultRaise5 = defaultRaise9;
                            defaultRaise6 = defaultRaise5;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2 = defaultRaise8;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise3 = defaultRaise8;
                            defaultRaise3.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } else if (i == 1) {
                        obj = obj2;
                        int i13 = userDataSourceImpl$getPortfolios$4.I$3;
                        int i14 = userDataSourceImpl$getPortfolios$4.I$2;
                        int i15 = userDataSourceImpl$getPortfolios$4.I$1;
                        int i16 = userDataSourceImpl$getPortfolios$4.I$0;
                        ?? r7 = (Raise) userDataSourceImpl$getPortfolios$4.L$4;
                        ?? r8 = (Raise) userDataSourceImpl$getPortfolios$4.L$3;
                        defaultRaise4 = (DefaultRaise) userDataSourceImpl$getPortfolios$4.L$2;
                        String[] strArr6 = (String[]) userDataSourceImpl$getPortfolios$4.L$1;
                        String str4 = (String) userDataSourceImpl$getPortfolios$4.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i13;
                        strArr2 = strArr6;
                        defaultRaise5 = r7;
                        i4 = i15;
                        str2 = str4;
                        defaultRaise6 = r8;
                        i5 = i16;
                        i3 = i14;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i17 = userDataSourceImpl$getPortfolios$4.I$8;
                        int i18 = userDataSourceImpl$getPortfolios$4.I$7;
                        i11 = userDataSourceImpl$getPortfolios$4.I$6;
                        i12 = userDataSourceImpl$getPortfolios$4.I$5;
                        i9 = userDataSourceImpl$getPortfolios$4.I$4;
                        int i19 = userDataSourceImpl$getPortfolios$4.I$3;
                        int i20 = userDataSourceImpl$getPortfolios$4.I$2;
                        int i21 = userDataSourceImpl$getPortfolios$4.I$1;
                        int i22 = userDataSourceImpl$getPortfolios$4.I$0;
                        Raise raise = (Raise) userDataSourceImpl$getPortfolios$4.L$10;
                        ?? r5 = (Collection) userDataSourceImpl$getPortfolios$4.L$7;
                        strArr5 = (String[]) userDataSourceImpl$getPortfolios$4.L$6;
                        String[] strArr7 = (String[]) userDataSourceImpl$getPortfolios$4.L$5;
                        Object obj3 = obj2;
                        Collection collection2 = (Collection) userDataSourceImpl$getPortfolios$4.L$4;
                        ?? r0 = (Raise) userDataSourceImpl$getPortfolios$4.L$3;
                        DefaultRaise defaultRaise10 = (DefaultRaise) userDataSourceImpl$getPortfolios$4.L$2;
                        String[] strArr8 = (String[]) userDataSourceImpl$getPortfolios$4.L$1;
                        String str5 = (String) userDataSourceImpl$getPortfolios$4.L$0;
                        ResultKt.throwOnFailure(obj3);
                        Object obj4 = coroutine_suspended;
                        String[] strArr9 = strArr7;
                        int i23 = i20;
                        defaultRaise2 = defaultRaise10;
                        length = i18;
                        int i24 = i21;
                        userDataSourceImpl$getPortfolios$42 = userDataSourceImpl$getPortfolios$4;
                        i6 = i19;
                        Collection collection3 = collection2;
                        String str6 = str5;
                        arrayList = r5;
                        defaultRaise7 = r0;
                        try {
                            CollectionsKt.addAll(arrayList, (Iterable) raise.bind((Either) obj3));
                            i11++;
                            str3 = str6;
                            collection = collection3;
                            i10 = i22;
                            i8 = i24;
                            strArr3 = strArr8;
                            strArr4 = strArr9;
                            i7 = i23;
                            coroutine_suspended = obj4;
                            if (i11 >= length) {
                                Object obj5 = coroutine_suspended;
                                String str7 = strArr5[i11];
                                userDataSourceImpl$getPortfolios$42.L$0 = SpillingKt.nullOutSpilledVariable(str3);
                                userDataSourceImpl$getPortfolios$42.L$1 = SpillingKt.nullOutSpilledVariable(strArr3);
                                userDataSourceImpl$getPortfolios$42.L$2 = defaultRaise2;
                                userDataSourceImpl$getPortfolios$42.L$3 = defaultRaise7;
                                userDataSourceImpl$getPortfolios$42.L$4 = collection;
                                userDataSourceImpl$getPortfolios$42.L$5 = SpillingKt.nullOutSpilledVariable(strArr4);
                                userDataSourceImpl$getPortfolios$42.L$6 = strArr5;
                                userDataSourceImpl$getPortfolios$42.L$7 = arrayList;
                                userDataSourceImpl$getPortfolios$42.L$8 = SpillingKt.nullOutSpilledVariable(str7);
                                userDataSourceImpl$getPortfolios$42.L$9 = SpillingKt.nullOutSpilledVariable(str7);
                                userDataSourceImpl$getPortfolios$42.L$10 = defaultRaise7;
                                userDataSourceImpl$getPortfolios$42.I$0 = i10;
                                userDataSourceImpl$getPortfolios$42.I$1 = i8;
                                userDataSourceImpl$getPortfolios$42.I$2 = i7;
                                userDataSourceImpl$getPortfolios$42.I$3 = i6;
                                userDataSourceImpl$getPortfolios$42.I$4 = i9;
                                userDataSourceImpl$getPortfolios$42.I$5 = i12;
                                userDataSourceImpl$getPortfolios$42.I$6 = i11;
                                userDataSourceImpl$getPortfolios$42.I$7 = length;
                                userDataSourceImpl$getPortfolios$42.I$8 = 0;
                                userDataSourceImpl$getPortfolios$42.label = 2;
                                Object portfolios2 = getPortfolios(str7, userDataSourceImpl$getPortfolios$42);
                                obj4 = obj5;
                                if (portfolios2 == obj4) {
                                    return obj4;
                                }
                                strArr8 = strArr3;
                                str6 = str3;
                                i24 = i8;
                                strArr9 = strArr4;
                                obj3 = portfolios2;
                                raise = defaultRaise7;
                                i23 = i7;
                                i22 = i10;
                                collection3 = collection;
                                CollectionsKt.addAll(arrayList, (Iterable) raise.bind((Either) obj3));
                                i11++;
                                str3 = str6;
                                collection = collection3;
                                i10 = i22;
                                i8 = i24;
                                strArr3 = strArr8;
                                strArr4 = strArr9;
                                i7 = i23;
                                coroutine_suspended = obj4;
                                if (i11 >= length) {
                                    List plus = CollectionsKt.plus(collection, (Iterable) arrayList);
                                    defaultRaise2.complete();
                                    return new Either.Right(plus);
                                }
                            }
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise3 = defaultRaise2;
                            defaultRaise3.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    Collection collection4 = (Collection) defaultRaise5.bind((Either) obj);
                    arrayList = new ArrayList();
                    length = strArr2.length;
                    strArr3 = strArr2;
                    strArr4 = strArr3;
                    i6 = i2;
                    str3 = str2;
                    i7 = i3;
                    i8 = i4;
                    defaultRaise7 = defaultRaise6;
                    defaultRaise2 = defaultRaise4;
                    i9 = 0;
                    strArr5 = strArr4;
                    userDataSourceImpl$getPortfolios$42 = userDataSourceImpl$getPortfolios$4;
                    i10 = i5;
                    collection = collection4;
                    i11 = 0;
                    i12 = 0;
                    if (i11 >= length) {
                    }
                }
            }
            if (i != 0) {
            }
            Collection collection42 = (Collection) defaultRaise5.bind((Either) obj);
            arrayList = new ArrayList();
            length = strArr2.length;
            strArr3 = strArr2;
            strArr4 = strArr3;
            i6 = i2;
            str3 = str2;
            i7 = i3;
            i8 = i4;
            defaultRaise7 = defaultRaise6;
            defaultRaise2 = defaultRaise4;
            i9 = 0;
            strArr5 = strArr4;
            userDataSourceImpl$getPortfolios$42 = userDataSourceImpl$getPortfolios$4;
            i10 = i5;
            collection = collection42;
            i11 = 0;
            i12 = 0;
            if (i11 >= length) {
            }
        } catch (RaiseCancellationException e3) {
            e = e3;
            defaultRaise2 = defaultRaise;
        } catch (Throwable th3) {
            th = th3;
        }
        userDataSourceImpl$getPortfolios$4 = new UserDataSourceImpl$getPortfolios$4(this, continuation);
        Object obj22 = userDataSourceImpl$getPortfolios$4.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolios$4.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0145 A[Catch: all -> 0x01d9, RaiseCancellationException -> 0x01dd, TryCatch #4 {RaiseCancellationException -> 0x01dd, all -> 0x01d9, blocks: (B:15:0x01bc, B:16:0x013f, B:18:0x0145, B:23:0x01df), top: B:14:0x01bc }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01df A[Catch: all -> 0x01d9, RaiseCancellationException -> 0x01dd, TRY_LEAVE, TryCatch #4 {RaiseCancellationException -> 0x01dd, all -> 0x01d9, blocks: (B:15:0x01bc, B:16:0x013f, B:18:0x0145, B:23:0x01df), top: B:14:0x01bc }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v31, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r14v6, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x01aa -> B:14:0x01bc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getPortfolios(PortfolioTypeEntity portfolioTypeEntity, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation) {
        UserDataSourceImpl$getPortfolios$6 userDataSourceImpl$getPortfolios$6;
        int i;
        PortfolioTypeEntity portfolioTypeEntity2;
        Object obj;
        Either either;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        ArrayList arrayList;
        Iterator it;
        PortfolioTypeEntity portfolioTypeEntity3;
        Either either2;
        List list;
        ArrayList arrayList2;
        Object obj2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        UserDataSourceImpl$getPortfolios$6 userDataSourceImpl$getPortfolios$62;
        DefaultRaise defaultRaise3;
        int i9;
        Object obj3;
        int i10;
        DefaultRaise defaultRaise4;
        int i11;
        int i12;
        ArrayList arrayList3;
        UserDataSourceImpl userDataSourceImpl = this;
        if (continuation instanceof UserDataSourceImpl$getPortfolios$6) {
            userDataSourceImpl$getPortfolios$6 = (UserDataSourceImpl$getPortfolios$6) continuation;
            if ((userDataSourceImpl$getPortfolios$6.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolios$6.label -= Integer.MIN_VALUE;
                Object obj4 = userDataSourceImpl$getPortfolios$6.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolios$6.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj4);
                    portfolioTypeEntity2 = portfolioTypeEntity;
                    userDataSourceImpl$getPortfolios$6.L$0 = portfolioTypeEntity2;
                    userDataSourceImpl$getPortfolios$6.label = 1;
                    Object accounts = userDataSourceImpl.getAccounts(userDataSourceImpl$getPortfolios$6);
                    if (accounts != coroutine_suspended) {
                        obj = accounts;
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    obj = obj4;
                    portfolioTypeEntity2 = (PortfolioTypeEntity) userDataSourceImpl$getPortfolios$6.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = userDataSourceImpl$getPortfolios$6.I$8;
                    int i14 = userDataSourceImpl$getPortfolios$6.I$7;
                    int i15 = userDataSourceImpl$getPortfolios$6.I$6;
                    int i16 = userDataSourceImpl$getPortfolios$6.I$5;
                    int i17 = userDataSourceImpl$getPortfolios$6.I$4;
                    int i18 = userDataSourceImpl$getPortfolios$6.I$3;
                    int i19 = userDataSourceImpl$getPortfolios$6.I$2;
                    int i20 = userDataSourceImpl$getPortfolios$6.I$1;
                    int i21 = userDataSourceImpl$getPortfolios$6.I$0;
                    ?? r14 = (Raise) userDataSourceImpl$getPortfolios$6.L$12;
                    ?? r15 = (Collection) userDataSourceImpl$getPortfolios$6.L$11;
                    Object obj5 = userDataSourceImpl$getPortfolios$6.L$9;
                    Iterator it2 = (Iterator) userDataSourceImpl$getPortfolios$6.L$8;
                    ?? r7 = (Collection) userDataSourceImpl$getPortfolios$6.L$7;
                    Object obj6 = obj4;
                    Object obj7 = (Iterable) userDataSourceImpl$getPortfolios$6.L$6;
                    ?? r0 = (Iterable) userDataSourceImpl$getPortfolios$6.L$5;
                    ?? r02 = (Raise) userDataSourceImpl$getPortfolios$6.L$4;
                    defaultRaise = (DefaultRaise) userDataSourceImpl$getPortfolios$6.L$3;
                    List list2 = (List) userDataSourceImpl$getPortfolios$6.L$2;
                    Either either3 = (Either) userDataSourceImpl$getPortfolios$6.L$1;
                    PortfolioTypeEntity portfolioTypeEntity4 = (PortfolioTypeEntity) userDataSourceImpl$getPortfolios$6.L$0;
                    try {
                        ResultKt.throwOnFailure(obj6);
                        obj3 = obj7;
                        portfolioTypeEntity3 = portfolioTypeEntity4;
                        arrayList3 = r15;
                        defaultRaise4 = r14;
                        i12 = i18;
                        it = it2;
                        defaultRaise2 = defaultRaise;
                        userDataSourceImpl$getPortfolios$62 = userDataSourceImpl$getPortfolios$6;
                        defaultRaise3 = r02;
                        i10 = i20;
                        i5 = i17;
                        arrayList = r0;
                        i11 = i19;
                        i4 = i16;
                        i3 = i15;
                        i9 = i14;
                        arrayList2 = r7;
                    } catch (RaiseCancellationException e) {
                        e = e;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                    try {
                        arrayList3.add((List) defaultRaise4.bind((Either) obj6));
                        userDataSourceImpl = this;
                        i2 = i21;
                        i6 = i12;
                        i7 = i11;
                        i8 = i10;
                        obj2 = obj3;
                        list = list2;
                        either2 = either3;
                        if (it.hasNext()) {
                            Object next = it.next();
                            AccountEntity accountEntity = (AccountEntity) next;
                            ArrayList arrayList4 = arrayList;
                            String id = accountEntity.getId();
                            userDataSourceImpl$getPortfolios$62.L$0 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntity3);
                            userDataSourceImpl$getPortfolios$62.L$1 = SpillingKt.nullOutSpilledVariable(either2);
                            userDataSourceImpl$getPortfolios$62.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            userDataSourceImpl$getPortfolios$62.L$3 = defaultRaise2;
                            userDataSourceImpl$getPortfolios$62.L$4 = defaultRaise3;
                            userDataSourceImpl$getPortfolios$62.L$5 = SpillingKt.nullOutSpilledVariable(arrayList4);
                            userDataSourceImpl$getPortfolios$62.L$6 = SpillingKt.nullOutSpilledVariable(obj2);
                            userDataSourceImpl$getPortfolios$62.L$7 = arrayList2;
                            userDataSourceImpl$getPortfolios$62.L$8 = it;
                            userDataSourceImpl$getPortfolios$62.L$9 = SpillingKt.nullOutSpilledVariable(next);
                            userDataSourceImpl$getPortfolios$62.L$10 = SpillingKt.nullOutSpilledVariable(accountEntity);
                            userDataSourceImpl$getPortfolios$62.L$11 = arrayList2;
                            userDataSourceImpl$getPortfolios$62.L$12 = defaultRaise3;
                            userDataSourceImpl$getPortfolios$62.I$0 = i2;
                            userDataSourceImpl$getPortfolios$62.I$1 = i8;
                            userDataSourceImpl$getPortfolios$62.I$2 = i7;
                            userDataSourceImpl$getPortfolios$62.I$3 = i6;
                            userDataSourceImpl$getPortfolios$62.I$4 = i5;
                            userDataSourceImpl$getPortfolios$62.I$5 = i4;
                            userDataSourceImpl$getPortfolios$62.I$6 = i3;
                            userDataSourceImpl$getPortfolios$62.I$7 = i9;
                            userDataSourceImpl$getPortfolios$62.I$8 = 0;
                            userDataSourceImpl$getPortfolios$62.label = 2;
                            Object portfolios = userDataSourceImpl.getPortfolios(id, userDataSourceImpl$getPortfolios$62);
                            coroutine_suspended = coroutine_suspended;
                            if (portfolios != coroutine_suspended) {
                                obj3 = obj2;
                                list2 = list;
                                obj6 = portfolios;
                                i10 = i8;
                                arrayList = arrayList4;
                                defaultRaise4 = defaultRaise3;
                                either3 = either2;
                                i11 = i7;
                                i12 = i6;
                                i21 = i2;
                                arrayList3 = arrayList2;
                                arrayList3.add((List) defaultRaise4.bind((Either) obj6));
                                userDataSourceImpl = this;
                                i2 = i21;
                                i6 = i12;
                                i7 = i11;
                                i8 = i10;
                                obj2 = obj3;
                                list = list2;
                                either2 = either3;
                                if (it.hasNext()) {
                                    List flatten = IterableKt.flatten(arrayList2);
                                    defaultRaise2.complete();
                                    return new Either.Right(flatten);
                                }
                            }
                            return coroutine_suspended;
                        }
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise = defaultRaise2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                either = (Either) obj;
                if (either instanceof Either.Right) {
                    if (either instanceof Either.Left) {
                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
                List list3 = (List) ((Either.Right) either).getValue();
                DefaultRaise defaultRaise5 = new DefaultRaise(false);
                try {
                    DefaultRaise defaultRaise6 = defaultRaise5;
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj8 : list3) {
                        if (((AccountEntity) obj8).getProduct().getInvestmentType() == portfolioTypeEntity2) {
                            arrayList5.add(obj8);
                        }
                    }
                    arrayList = arrayList5;
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    it = arrayList.iterator();
                    portfolioTypeEntity3 = portfolioTypeEntity2;
                    either2 = either;
                    list = list3;
                    defaultRaise2 = defaultRaise5;
                    arrayList2 = arrayList6;
                    obj2 = arrayList;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                    i6 = 0;
                    i7 = 0;
                    i8 = 0;
                    userDataSourceImpl$getPortfolios$62 = userDataSourceImpl$getPortfolios$6;
                    defaultRaise3 = defaultRaise6;
                    i9 = 0;
                    if (it.hasNext()) {
                    }
                } catch (RaiseCancellationException e3) {
                    e = e3;
                    defaultRaise2 = defaultRaise5;
                    defaultRaise2.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                } catch (Throwable th3) {
                    th = th3;
                    defaultRaise = defaultRaise5;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
        }
        userDataSourceImpl$getPortfolios$6 = new UserDataSourceImpl$getPortfolios$6(userDataSourceImpl, continuation);
        Object obj42 = userDataSourceImpl$getPortfolios$6.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolios$6.label;
        if (i != 0) {
        }
        either = (Either) obj;
        if (either instanceof Either.Right) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00c7: MOVE (r7 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:54:0x00c7 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b5 A[Catch: all -> 0x01af, RaiseCancellationException -> 0x01b3, TRY_LEAVE, TryCatch #4 {RaiseCancellationException -> 0x01b3, all -> 0x01af, blocks: (B:15:0x018f, B:18:0x0134, B:23:0x01b5), top: B:14:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r0v31, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.moneyfarm.data.datasource.UserDataSourceImpl] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v13, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v7, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0181 -> B:14:0x018f). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolios(PortfolioTypeEntity portfolioTypeEntity, PortfolioTypeEntity[] portfolioTypeEntityArr, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation) {
        UserDataSourceImpl$getPortfolios$9 userDataSourceImpl$getPortfolios$9;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        PortfolioTypeEntity[] portfolioTypeEntityArr2;
        PortfolioTypeEntity portfolioTypeEntity2;
        DefaultRaise defaultRaise4;
        Object obj;
        DefaultRaise defaultRaise5;
        DefaultRaise defaultRaise6;
        int i2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList;
        int length;
        PortfolioTypeEntity[] portfolioTypeEntityArr3;
        PortfolioTypeEntity[] portfolioTypeEntityArr4;
        int i6;
        PortfolioTypeEntity portfolioTypeEntity3;
        int i7;
        int i8;
        DefaultRaise defaultRaise7;
        int i9;
        PortfolioTypeEntity[] portfolioTypeEntityArr5;
        UserDataSourceImpl$getPortfolios$9 userDataSourceImpl$getPortfolios$92;
        int i10;
        Collection collection;
        int i11;
        int i12;
        try {
            if (continuation instanceof UserDataSourceImpl$getPortfolios$9) {
                userDataSourceImpl$getPortfolios$9 = (UserDataSourceImpl$getPortfolios$9) continuation;
                if ((userDataSourceImpl$getPortfolios$9.label & Integer.MIN_VALUE) != 0) {
                    userDataSourceImpl$getPortfolios$9.label -= Integer.MIN_VALUE;
                    Object obj2 = userDataSourceImpl$getPortfolios$9.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = userDataSourceImpl$getPortfolios$9.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        DefaultRaise defaultRaise8 = new DefaultRaise(false);
                        try {
                            DefaultRaise defaultRaise9 = defaultRaise8;
                            userDataSourceImpl$getPortfolios$9.L$0 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntity);
                            portfolioTypeEntityArr2 = portfolioTypeEntityArr;
                            userDataSourceImpl$getPortfolios$9.L$1 = portfolioTypeEntityArr2;
                            userDataSourceImpl$getPortfolios$9.L$2 = defaultRaise8;
                            userDataSourceImpl$getPortfolios$9.L$3 = defaultRaise9;
                            userDataSourceImpl$getPortfolios$9.L$4 = defaultRaise9;
                            userDataSourceImpl$getPortfolios$9.I$0 = 0;
                            userDataSourceImpl$getPortfolios$9.I$1 = 0;
                            userDataSourceImpl$getPortfolios$9.I$2 = 0;
                            userDataSourceImpl$getPortfolios$9.I$3 = 0;
                            userDataSourceImpl$getPortfolios$9.label = 1;
                            portfolioTypeEntity2 = portfolioTypeEntity;
                            Object portfolios = getPortfolios(portfolioTypeEntity2, userDataSourceImpl$getPortfolios$9);
                            if (portfolios == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            defaultRaise4 = defaultRaise8;
                            obj = portfolios;
                            defaultRaise5 = defaultRaise9;
                            defaultRaise6 = defaultRaise5;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                            i5 = 0;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2 = defaultRaise8;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise3 = defaultRaise8;
                            defaultRaise3.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } else if (i == 1) {
                        obj = obj2;
                        int i13 = userDataSourceImpl$getPortfolios$9.I$3;
                        int i14 = userDataSourceImpl$getPortfolios$9.I$2;
                        int i15 = userDataSourceImpl$getPortfolios$9.I$1;
                        int i16 = userDataSourceImpl$getPortfolios$9.I$0;
                        ?? r7 = (Raise) userDataSourceImpl$getPortfolios$9.L$4;
                        ?? r8 = (Raise) userDataSourceImpl$getPortfolios$9.L$3;
                        defaultRaise4 = (DefaultRaise) userDataSourceImpl$getPortfolios$9.L$2;
                        PortfolioTypeEntity[] portfolioTypeEntityArr6 = (PortfolioTypeEntity[]) userDataSourceImpl$getPortfolios$9.L$1;
                        PortfolioTypeEntity portfolioTypeEntity4 = (PortfolioTypeEntity) userDataSourceImpl$getPortfolios$9.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i13;
                        portfolioTypeEntityArr2 = portfolioTypeEntityArr6;
                        defaultRaise5 = r7;
                        i4 = i15;
                        portfolioTypeEntity2 = portfolioTypeEntity4;
                        defaultRaise6 = r8;
                        i5 = i16;
                        i3 = i14;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i17 = userDataSourceImpl$getPortfolios$9.I$8;
                        int i18 = userDataSourceImpl$getPortfolios$9.I$7;
                        i11 = userDataSourceImpl$getPortfolios$9.I$6;
                        i12 = userDataSourceImpl$getPortfolios$9.I$5;
                        i9 = userDataSourceImpl$getPortfolios$9.I$4;
                        int i19 = userDataSourceImpl$getPortfolios$9.I$3;
                        int i20 = userDataSourceImpl$getPortfolios$9.I$2;
                        int i21 = userDataSourceImpl$getPortfolios$9.I$1;
                        int i22 = userDataSourceImpl$getPortfolios$9.I$0;
                        Raise raise = (Raise) userDataSourceImpl$getPortfolios$9.L$10;
                        ?? r5 = (Collection) userDataSourceImpl$getPortfolios$9.L$7;
                        portfolioTypeEntityArr5 = (PortfolioTypeEntity[]) userDataSourceImpl$getPortfolios$9.L$6;
                        PortfolioTypeEntity[] portfolioTypeEntityArr7 = (PortfolioTypeEntity[]) userDataSourceImpl$getPortfolios$9.L$5;
                        Object obj3 = obj2;
                        Collection collection2 = (Collection) userDataSourceImpl$getPortfolios$9.L$4;
                        ?? r0 = (Raise) userDataSourceImpl$getPortfolios$9.L$3;
                        DefaultRaise defaultRaise10 = (DefaultRaise) userDataSourceImpl$getPortfolios$9.L$2;
                        PortfolioTypeEntity[] portfolioTypeEntityArr8 = (PortfolioTypeEntity[]) userDataSourceImpl$getPortfolios$9.L$1;
                        PortfolioTypeEntity portfolioTypeEntity5 = (PortfolioTypeEntity) userDataSourceImpl$getPortfolios$9.L$0;
                        ResultKt.throwOnFailure(obj3);
                        Object obj4 = coroutine_suspended;
                        PortfolioTypeEntity[] portfolioTypeEntityArr9 = portfolioTypeEntityArr7;
                        int i23 = i20;
                        defaultRaise2 = defaultRaise10;
                        length = i18;
                        int i24 = i21;
                        userDataSourceImpl$getPortfolios$92 = userDataSourceImpl$getPortfolios$9;
                        i6 = i19;
                        Collection collection3 = collection2;
                        PortfolioTypeEntity portfolioTypeEntity6 = portfolioTypeEntity5;
                        arrayList = r5;
                        defaultRaise7 = r0;
                        try {
                            CollectionsKt.addAll(arrayList, (Iterable) raise.bind((Either) obj3));
                            i11++;
                            portfolioTypeEntity3 = portfolioTypeEntity6;
                            collection = collection3;
                            i10 = i22;
                            i8 = i24;
                            portfolioTypeEntityArr3 = portfolioTypeEntityArr8;
                            portfolioTypeEntityArr4 = portfolioTypeEntityArr9;
                            i7 = i23;
                            coroutine_suspended = obj4;
                            if (i11 >= length) {
                                Object obj5 = coroutine_suspended;
                                PortfolioTypeEntity portfolioTypeEntity7 = portfolioTypeEntityArr5[i11];
                                userDataSourceImpl$getPortfolios$92.L$0 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntity3);
                                userDataSourceImpl$getPortfolios$92.L$1 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntityArr3);
                                userDataSourceImpl$getPortfolios$92.L$2 = defaultRaise2;
                                userDataSourceImpl$getPortfolios$92.L$3 = defaultRaise7;
                                userDataSourceImpl$getPortfolios$92.L$4 = collection;
                                userDataSourceImpl$getPortfolios$92.L$5 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntityArr4);
                                userDataSourceImpl$getPortfolios$92.L$6 = portfolioTypeEntityArr5;
                                userDataSourceImpl$getPortfolios$92.L$7 = arrayList;
                                userDataSourceImpl$getPortfolios$92.L$8 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntity7);
                                userDataSourceImpl$getPortfolios$92.L$9 = SpillingKt.nullOutSpilledVariable(portfolioTypeEntity7);
                                userDataSourceImpl$getPortfolios$92.L$10 = defaultRaise7;
                                userDataSourceImpl$getPortfolios$92.I$0 = i10;
                                userDataSourceImpl$getPortfolios$92.I$1 = i8;
                                userDataSourceImpl$getPortfolios$92.I$2 = i7;
                                userDataSourceImpl$getPortfolios$92.I$3 = i6;
                                userDataSourceImpl$getPortfolios$92.I$4 = i9;
                                userDataSourceImpl$getPortfolios$92.I$5 = i12;
                                userDataSourceImpl$getPortfolios$92.I$6 = i11;
                                userDataSourceImpl$getPortfolios$92.I$7 = length;
                                userDataSourceImpl$getPortfolios$92.I$8 = 0;
                                userDataSourceImpl$getPortfolios$92.label = 2;
                                Object portfolios2 = getPortfolios(portfolioTypeEntity7, userDataSourceImpl$getPortfolios$92);
                                obj4 = obj5;
                                if (portfolios2 == obj4) {
                                    return obj4;
                                }
                                portfolioTypeEntityArr8 = portfolioTypeEntityArr3;
                                portfolioTypeEntity6 = portfolioTypeEntity3;
                                i24 = i8;
                                portfolioTypeEntityArr9 = portfolioTypeEntityArr4;
                                obj3 = portfolios2;
                                raise = defaultRaise7;
                                i23 = i7;
                                i22 = i10;
                                collection3 = collection;
                                CollectionsKt.addAll(arrayList, (Iterable) raise.bind((Either) obj3));
                                i11++;
                                portfolioTypeEntity3 = portfolioTypeEntity6;
                                collection = collection3;
                                i10 = i22;
                                i8 = i24;
                                portfolioTypeEntityArr3 = portfolioTypeEntityArr8;
                                portfolioTypeEntityArr4 = portfolioTypeEntityArr9;
                                i7 = i23;
                                coroutine_suspended = obj4;
                                if (i11 >= length) {
                                    List plus = CollectionsKt.plus(collection, (Iterable) arrayList);
                                    defaultRaise2.complete();
                                    return new Either.Right(plus);
                                }
                            }
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th2) {
                            th = th2;
                            defaultRaise3 = defaultRaise2;
                            defaultRaise3.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    Collection collection4 = (Collection) defaultRaise5.bind((Either) obj);
                    arrayList = new ArrayList();
                    length = portfolioTypeEntityArr2.length;
                    portfolioTypeEntityArr3 = portfolioTypeEntityArr2;
                    portfolioTypeEntityArr4 = portfolioTypeEntityArr3;
                    i6 = i2;
                    portfolioTypeEntity3 = portfolioTypeEntity2;
                    i7 = i3;
                    i8 = i4;
                    defaultRaise7 = defaultRaise6;
                    defaultRaise2 = defaultRaise4;
                    i9 = 0;
                    portfolioTypeEntityArr5 = portfolioTypeEntityArr4;
                    userDataSourceImpl$getPortfolios$92 = userDataSourceImpl$getPortfolios$9;
                    i10 = i5;
                    collection = collection4;
                    i11 = 0;
                    i12 = 0;
                    if (i11 >= length) {
                    }
                }
            }
            if (i != 0) {
            }
            Collection collection42 = (Collection) defaultRaise5.bind((Either) obj);
            arrayList = new ArrayList();
            length = portfolioTypeEntityArr2.length;
            portfolioTypeEntityArr3 = portfolioTypeEntityArr2;
            portfolioTypeEntityArr4 = portfolioTypeEntityArr3;
            i6 = i2;
            portfolioTypeEntity3 = portfolioTypeEntity2;
            i7 = i3;
            i8 = i4;
            defaultRaise7 = defaultRaise6;
            defaultRaise2 = defaultRaise4;
            i9 = 0;
            portfolioTypeEntityArr5 = portfolioTypeEntityArr4;
            userDataSourceImpl$getPortfolios$92 = userDataSourceImpl$getPortfolios$9;
            i10 = i5;
            collection = collection42;
            i11 = 0;
            i12 = 0;
            if (i11 >= length) {
            }
        } catch (RaiseCancellationException e3) {
            e = e3;
            defaultRaise2 = defaultRaise;
        } catch (Throwable th3) {
            th = th3;
        }
        userDataSourceImpl$getPortfolios$9 = new UserDataSourceImpl$getPortfolios$9(this, continuation);
        Object obj22 = userDataSourceImpl$getPortfolios$9.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolios$9.label;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b6, code lost:
    
        if (r0 == r3) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00fe A[Catch: all -> 0x018d, RaiseCancellationException -> 0x0191, TryCatch #5 {RaiseCancellationException -> 0x0191, all -> 0x018d, blocks: (B:15:0x0171, B:16:0x00f8, B:18:0x00fe, B:23:0x0193), top: B:14:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0193 A[Catch: all -> 0x018d, RaiseCancellationException -> 0x0191, TRY_LEAVE, TryCatch #5 {RaiseCancellationException -> 0x0191, all -> 0x018d, blocks: (B:15:0x0171, B:16:0x00f8, B:18:0x00fe, B:23:0x0193), top: B:14:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r0v30, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x015d -> B:14:0x0171). Please report as a decompilation issue!!! */
    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolios(Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>> continuation) {
        UserDataSourceImpl$getPortfolios$11 userDataSourceImpl$getPortfolios$11;
        int i;
        Either either;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        List list;
        Iterator it;
        Either either2;
        List list2;
        DefaultRaise defaultRaise3;
        Object obj;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        UserDataSourceImpl$getPortfolios$11 userDataSourceImpl$getPortfolios$112;
        ArrayList arrayList;
        int i9;
        UserDataSourceImpl userDataSourceImpl = this;
        if (continuation instanceof UserDataSourceImpl$getPortfolios$11) {
            userDataSourceImpl$getPortfolios$11 = (UserDataSourceImpl$getPortfolios$11) continuation;
            if ((userDataSourceImpl$getPortfolios$11.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolios$11.label -= Integer.MIN_VALUE;
                Object obj2 = userDataSourceImpl$getPortfolios$11.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolios$11.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    userDataSourceImpl$getPortfolios$11.label = 1;
                    obj2 = userDataSourceImpl.getAccounts(userDataSourceImpl$getPortfolios$11);
                } else if (i == 1) {
                    ResultKt.throwOnFailure(obj2);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i10 = userDataSourceImpl$getPortfolios$11.I$8;
                    int i11 = userDataSourceImpl$getPortfolios$11.I$7;
                    int i12 = userDataSourceImpl$getPortfolios$11.I$6;
                    int i13 = userDataSourceImpl$getPortfolios$11.I$5;
                    int i14 = userDataSourceImpl$getPortfolios$11.I$4;
                    int i15 = userDataSourceImpl$getPortfolios$11.I$3;
                    int i16 = userDataSourceImpl$getPortfolios$11.I$2;
                    int i17 = userDataSourceImpl$getPortfolios$11.I$1;
                    int i18 = userDataSourceImpl$getPortfolios$11.I$0;
                    Raise raise = (Raise) userDataSourceImpl$getPortfolios$11.L$11;
                    ?? r15 = (Collection) userDataSourceImpl$getPortfolios$11.L$10;
                    Object obj3 = userDataSourceImpl$getPortfolios$11.L$8;
                    Iterator it2 = (Iterator) userDataSourceImpl$getPortfolios$11.L$7;
                    ?? r7 = (Collection) userDataSourceImpl$getPortfolios$11.L$6;
                    Object obj4 = obj2;
                    Object obj5 = (Iterable) userDataSourceImpl$getPortfolios$11.L$5;
                    ?? r0 = (Iterable) userDataSourceImpl$getPortfolios$11.L$4;
                    DefaultRaise defaultRaise4 = (Raise) userDataSourceImpl$getPortfolios$11.L$3;
                    defaultRaise = (DefaultRaise) userDataSourceImpl$getPortfolios$11.L$2;
                    List list3 = (List) userDataSourceImpl$getPortfolios$11.L$1;
                    Either either3 = (Either) userDataSourceImpl$getPortfolios$11.L$0;
                    try {
                        ResultKt.throwOnFailure(obj4);
                        Either either4 = either3;
                        ArrayList arrayList2 = r15;
                        int i19 = i17;
                        i5 = i15;
                        i3 = i13;
                        i9 = i12;
                        i2 = i11;
                        defaultRaise2 = defaultRaise;
                        Object obj6 = obj5;
                        int i20 = i18;
                        i6 = i16;
                        i4 = i14;
                        it = it2;
                        userDataSourceImpl$getPortfolios$112 = userDataSourceImpl$getPortfolios$11;
                        arrayList = r7;
                        list = r0;
                        try {
                            arrayList2.add((List) raise.bind((Either) obj4));
                            userDataSourceImpl = this;
                            i7 = i19;
                            i8 = i20;
                            either2 = either4;
                            defaultRaise3 = defaultRaise4;
                            obj = obj6;
                            list2 = list3;
                            if (it.hasNext()) {
                                Object next = it.next();
                                AccountEntity accountEntity = (AccountEntity) next;
                                List list4 = list;
                                String id = accountEntity.getId();
                                userDataSourceImpl$getPortfolios$112.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                                userDataSourceImpl$getPortfolios$112.L$1 = SpillingKt.nullOutSpilledVariable(list2);
                                userDataSourceImpl$getPortfolios$112.L$2 = defaultRaise2;
                                userDataSourceImpl$getPortfolios$112.L$3 = defaultRaise3;
                                userDataSourceImpl$getPortfolios$112.L$4 = SpillingKt.nullOutSpilledVariable(list4);
                                userDataSourceImpl$getPortfolios$112.L$5 = SpillingKt.nullOutSpilledVariable(obj);
                                userDataSourceImpl$getPortfolios$112.L$6 = arrayList;
                                userDataSourceImpl$getPortfolios$112.L$7 = it;
                                userDataSourceImpl$getPortfolios$112.L$8 = SpillingKt.nullOutSpilledVariable(next);
                                userDataSourceImpl$getPortfolios$112.L$9 = SpillingKt.nullOutSpilledVariable(accountEntity);
                                userDataSourceImpl$getPortfolios$112.L$10 = arrayList;
                                userDataSourceImpl$getPortfolios$112.L$11 = defaultRaise3;
                                userDataSourceImpl$getPortfolios$112.I$0 = i8;
                                userDataSourceImpl$getPortfolios$112.I$1 = i7;
                                userDataSourceImpl$getPortfolios$112.I$2 = i6;
                                userDataSourceImpl$getPortfolios$112.I$3 = i5;
                                userDataSourceImpl$getPortfolios$112.I$4 = i4;
                                userDataSourceImpl$getPortfolios$112.I$5 = i3;
                                userDataSourceImpl$getPortfolios$112.I$6 = i9;
                                userDataSourceImpl$getPortfolios$112.I$7 = i2;
                                userDataSourceImpl$getPortfolios$112.I$8 = 0;
                                userDataSourceImpl$getPortfolios$112.label = 2;
                                Object portfolios = userDataSourceImpl.getPortfolios(id, userDataSourceImpl$getPortfolios$112);
                                coroutine_suspended = coroutine_suspended;
                                if (portfolios != coroutine_suspended) {
                                    Either either5 = either2;
                                    obj4 = portfolios;
                                    list = list4;
                                    list3 = list2;
                                    either4 = either5;
                                    defaultRaise4 = defaultRaise3;
                                    obj6 = obj;
                                    arrayList2 = arrayList;
                                    i20 = i8;
                                    i19 = i7;
                                    raise = defaultRaise4;
                                    arrayList2.add((List) raise.bind((Either) obj4));
                                    userDataSourceImpl = this;
                                    i7 = i19;
                                    i8 = i20;
                                    either2 = either4;
                                    defaultRaise3 = defaultRaise4;
                                    obj = obj6;
                                    list2 = list3;
                                    if (it.hasNext()) {
                                        List flatten = IterableKt.flatten(arrayList);
                                        defaultRaise2.complete();
                                        return new Either.Right(flatten);
                                    }
                                }
                                return coroutine_suspended;
                            }
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise2;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                either = (Either) obj2;
                if (!(either instanceof Either.Right)) {
                    List list5 = (List) ((Either.Right) either).getValue();
                    DefaultRaise defaultRaise5 = new DefaultRaise(false);
                    try {
                        DefaultRaise defaultRaise6 = defaultRaise5;
                        list = list5;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        it = list.iterator();
                        either2 = either;
                        list2 = list5;
                        defaultRaise2 = defaultRaise5;
                        defaultRaise3 = defaultRaise6;
                        obj = list;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        userDataSourceImpl$getPortfolios$112 = userDataSourceImpl$getPortfolios$11;
                        arrayList = arrayList3;
                        i9 = 0;
                        if (it.hasNext()) {
                        }
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise2 = defaultRaise5;
                        defaultRaise2.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                    } catch (Throwable th3) {
                        th = th3;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                } else {
                    if (either instanceof Either.Left) {
                        return new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        userDataSourceImpl$getPortfolios$11 = new UserDataSourceImpl$getPortfolios$11(userDataSourceImpl, continuation);
        Object obj22 = userDataSourceImpl$getPortfolios$11.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolios$11.label;
        if (i != 0) {
        }
        either = (Either) obj22;
        if (!(either instanceof Either.Right)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object renamePortfolio(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        UserDataSourceImpl$renamePortfolio$1 userDataSourceImpl$renamePortfolio$1;
        int i;
        Either either;
        Object obj;
        if (continuation instanceof UserDataSourceImpl$renamePortfolio$1) {
            userDataSourceImpl$renamePortfolio$1 = (UserDataSourceImpl$renamePortfolio$1) continuation;
            if ((userDataSourceImpl$renamePortfolio$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$renamePortfolio$1.label -= Integer.MIN_VALUE;
                Object obj2 = userDataSourceImpl$renamePortfolio$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$renamePortfolio$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$renamePortfolio$1.L$0 = str;
                    userDataSourceImpl$renamePortfolio$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    userDataSourceImpl$renamePortfolio$1.label = 1;
                    obj2 = portfolioRepository.renamePortfolio(str, str2, userDataSourceImpl$renamePortfolio$1);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$renamePortfolio$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                either = (Either) obj2;
                if (either.isRight()) {
                    Iterator<T> it = this.cachedAccountEntities.values().iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) obj).getPortfolioPreviews();
                        if (!(portfolioPreviews instanceof Collection) || !portfolioPreviews.isEmpty()) {
                            Iterator<T> it2 = portfolioPreviews.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((AccountEntity.PortfolioPreview) it2.next()).getId(), str)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    AccountEntity accountEntity = (AccountEntity) obj;
                    if (accountEntity != null) {
                        clearAccount(accountEntity.getId());
                        clearPortfolio(str);
                    }
                }
                return either;
            }
        }
        userDataSourceImpl$renamePortfolio$1 = new UserDataSourceImpl$renamePortfolio$1(this, continuation);
        Object obj22 = userDataSourceImpl$renamePortfolio$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$renamePortfolio$1.label;
        if (i != 0) {
        }
        either = (Either) obj22;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object closePortfolio(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        UserDataSourceImpl$closePortfolio$1 userDataSourceImpl$closePortfolio$1;
        int i;
        Either either;
        Object obj;
        if (continuation instanceof UserDataSourceImpl$closePortfolio$1) {
            userDataSourceImpl$closePortfolio$1 = (UserDataSourceImpl$closePortfolio$1) continuation;
            if ((userDataSourceImpl$closePortfolio$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$closePortfolio$1.label -= Integer.MIN_VALUE;
                Object obj2 = userDataSourceImpl$closePortfolio$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$closePortfolio$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$closePortfolio$1.L$0 = str;
                    userDataSourceImpl$closePortfolio$1.label = 1;
                    obj2 = portfolioRepository.closePortfolio(str, userDataSourceImpl$closePortfolio$1);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$closePortfolio$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                either = (Either) obj2;
                if (either.isRight()) {
                    Iterator<T> it = this.cachedAccountEntities.values().iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) obj).getPortfolioPreviews();
                        if (!(portfolioPreviews instanceof Collection) || !portfolioPreviews.isEmpty()) {
                            Iterator<T> it2 = portfolioPreviews.iterator();
                            while (it2.hasNext()) {
                                if (Intrinsics.areEqual(((AccountEntity.PortfolioPreview) it2.next()).getId(), str)) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    AccountEntity accountEntity = (AccountEntity) obj;
                    if (accountEntity != null) {
                        clearAccount(accountEntity.getId());
                    }
                    clearPortfolio(str);
                }
                return either;
            }
        }
        userDataSourceImpl$closePortfolio$1 = new UserDataSourceImpl$closePortfolio$1(this, continuation);
        Object obj22 = userDataSourceImpl$closePortfolio$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$closePortfolio$1.label;
        if (i != 0) {
        }
        either = (Either) obj22;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getDisinvestmentRequests(String str, PortfolioDisinvestmentRequestEntity.Status status, CachePolicy cachePolicy, Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDisinvestmentRequestEntity>>> continuation) {
        UserDataSourceImpl$getDisinvestmentRequests$1 userDataSourceImpl$getDisinvestmentRequests$1;
        int i;
        List<PortfolioDisinvestmentRequestEntity> list;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getDisinvestmentRequests$1) {
            userDataSourceImpl$getDisinvestmentRequests$1 = (UserDataSourceImpl$getDisinvestmentRequests$1) continuation;
            if ((userDataSourceImpl$getDisinvestmentRequests$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getDisinvestmentRequests$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getDisinvestmentRequests$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getDisinvestmentRequests$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Map<PortfolioDisinvestmentRequestEntity.Status, List<PortfolioDisinvestmentRequestEntity>> map = this.cachedDisinvestmentRequestEntities.get(str);
                    if (map != null && (list = map.get(status)) != null) {
                        return new Either.Right(list);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    CachePolicy.Never never = CachePolicy.Never.INSTANCE;
                    userDataSourceImpl$getDisinvestmentRequests$1.L$0 = str;
                    userDataSourceImpl$getDisinvestmentRequests$1.L$1 = status;
                    userDataSourceImpl$getDisinvestmentRequests$1.L$2 = SpillingKt.nullOutSpilledVariable(cachePolicy);
                    userDataSourceImpl$getDisinvestmentRequests$1.label = 1;
                    obj = portfolioRepository.getDisinvestmentRequests(str, status, never, userDataSourceImpl$getDisinvestmentRequests$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    status = (PortfolioDisinvestmentRequestEntity.Status) userDataSourceImpl$getDisinvestmentRequests$1.L$1;
                    str = (String) userDataSourceImpl$getDisinvestmentRequests$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    List<PortfolioDisinvestmentRequestEntity> list2 = (List) ((Either.Right) either).getValue();
                    Map<String, Map<PortfolioDisinvestmentRequestEntity.Status, List<PortfolioDisinvestmentRequestEntity>>> map2 = this.cachedDisinvestmentRequestEntities;
                    LinkedHashMap linkedHashMap = map2.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(status, list2);
                    map2.put(str, linkedHashMap);
                }
                return either;
            }
        }
        userDataSourceImpl$getDisinvestmentRequests$1 = new UserDataSourceImpl$getDisinvestmentRequests$1(this, continuation);
        Object obj2 = userDataSourceImpl$getDisinvestmentRequests$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getDisinvestmentRequests$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object createDisinvestmentRequests(String str, double d, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDisinvestmentRequestEntity>> continuation) {
        return this.portfolioRepository.createDisinvestmentRequests(str, d, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object cancelDisinvestmentRequest(String str, String str2, Continuation<? super Either<? extends MfErrorEntity, ? extends PortfolioDisinvestmentRequestEntity>> continuation) {
        UserDataSourceImpl$cancelDisinvestmentRequest$1 userDataSourceImpl$cancelDisinvestmentRequest$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$cancelDisinvestmentRequest$1) {
            userDataSourceImpl$cancelDisinvestmentRequest$1 = (UserDataSourceImpl$cancelDisinvestmentRequest$1) continuation;
            if ((userDataSourceImpl$cancelDisinvestmentRequest$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$cancelDisinvestmentRequest$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$cancelDisinvestmentRequest$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$cancelDisinvestmentRequest$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$cancelDisinvestmentRequest$1.L$0 = str;
                    userDataSourceImpl$cancelDisinvestmentRequest$1.L$1 = str2;
                    userDataSourceImpl$cancelDisinvestmentRequest$1.label = 1;
                    obj = portfolioRepository.cancelDisinvestmentRequest(str, str2, userDataSourceImpl$cancelDisinvestmentRequest$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) userDataSourceImpl$cancelDisinvestmentRequest$1.L$1;
                    str = (String) userDataSourceImpl$cancelDisinvestmentRequest$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    clearDisinvestmentRequest(str, str2);
                }
                return either;
            }
        }
        userDataSourceImpl$cancelDisinvestmentRequest$1 = new UserDataSourceImpl$cancelDisinvestmentRequest$1(this, continuation);
        Object obj2 = userDataSourceImpl$cancelDisinvestmentRequest$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$cancelDisinvestmentRequest$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioPerformances(String str, List<? extends PerformanceTypeEntity> list, List<? extends PortfolioPerformanceEntity.Period> list2, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioPerformanceEntity>>> continuation) {
        UserDataSourceImpl$getPortfolioPerformances$1 userDataSourceImpl$getPortfolioPerformances$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioPerformances$1) {
            userDataSourceImpl$getPortfolioPerformances$1 = (UserDataSourceImpl$getPortfolioPerformances$1) continuation;
            if ((userDataSourceImpl$getPortfolioPerformances$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioPerformances$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioPerformances$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioPerformances$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<PortfolioPerformanceEntity> cachedPortfolioPerformances = cachedPortfolioPerformances(str, list, list2);
                    if (cachedPortfolioPerformances != null) {
                        return new Either.Right(cachedPortfolioPerformances);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioPerformances$1.L$0 = str;
                    userDataSourceImpl$getPortfolioPerformances$1.L$1 = list;
                    userDataSourceImpl$getPortfolioPerformances$1.L$2 = list2;
                    userDataSourceImpl$getPortfolioPerformances$1.label = 1;
                    obj = portfolioRepository.getPortfolioPerformances(str, list, list2, userDataSourceImpl$getPortfolioPerformances$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) userDataSourceImpl$getPortfolioPerformances$1.L$2;
                    list = (List) userDataSourceImpl$getPortfolioPerformances$1.L$1;
                    str = (String) userDataSourceImpl$getPortfolioPerformances$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    List<PortfolioPerformanceEntity> list3 = (List) ((Either.Right) either).getValue();
                    Map<String, Map<String, List<PortfolioPerformanceEntity>>> map = this.cachedPerformancesEntities;
                    LinkedHashMap linkedHashMap = map.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(getPerformancesTypedKey(list, list2), list3);
                    map.put(str, linkedHashMap);
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioPerformances$1 = new UserDataSourceImpl$getPortfolioPerformances$1(this, continuation);
        Object obj2 = userDataSourceImpl$getPortfolioPerformances$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioPerformances$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioHistoricalMarketValueSeries(String str, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        UserDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1 userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1) {
            userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1 = (UserDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1) continuation;
            if ((userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    SeriesEntity cachedPortfolioHistoricalMarketValueSeries = cachedPortfolioHistoricalMarketValueSeries(str);
                    if (cachedPortfolioHistoricalMarketValueSeries != null) {
                        return new Either.Right(cachedPortfolioHistoricalMarketValueSeries);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.L$0 = str;
                    userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.label = 1;
                    obj = portfolioRepository.getPortfolioHistoricalMarketValueSeries(str, userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedHistoricalMarketValueSeriesEntities.put(str, (SeriesEntity) ((Either.Right) either).getValue());
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1 = new UserDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1(this, continuation);
        Object obj2 = userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioHistoricalMarketValueSeries$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioHistoricalNetContributionSeries(String str, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1 userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1) {
            userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1 = (UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1) continuation;
            if ((userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    SeriesEntity cachedPortfolioHistoricalNetContributionSeries = cachedPortfolioHistoricalNetContributionSeries(str);
                    if (cachedPortfolioHistoricalNetContributionSeries != null) {
                        return new Either.Right(cachedPortfolioHistoricalNetContributionSeries);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.L$0 = str;
                    userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.label = 1;
                    obj = portfolioRepository.getPortfolioHistoricalNetContributionSeries(str, userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedHistoricalNetContributionSeriesEntities.put(str, (SeriesEntity) ((Either.Right) either).getValue());
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1 = new UserDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1(this, continuation);
        Object obj2 = userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioHistoricalNetContributionSeries$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioHistoricalPerformanceSeries(String str, PerformanceSeriesType performanceSeriesType, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, SeriesEntity>> continuation) {
        UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1 userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1;
        int i;
        String str4;
        PerformanceSeriesType performanceSeriesType2;
        String str5;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1) {
            userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1 = (UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1) continuation;
            if ((userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1.label -= Integer.MIN_VALUE;
                UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1 userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12 = userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1;
                Object obj = userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    SeriesEntity cachedPortfolioHistoricalPerformanceSeries = cachedPortfolioHistoricalPerformanceSeries(str, performanceSeriesType, str2);
                    if (cachedPortfolioHistoricalPerformanceSeries != null) {
                        return new Either.Right(cachedPortfolioHistoricalPerformanceSeries);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$0 = str;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$1 = performanceSeriesType;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$2 = str2;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                    userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.label = 1;
                    obj = portfolioRepository.getPortfolioHistoricalPerformanceSeries(str, performanceSeriesType, str2, str3, userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = str;
                    performanceSeriesType2 = performanceSeriesType;
                    str5 = str2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$2;
                    performanceSeriesType2 = (PerformanceSeriesType) userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$1;
                    str4 = (String) userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    SeriesEntity seriesEntity = (SeriesEntity) ((Either.Right) either).getValue();
                    Map<String, Map<String, SeriesEntity>> map = this.cachedHistoricalPerformanceSeriesEntities;
                    LinkedHashMap linkedHashMap = map.get(str4);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(getPerformanceSeriesTypedKey(performanceSeriesType2, str5), seriesEntity);
                    map.put(str4, linkedHashMap);
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1 = new UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1(this, continuation);
        UserDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1 userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$122 = userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$1;
        Object obj2 = userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioHistoricalPerformanceSeries$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioHistoricalPerformanceTimeFramedSeries(String str, PerformanceSeriesType performanceSeriesType, PerformanceSeriesPerformanceType performanceSeriesPerformanceType, String str2, List<? extends TimeFramedSeriesEntity.Exclusion> list, Continuation<? super Either<? extends MfErrorEntity, TimeFramedSeriesEntity>> continuation) {
        UserDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1 userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1) {
            userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1 = (UserDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1) continuation;
            if ((userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1.label -= Integer.MIN_VALUE;
                UserDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1 userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12 = userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1;
                Object obj = userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    TimeFramedSeriesEntity cachedPortfolioHistoricalPerformanceTimeFramedSeries = cachedPortfolioHistoricalPerformanceTimeFramedSeries(str, performanceSeriesType, performanceSeriesPerformanceType, str2, list);
                    if (cachedPortfolioHistoricalPerformanceTimeFramedSeries != null) {
                        return new Either.Right(cachedPortfolioHistoricalPerformanceTimeFramedSeries);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$0 = str;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$1 = performanceSeriesType;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$2 = performanceSeriesPerformanceType;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$3 = str2;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$4 = list;
                    userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.label = 1;
                    obj = portfolioRepository.getPortfolioHistoricalPerformanceTimeFramedSeries(str, performanceSeriesType, performanceSeriesPerformanceType, str2, list, userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$4;
                    str2 = (String) userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$3;
                    performanceSeriesPerformanceType = (PerformanceSeriesPerformanceType) userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$2;
                    performanceSeriesType = (PerformanceSeriesType) userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$1;
                    str = (String) userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    TimeFramedSeriesEntity timeFramedSeriesEntity = (TimeFramedSeriesEntity) ((Either.Right) either).getValue();
                    Map<String, Map<String, TimeFramedSeriesEntity>> map = this.cachedHistoricalPerformanceTimeFramedSeriesEntities;
                    LinkedHashMap linkedHashMap = map.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(getPerformanceTimeFramedSeriesTypedKey(performanceSeriesType, performanceSeriesPerformanceType, str2, list), timeFramedSeriesEntity);
                    map.put(str, linkedHashMap);
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1 = new UserDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1(this, continuation);
        UserDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1 userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$122 = userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$1;
        Object obj2 = userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioHistoricalPerformanceTimeFramedSeries$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioHistoricalAnnualizedPerformances(String str, PerformanceTypeEntity performanceTypeEntity, List<? extends HistoricalAnnualizedPerformanceEntity.Period> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<HistoricalAnnualizedPerformanceEntity>>> continuation) {
        UserDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1 userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1) {
            userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1 = (UserDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1) continuation;
            if ((userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<HistoricalAnnualizedPerformanceEntity> cachedHistoricalAnnualizedPerformances = cachedHistoricalAnnualizedPerformances(str, performanceTypeEntity, list);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : cachedHistoricalAnnualizedPerformances) {
                        if (list.contains(((HistoricalAnnualizedPerformanceEntity) obj2).getPeriod())) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.size() != list.size()) {
                        cachedHistoricalAnnualizedPerformances = null;
                    }
                    Either.Right right = cachedHistoricalAnnualizedPerformances != null ? new Either.Right(cachedHistoricalAnnualizedPerformances) : null;
                    if (right != null) {
                        return right;
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    List mutableList = CollectionsKt.toMutableList((Collection) list);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : mutableList) {
                        HistoricalAnnualizedPerformanceEntity.Period period = (HistoricalAnnualizedPerformanceEntity.Period) obj3;
                        List<HistoricalAnnualizedPerformanceEntity> cachedHistoricalAnnualizedPerformances2 = cachedHistoricalAnnualizedPerformances(str, performanceTypeEntity, list);
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(cachedHistoricalAnnualizedPerformances2, 10));
                        Iterator<T> it = cachedHistoricalAnnualizedPerformances2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((HistoricalAnnualizedPerformanceEntity) it.next()).getPeriod());
                        }
                        if (!arrayList3.contains(period)) {
                            arrayList2.add(obj3);
                        }
                    }
                    userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.L$0 = str;
                    userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.L$1 = performanceTypeEntity;
                    userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.L$2 = list;
                    userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.label = 1;
                    obj = portfolioRepository.getPortfolioHistoricalAnnualizedPerformances(str, performanceTypeEntity, arrayList2, userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.L$2;
                    performanceTypeEntity = (PerformanceTypeEntity) userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.L$1;
                    str = (String) userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    List list2 = (List) ((Either.Right) either).getValue();
                    Map<String, Map<PerformanceTypeEntity, List<HistoricalAnnualizedPerformanceEntity>>> map = this.cachedHistoricalAnnualizedPerformancesEntities;
                    LinkedHashMap linkedHashMap = map.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    ArrayList arrayList4 = linkedHashMap.get(performanceTypeEntity);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add((HistoricalAnnualizedPerformanceEntity) it2.next());
                    }
                    linkedHashMap.put(performanceTypeEntity, arrayList4);
                    map.put(str, linkedHashMap);
                    cachedHistoricalAnnualizedPerformances(str, performanceTypeEntity, list);
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1 = new UserDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1(this, continuation);
        Object obj4 = userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioHistoricalAnnualizedPerformances$1.label;
        if (i != 0) {
        }
        either = (Either) obj4;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioMarketValueBreakdown(String str, String str2, String str3, Continuation<? super Either<? extends MfErrorEntity, PortfolioMarketValueBreakdownEntity>> continuation) {
        UserDataSourceImpl$getPortfolioMarketValueBreakdown$1 userDataSourceImpl$getPortfolioMarketValueBreakdown$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioMarketValueBreakdown$1) {
            userDataSourceImpl$getPortfolioMarketValueBreakdown$1 = (UserDataSourceImpl$getPortfolioMarketValueBreakdown$1) continuation;
            if ((userDataSourceImpl$getPortfolioMarketValueBreakdown$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioMarketValueBreakdown$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioMarketValueBreakdown$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioMarketValueBreakdown$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioMarketValueBreakdownEntity cachedPortfolioMarketValueBreakdown = cachedPortfolioMarketValueBreakdown(str, str2, str3);
                    if (cachedPortfolioMarketValueBreakdown != null) {
                        return new Either.Right(cachedPortfolioMarketValueBreakdown);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioMarketValueBreakdown$1.L$0 = str;
                    userDataSourceImpl$getPortfolioMarketValueBreakdown$1.L$1 = str2;
                    userDataSourceImpl$getPortfolioMarketValueBreakdown$1.L$2 = str3;
                    userDataSourceImpl$getPortfolioMarketValueBreakdown$1.label = 1;
                    obj = portfolioRepository.getPortfolioMarketValueBreakdown(str, str2, str3, userDataSourceImpl$getPortfolioMarketValueBreakdown$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = (String) userDataSourceImpl$getPortfolioMarketValueBreakdown$1.L$2;
                    str2 = (String) userDataSourceImpl$getPortfolioMarketValueBreakdown$1.L$1;
                    str = (String) userDataSourceImpl$getPortfolioMarketValueBreakdown$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    PortfolioMarketValueBreakdownEntity portfolioMarketValueBreakdownEntity = (PortfolioMarketValueBreakdownEntity) ((Either.Right) either).getValue();
                    Map<String, Map<String, PortfolioMarketValueBreakdownEntity>> map = this.cachedPortfolioMarketValueBreakdownEntities;
                    LinkedHashMap linkedHashMap = map.get(str);
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    linkedHashMap.put(getPortfolioMarketValueBreakdownTypedKey(str2, str3), portfolioMarketValueBreakdownEntity);
                    map.put(str, linkedHashMap);
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioMarketValueBreakdown$1 = new UserDataSourceImpl$getPortfolioMarketValueBreakdown$1(this, continuation);
        Object obj2 = userDataSourceImpl$getPortfolioMarketValueBreakdown$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioMarketValueBreakdown$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getPortfolioPromotionInterests(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioPromotionInterestsEntity>> continuation) {
        UserDataSourceImpl$getPortfolioPromotionInterests$1 userDataSourceImpl$getPortfolioPromotionInterests$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getPortfolioPromotionInterests$1) {
            userDataSourceImpl$getPortfolioPromotionInterests$1 = (UserDataSourceImpl$getPortfolioPromotionInterests$1) continuation;
            if ((userDataSourceImpl$getPortfolioPromotionInterests$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getPortfolioPromotionInterests$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getPortfolioPromotionInterests$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getPortfolioPromotionInterests$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioPromotionInterestsEntity cachedPortfolioPromotionInterests = cachedPortfolioPromotionInterests(str);
                    if (cachedPortfolioPromotionInterests != null) {
                        return new Either.Right(cachedPortfolioPromotionInterests);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getPortfolioPromotionInterests$1.L$0 = str;
                    userDataSourceImpl$getPortfolioPromotionInterests$1.label = 1;
                    obj = portfolioRepository.getPortfolioPromotionInterests(str, userDataSourceImpl$getPortfolioPromotionInterests$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) userDataSourceImpl$getPortfolioPromotionInterests$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedPortfolioPromotionInterestsEntities.put(str, (PortfolioPromotionInterestsEntity) ((Either.Right) either).getValue());
                }
                return either;
            }
        }
        userDataSourceImpl$getPortfolioPromotionInterests$1 = new UserDataSourceImpl$getPortfolioPromotionInterests$1(this, continuation);
        Object obj2 = userDataSourceImpl$getPortfolioPromotionInterests$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getPortfolioPromotionInterests$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioBreakdown(Collection<String> collection, List<? extends Criteria> list, Continuation<? super Either<? extends MfErrorEntity, PortfolioBreakdownEntity>> continuation) {
        return this.portfolioRepository.getPortfolioBreakdown(collection, list, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getActivePortfolioApplications(List<? extends ProductEntity> list, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioApplicationEntity>>> continuation) {
        UserDataSourceImpl$getActivePortfolioApplications$1 userDataSourceImpl$getActivePortfolioApplications$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getActivePortfolioApplications$1) {
            userDataSourceImpl$getActivePortfolioApplications$1 = (UserDataSourceImpl$getActivePortfolioApplications$1) continuation;
            if ((userDataSourceImpl$getActivePortfolioApplications$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getActivePortfolioApplications$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getActivePortfolioApplications$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getActivePortfolioApplications$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<PortfolioApplicationEntity> cachedPortfolioApplications = cachedPortfolioApplications(list);
                    if (cachedPortfolioApplications != null) {
                        return new Either.Right(cachedPortfolioApplications);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getActivePortfolioApplications$1.L$0 = list;
                    userDataSourceImpl$getActivePortfolioApplications$1.label = 1;
                    obj = portfolioRepository.getActivePortfolioApplications(list, userDataSourceImpl$getActivePortfolioApplications$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) userDataSourceImpl$getActivePortfolioApplications$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    List list2 = (List) ((Either.Right) either).getValue();
                    for (ProductEntity productEntity : list) {
                        Map<ProductEntity, List<PortfolioApplicationEntity>> map = this.cachedPortfolioApplicationEntities;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            if (((PortfolioApplicationEntity) obj2).getProduct().getType() == productEntity) {
                                arrayList.add(obj2);
                            }
                        }
                        map.put(productEntity, arrayList);
                    }
                }
                return either;
            }
        }
        userDataSourceImpl$getActivePortfolioApplications$1 = new UserDataSourceImpl$getActivePortfolioApplications$1(this, continuation);
        Object obj3 = userDataSourceImpl$getActivePortfolioApplications$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getActivePortfolioApplications$1.label;
        if (i != 0) {
        }
        either = (Either) obj3;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioApplication(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation) {
        return this.portfolioRepository.getPortfolioApplication(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object postPortfolioApplications(String str, ProductEntity productEntity, Boolean bool, Boolean bool2, String str2, PortfolioApplicationEntity.OrderType orderType, PortfolioApplicationEntity.TargetType targetType, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation) {
        UserDataSourceImpl$postPortfolioApplications$1 userDataSourceImpl$postPortfolioApplications$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$postPortfolioApplications$1) {
            userDataSourceImpl$postPortfolioApplications$1 = (UserDataSourceImpl$postPortfolioApplications$1) continuation;
            if ((userDataSourceImpl$postPortfolioApplications$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$postPortfolioApplications$1.label -= Integer.MIN_VALUE;
                UserDataSourceImpl$postPortfolioApplications$1 userDataSourceImpl$postPortfolioApplications$12 = userDataSourceImpl$postPortfolioApplications$1;
                Object obj = userDataSourceImpl$postPortfolioApplications$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$postPortfolioApplications$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$postPortfolioApplications$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userDataSourceImpl$postPortfolioApplications$12.L$1 = SpillingKt.nullOutSpilledVariable(productEntity);
                    userDataSourceImpl$postPortfolioApplications$12.L$2 = SpillingKt.nullOutSpilledVariable(bool);
                    userDataSourceImpl$postPortfolioApplications$12.L$3 = SpillingKt.nullOutSpilledVariable(bool2);
                    userDataSourceImpl$postPortfolioApplications$12.L$4 = SpillingKt.nullOutSpilledVariable(str2);
                    userDataSourceImpl$postPortfolioApplications$12.L$5 = SpillingKt.nullOutSpilledVariable(orderType);
                    userDataSourceImpl$postPortfolioApplications$12.L$6 = SpillingKt.nullOutSpilledVariable(targetType);
                    userDataSourceImpl$postPortfolioApplications$12.label = 1;
                    obj = portfolioRepository.postPortfolioApplications(str, productEntity, bool, bool2, str2, orderType, targetType, userDataSourceImpl$postPortfolioApplications$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    clearPortfolioApplications();
                }
                return either;
            }
        }
        userDataSourceImpl$postPortfolioApplications$1 = new UserDataSourceImpl$postPortfolioApplications$1(this, continuation);
        UserDataSourceImpl$postPortfolioApplications$1 userDataSourceImpl$postPortfolioApplications$122 = userDataSourceImpl$postPortfolioApplications$1;
        Object obj2 = userDataSourceImpl$postPortfolioApplications$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$postPortfolioApplications$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object patchPortfolioApplications(String str, ProductEntity productEntity, String str2, Boolean bool, Boolean bool2, Continuation<? super Either<? extends MfErrorEntity, PortfolioApplicationEntity>> continuation) {
        UserDataSourceImpl$patchPortfolioApplications$1 userDataSourceImpl$patchPortfolioApplications$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$patchPortfolioApplications$1) {
            userDataSourceImpl$patchPortfolioApplications$1 = (UserDataSourceImpl$patchPortfolioApplications$1) continuation;
            if ((userDataSourceImpl$patchPortfolioApplications$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$patchPortfolioApplications$1.label -= Integer.MIN_VALUE;
                UserDataSourceImpl$patchPortfolioApplications$1 userDataSourceImpl$patchPortfolioApplications$12 = userDataSourceImpl$patchPortfolioApplications$1;
                Object obj = userDataSourceImpl$patchPortfolioApplications$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$patchPortfolioApplications$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$patchPortfolioApplications$12.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userDataSourceImpl$patchPortfolioApplications$12.L$1 = SpillingKt.nullOutSpilledVariable(productEntity);
                    userDataSourceImpl$patchPortfolioApplications$12.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                    userDataSourceImpl$patchPortfolioApplications$12.L$3 = SpillingKt.nullOutSpilledVariable(bool);
                    userDataSourceImpl$patchPortfolioApplications$12.L$4 = SpillingKt.nullOutSpilledVariable(bool2);
                    userDataSourceImpl$patchPortfolioApplications$12.label = 1;
                    obj = portfolioRepository.patchPortfolioApplications(str, productEntity, str2, bool, bool2, userDataSourceImpl$patchPortfolioApplications$12);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    clearPortfolioApplications();
                }
                return either;
            }
        }
        userDataSourceImpl$patchPortfolioApplications$1 = new UserDataSourceImpl$patchPortfolioApplications$1(this, continuation);
        UserDataSourceImpl$patchPortfolioApplications$1 userDataSourceImpl$patchPortfolioApplications$122 = userDataSourceImpl$patchPortfolioApplications$1;
        Object obj2 = userDataSourceImpl$patchPortfolioApplications$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$patchPortfolioApplications$122.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object closePortfolioApplications(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        UserDataSourceImpl$closePortfolioApplications$1 userDataSourceImpl$closePortfolioApplications$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$closePortfolioApplications$1) {
            userDataSourceImpl$closePortfolioApplications$1 = (UserDataSourceImpl$closePortfolioApplications$1) continuation;
            if ((userDataSourceImpl$closePortfolioApplications$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$closePortfolioApplications$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$closePortfolioApplications$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$closePortfolioApplications$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$closePortfolioApplications$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    userDataSourceImpl$closePortfolioApplications$1.label = 1;
                    obj = portfolioRepository.closePortfolioApplications(str, userDataSourceImpl$closePortfolioApplications$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    clearPortfolioApplications();
                }
                return either;
            }
        }
        userDataSourceImpl$closePortfolioApplications$1 = new UserDataSourceImpl$closePortfolioApplications$1(this, continuation);
        Object obj2 = userDataSourceImpl$closePortfolioApplications$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$closePortfolioApplications$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getBenchmarks(List<? extends ProductEntity> list, Currency currency, Continuation<? super Either<? extends MfErrorEntity, ? extends List<BenchmarkEntity>>> continuation) {
        UserDataSourceImpl$getBenchmarks$1 userDataSourceImpl$getBenchmarks$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getBenchmarks$1) {
            userDataSourceImpl$getBenchmarks$1 = (UserDataSourceImpl$getBenchmarks$1) continuation;
            if ((userDataSourceImpl$getBenchmarks$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getBenchmarks$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getBenchmarks$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getBenchmarks$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<BenchmarkEntity> cachedBenchmarks = cachedBenchmarks(list, currency);
                    if (cachedBenchmarks != null) {
                        return new Either.Right(cachedBenchmarks);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getBenchmarks$1.L$0 = list;
                    userDataSourceImpl$getBenchmarks$1.L$1 = currency;
                    userDataSourceImpl$getBenchmarks$1.label = 1;
                    obj = portfolioRepository.getBenchmarks(list, currency, userDataSourceImpl$getBenchmarks$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currency = (Currency) userDataSourceImpl$getBenchmarks$1.L$1;
                    list = (List) userDataSourceImpl$getBenchmarks$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedBenchmarkEntities.put(getBenchmarkTypedKey(list, currency), (List) ((Either.Right) either).getValue());
                }
                return either;
            }
        }
        userDataSourceImpl$getBenchmarks$1 = new UserDataSourceImpl$getBenchmarks$1(this, continuation);
        Object obj2 = userDataSourceImpl$getBenchmarks$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getBenchmarks$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getBenchmarkHistoricalPerformance(String str, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize, Continuation<? super Either<? extends MfErrorEntity, BenchmarkPerformanceHistoryEntity>> continuation) {
        UserDataSourceImpl$getBenchmarkHistoricalPerformance$1 userDataSourceImpl$getBenchmarkHistoricalPerformance$1;
        int i;
        Either either;
        if (continuation instanceof UserDataSourceImpl$getBenchmarkHistoricalPerformance$1) {
            userDataSourceImpl$getBenchmarkHistoricalPerformance$1 = (UserDataSourceImpl$getBenchmarkHistoricalPerformance$1) continuation;
            if ((userDataSourceImpl$getBenchmarkHistoricalPerformance$1.label & Integer.MIN_VALUE) != 0) {
                userDataSourceImpl$getBenchmarkHistoricalPerformance$1.label -= Integer.MIN_VALUE;
                Object obj = userDataSourceImpl$getBenchmarkHistoricalPerformance$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = userDataSourceImpl$getBenchmarkHistoricalPerformance$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    BenchmarkPerformanceHistoryEntity cachedBenchmarkHistoricalPerformance = cachedBenchmarkHistoricalPerformance(str, timeFrameSize);
                    if (cachedBenchmarkHistoricalPerformance != null) {
                        return new Either.Right(cachedBenchmarkHistoricalPerformance);
                    }
                    PortfolioRepository portfolioRepository = this.portfolioRepository;
                    userDataSourceImpl$getBenchmarkHistoricalPerformance$1.L$0 = str;
                    userDataSourceImpl$getBenchmarkHistoricalPerformance$1.L$1 = timeFrameSize;
                    userDataSourceImpl$getBenchmarkHistoricalPerformance$1.label = 1;
                    obj = portfolioRepository.getBenchmarkHistoricalPerformance(str, timeFrameSize, userDataSourceImpl$getBenchmarkHistoricalPerformance$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    timeFrameSize = (BenchmarkPerformanceHistoryEntity.TimeFrameSize) userDataSourceImpl$getBenchmarkHistoricalPerformance$1.L$1;
                    str = (String) userDataSourceImpl$getBenchmarkHistoricalPerformance$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                either = (Either) obj;
                if (either.isRight()) {
                    this.cachedBenchmarkPerformanceHistoryEntities.put(getBenchmarkHistoricalPerformanceTypedKey(str, timeFrameSize), (BenchmarkPerformanceHistoryEntity) ((Either.Right) either).getValue());
                }
                return either;
            }
        }
        userDataSourceImpl$getBenchmarkHistoricalPerformance$1 = new UserDataSourceImpl$getBenchmarkHistoricalPerformance$1(this, continuation);
        Object obj2 = userDataSourceImpl$getBenchmarkHistoricalPerformance$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getBenchmarkHistoricalPerformance$1.label;
        if (i != 0) {
        }
        either = (Either) obj2;
        if (either.isRight()) {
        }
        return either;
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioHoldings(String str, HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity, String str2, Continuation<? super Either<? extends MfErrorEntity, ? extends List<PortfolioDefinition.Holding>>> continuation) {
        return PortfolioRepository.getPortfolioHoldings$default(this.portfolioRepository, str, holdingCurrencyStrategyEntity, null, continuation, 4, null);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object createPortfolioReport(String str, Continuation<? super Either<? extends MfErrorEntity, Success>> continuation) {
        return this.portfolioRepository.createPortfolioReport(str, continuation);
    }

    @Override // com.moneyfarm.domain.repository.PortfolioRepository
    public Object getPortfolioReport(String str, Continuation<? super Either<? extends MfErrorEntity, PortfolioReportEntity>> continuation) {
        return this.portfolioRepository.getPortfolioReport(str, continuation);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public PortfolioDefinition cachedPortfolioDetail(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        return this.cachedPortfolioEntities.get(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public List<PortfolioPerformanceEntity> cachedPortfolioPerformances(String portfolioId, List<? extends PerformanceTypeEntity> performanceTypes, List<? extends PortfolioPerformanceEntity.Period> periods) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(performanceTypes, "performanceTypes");
        Intrinsics.checkNotNullParameter(periods, "periods");
        Map<String, List<PortfolioPerformanceEntity>> map = this.cachedPerformancesEntities.get(portfolioId);
        if (map != null) {
            return map.get(getPerformancesTypedKey(performanceTypes, periods));
        }
        return null;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public SeriesEntity cachedPortfolioHistoricalMarketValueSeries(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        return this.cachedHistoricalMarketValueSeriesEntities.get(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public SeriesEntity cachedPortfolioHistoricalNetContributionSeries(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        return this.cachedHistoricalNetContributionSeriesEntities.get(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public SeriesEntity cachedPortfolioHistoricalPerformanceSeries(String portfolioId, PerformanceSeriesType type, String from) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(type, "type");
        Map<String, SeriesEntity> map = this.cachedHistoricalPerformanceSeriesEntities.get(portfolioId);
        if (map != null) {
            return map.get(getPerformanceSeriesTypedKey(type, from));
        }
        return null;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public TimeFramedSeriesEntity cachedPortfolioHistoricalPerformanceTimeFramedSeries(String portfolioId, PerformanceSeriesType type, PerformanceSeriesPerformanceType performanceType, String from, List<? extends TimeFramedSeriesEntity.Exclusion> exclusions) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(performanceType, "performanceType");
        Map<String, TimeFramedSeriesEntity> map = this.cachedHistoricalPerformanceTimeFramedSeriesEntities.get(portfolioId);
        if (map != null) {
            return map.get(getPerformanceTimeFramedSeriesTypedKey(type, performanceType, from, exclusions));
        }
        return null;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public List<HistoricalAnnualizedPerformanceEntity> cachedHistoricalAnnualizedPerformances(String portfolioId, PerformanceTypeEntity type, List<? extends HistoricalAnnualizedPerformanceEntity.Period> periods) {
        List<HistoricalAnnualizedPerformanceEntity> list;
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(periods, "periods");
        Map<PerformanceTypeEntity, List<HistoricalAnnualizedPerformanceEntity>> map = this.cachedHistoricalAnnualizedPerformancesEntities.get(portfolioId);
        if (map == null || (list = map.get(type)) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (periods.contains(((HistoricalAnnualizedPerformanceEntity) obj).getPeriod())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public PortfolioMarketValueBreakdownEntity cachedPortfolioMarketValueBreakdown(String portfolioId, String from, String to) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Map<String, PortfolioMarketValueBreakdownEntity> map = this.cachedPortfolioMarketValueBreakdownEntities.get(portfolioId);
        if (map != null) {
            return map.get(getPortfolioMarketValueBreakdownTypedKey(from, to));
        }
        return null;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public PortfolioPromotionInterestsEntity cachedPortfolioPromotionInterests(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        return this.cachedPortfolioPromotionInterestsEntities.get(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public List<PortfolioApplicationEntity> cachedPortfolioApplications(List<? extends ProductEntity> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        Map<ProductEntity, List<PortfolioApplicationEntity>> map = this.cachedPortfolioApplicationEntities;
        List<? extends ProductEntity> list = products;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<PortfolioApplicationEntity> cachedPortfolioApplications$lambda$97$get = cachedPortfolioApplications$lambda$97$get(map, (ProductEntity) it.next());
            if (cachedPortfolioApplications$lambda$97$get == null) {
                return null;
            }
            arrayList.add(cachedPortfolioApplications$lambda$97$get);
        }
        return IterableKt.flatten(arrayList);
    }

    private static final List<PortfolioApplicationEntity> cachedPortfolioApplications$lambda$97$get(Map<ProductEntity, List<PortfolioApplicationEntity>> map, ProductEntity productEntity) {
        return map.get(productEntity);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public List<BenchmarkEntity> cachedBenchmarks(List<? extends ProductEntity> products, Currency currency) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(currency, "currency");
        return this.cachedBenchmarkEntities.get(getBenchmarkTypedKey(products, currency));
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public BenchmarkPerformanceHistoryEntity cachedBenchmarkHistoricalPerformance(String code, BenchmarkPerformanceHistoryEntity.TimeFrameSize timeFrameSize) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(timeFrameSize, "timeFrameSize");
        return this.cachedBenchmarkPerformanceHistoryEntities.get(getBenchmarkHistoricalPerformanceTypedKey(code, timeFrameSize));
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolio(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.cachedPortfolioEntities.remove(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolios() {
        this.cachedPortfolioEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearDisinvestmentRequest(String portfolioId, String disinvestmentId) {
        Object obj;
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(disinvestmentId, "disinvestmentId");
        Map<PortfolioDisinvestmentRequestEntity.Status, List<PortfolioDisinvestmentRequestEntity>> map = this.cachedDisinvestmentRequestEntities.get(portfolioId);
        if (map != null) {
            Set<Map.Entry<PortfolioDisinvestmentRequestEntity.Status, List<PortfolioDisinvestmentRequestEntity>>> entrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it2.next();
                    if (Intrinsics.areEqual(((PortfolioDisinvestmentRequestEntity) obj).getId(), disinvestmentId)) {
                        break;
                    }
                }
            }
            PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity = (PortfolioDisinvestmentRequestEntity) obj;
            if (portfolioDisinvestmentRequestEntity != null) {
                List<PortfolioDisinvestmentRequestEntity> list = map.get(portfolioDisinvestmentRequestEntity.getStatus());
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
                List<PortfolioDisinvestmentRequestEntity> mutableList = CollectionsKt.toMutableList((Collection) list);
                mutableList.remove(portfolioDisinvestmentRequestEntity);
                if (!mutableList.isEmpty()) {
                    map.put(portfolioDisinvestmentRequestEntity.getStatus(), mutableList);
                    return;
                }
                map.remove(portfolioDisinvestmentRequestEntity.getStatus());
                if (map.isEmpty()) {
                    this.cachedDisinvestmentRequestEntities.remove(portfolioId);
                }
            }
        }
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearDisinvestmentRequests() {
        this.cachedDisinvestmentRequestEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearHistoricalSeries(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.cachedHistoricalMarketValueSeriesEntities.remove(portfolioId);
        this.cachedHistoricalNetContributionSeriesEntities.remove(portfolioId);
        this.cachedHistoricalPerformanceSeriesEntities.remove(portfolioId);
        this.cachedHistoricalPerformanceTimeFramedSeriesEntities.remove(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearHistoricalSeries() {
        this.cachedHistoricalMarketValueSeriesEntities.clear();
        this.cachedHistoricalNetContributionSeriesEntities.clear();
        this.cachedHistoricalPerformanceSeriesEntities.clear();
        this.cachedHistoricalPerformanceTimeFramedSeriesEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearHistoricalAnnualizedPerformances(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.cachedHistoricalAnnualizedPerformancesEntities.remove(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearHistoricalAnnualizedPerformances() {
        this.cachedHistoricalAnnualizedPerformancesEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioMarketValueBreakdown(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.cachedPortfolioMarketValueBreakdownEntities.remove(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioMarketValueBreakdown() {
        this.cachedPortfolioMarketValueBreakdownEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioPromotionInterests(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.cachedPortfolioPromotionInterestsEntities.remove(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioPromotionInterests() {
        this.cachedPortfolioPromotionInterestsEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioPerformances(String portfolioId) {
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        this.cachedPerformancesEntities.remove(portfolioId);
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioPerformances() {
        this.cachedPerformancesEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearPortfolioApplications() {
        this.cachedPortfolioApplicationEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearBenchmarks() {
        this.cachedBenchmarkEntities.clear();
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearBenchmarkHistoricalPerformances() {
        this.cachedBenchmarkPerformanceHistoryEntities.clear();
    }

    public final ProductsEntity getCachedProductsEntity() {
        return this.cachedProductsEntity;
    }

    public final void setCachedProductsEntity(ProductsEntity productsEntity) {
        this.cachedProductsEntity = productsEntity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    public final boolean canCreateAdditionalApplications(List<? extends Either<? extends MfErrorEntity, AccountEntity>> accountResponses, ProductsEntity.Product product, List<PortfolioApplicationEntity> applications) {
        boolean z;
        Product product2;
        Intrinsics.checkNotNullParameter(accountResponses, "accountResponses");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(applications, "applications");
        ArrayList arrayList = new ArrayList();
        Iterator it = accountResponses.iterator();
        while (it.hasNext()) {
            AccountEntity accountEntity = (AccountEntity) ((Either) it.next()).getOrNull();
            if (accountEntity != null) {
                arrayList.add(accountEntity);
            }
        }
        ArrayList arrayList2 = arrayList;
        boolean z2 = false;
        if (accountResponses.size() != arrayList2.size()) {
            return false;
        }
        if (product.getMaxNumberOfAccounts() != -1 && product.getMaxNumberOfPortfolios() != -1) {
            int maxNumberOfPortfolios = product.getMaxNumberOfPortfolios();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (Intrinsics.areEqual(((AccountEntity) obj).getProduct().getId(), product.getId())) {
                    arrayList3.add(obj);
                }
            }
            Iterator it2 = arrayList3.iterator();
            int i = 0;
            while (it2.hasNext()) {
                i += ((AccountEntity) it2.next()).getPortfolioPreviews().size();
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : applications) {
                ProductEntity type = ((PortfolioApplicationEntity) obj2).getProduct().getType();
                ProductMapper productMapper = this.productMapper;
                String id = product.getId();
                Product[] values = Product.values();
                int length = values.length;
                ?? r14 = z2;
                while (true) {
                    if (r14 >= length) {
                        z = z2;
                        product2 = null;
                        break;
                    }
                    product2 = values[r14];
                    Product product3 = product2;
                    if (id != null) {
                        z = z2;
                        if (StringsKt.equals(id, product3.getKey(), true)) {
                            break;
                        }
                    } else {
                        z = z2;
                    }
                    z2 = z;
                    r14++;
                }
                if (type == productMapper.mapFrom(product2)) {
                    arrayList4.add(obj2);
                }
                z2 = z;
            }
            boolean z3 = z2;
            if (maxNumberOfPortfolios <= i + arrayList4.size()) {
                return z3;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01f2 A[Catch: all -> 0x005d, RaiseCancellationException -> 0x0060, TryCatch #8 {RaiseCancellationException -> 0x0060, all -> 0x005d, blocks: (B:14:0x0058, B:15:0x01d3, B:16:0x01ec, B:18:0x01f2, B:22:0x020e, B:27:0x0221, B:33:0x0211, B:34:0x0216, B:36:0x0217, B:38:0x0225, B:40:0x022e, B:44:0x0261, B:45:0x026f, B:47:0x0275, B:49:0x0284, B:55:0x0292, B:61:0x0296, B:62:0x029a, B:63:0x02ad, B:65:0x02b3, B:67:0x02c1, B:68:0x02ea, B:70:0x02f0, B:72:0x0323, B:75:0x0239, B:76:0x023e, B:78:0x0244, B:83:0x0257, B:86:0x025b, B:122:0x016a, B:134:0x013d, B:148:0x0116), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0261 A[Catch: all -> 0x005d, RaiseCancellationException -> 0x0060, TryCatch #8 {RaiseCancellationException -> 0x0060, all -> 0x005d, blocks: (B:14:0x0058, B:15:0x01d3, B:16:0x01ec, B:18:0x01f2, B:22:0x020e, B:27:0x0221, B:33:0x0211, B:34:0x0216, B:36:0x0217, B:38:0x0225, B:40:0x022e, B:44:0x0261, B:45:0x026f, B:47:0x0275, B:49:0x0284, B:55:0x0292, B:61:0x0296, B:62:0x029a, B:63:0x02ad, B:65:0x02b3, B:67:0x02c1, B:68:0x02ea, B:70:0x02f0, B:72:0x0323, B:75:0x0239, B:76:0x023e, B:78:0x0244, B:83:0x0257, B:86:0x025b, B:122:0x016a, B:134:0x013d, B:148:0x0116), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x026f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02b3 A[Catch: all -> 0x005d, RaiseCancellationException -> 0x0060, LOOP:2: B:63:0x02ad->B:65:0x02b3, LOOP_END, TryCatch #8 {RaiseCancellationException -> 0x0060, all -> 0x005d, blocks: (B:14:0x0058, B:15:0x01d3, B:16:0x01ec, B:18:0x01f2, B:22:0x020e, B:27:0x0221, B:33:0x0211, B:34:0x0216, B:36:0x0217, B:38:0x0225, B:40:0x022e, B:44:0x0261, B:45:0x026f, B:47:0x0275, B:49:0x0284, B:55:0x0292, B:61:0x0296, B:62:0x029a, B:63:0x02ad, B:65:0x02b3, B:67:0x02c1, B:68:0x02ea, B:70:0x02f0, B:72:0x0323, B:75:0x0239, B:76:0x023e, B:78:0x0244, B:83:0x0257, B:86:0x025b, B:122:0x016a, B:134:0x013d, B:148:0x0116), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02f0 A[Catch: all -> 0x005d, RaiseCancellationException -> 0x0060, LOOP:3: B:68:0x02ea->B:70:0x02f0, LOOP_END, TryCatch #8 {RaiseCancellationException -> 0x0060, all -> 0x005d, blocks: (B:14:0x0058, B:15:0x01d3, B:16:0x01ec, B:18:0x01f2, B:22:0x020e, B:27:0x0221, B:33:0x0211, B:34:0x0216, B:36:0x0217, B:38:0x0225, B:40:0x022e, B:44:0x0261, B:45:0x026f, B:47:0x0275, B:49:0x0284, B:55:0x0292, B:61:0x0296, B:62:0x029a, B:63:0x02ad, B:65:0x02b3, B:67:0x02c1, B:68:0x02ea, B:70:0x02f0, B:72:0x0323, B:75:0x0239, B:76:0x023e, B:78:0x0244, B:83:0x0257, B:86:0x025b, B:122:0x016a, B:134:0x013d, B:148:0x0116), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0244 A[Catch: all -> 0x005d, RaiseCancellationException -> 0x0060, TryCatch #8 {RaiseCancellationException -> 0x0060, all -> 0x005d, blocks: (B:14:0x0058, B:15:0x01d3, B:16:0x01ec, B:18:0x01f2, B:22:0x020e, B:27:0x0221, B:33:0x0211, B:34:0x0216, B:36:0x0217, B:38:0x0225, B:40:0x022e, B:44:0x0261, B:45:0x026f, B:47:0x0275, B:49:0x0284, B:55:0x0292, B:61:0x0296, B:62:0x029a, B:63:0x02ad, B:65:0x02b3, B:67:0x02c1, B:68:0x02ea, B:70:0x02f0, B:72:0x0323, B:75:0x0239, B:76:0x023e, B:78:0x0244, B:83:0x0257, B:86:0x025b, B:122:0x016a, B:134:0x013d, B:148:0x0116), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r11v18, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r12v14, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r12v17, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r13v11, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r14v14, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.moneyfarm.data.datasource.UserDataSourceImpl] */
    @Override // com.moneyfarm.domain.datasource.UserDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAvailableProducts(List<? extends ProductEntity> list, Continuation<? super Either<? extends MfErrorEntity, ProductsEntity>> continuation) {
        UserDataSourceImpl$getAvailableProducts$1 userDataSourceImpl$getAvailableProducts$1;
        Object coroutine_suspended;
        int i;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        List<? extends ProductEntity> list2;
        int i2;
        int i3;
        int i4;
        DefaultRaise defaultRaise4;
        DefaultRaise defaultRaise5;
        int i5;
        Object accountsNotBlocking;
        UserEntity userEntity;
        DefaultRaise defaultRaise6;
        int i6;
        int i7;
        List<? extends ProductEntity> list3;
        DefaultRaise defaultRaise7;
        Object activePortfolioApplications;
        int i8;
        UserEntity userEntity2;
        int i9;
        DefaultRaise defaultRaise8;
        List<? extends ProductEntity> list4;
        int i10;
        int i11;
        List list5;
        Raise raise;
        Object products;
        List list6;
        DefaultRaise defaultRaise9;
        UserEntity userEntity3;
        ArrayList arrayList;
        Iterator it;
        int i12;
        ArrayList arrayList2;
        Iterator it2;
        boolean z;
        ProductsEntity.Product.LegalEntity legalEntity;
        try {
            if (continuation instanceof UserDataSourceImpl$getAvailableProducts$1) {
                userDataSourceImpl$getAvailableProducts$1 = (UserDataSourceImpl$getAvailableProducts$1) continuation;
                if ((userDataSourceImpl$getAvailableProducts$1.label & Integer.MIN_VALUE) != 0) {
                    userDataSourceImpl$getAvailableProducts$1.label -= Integer.MIN_VALUE;
                    Object obj = userDataSourceImpl$getAvailableProducts$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = userDataSourceImpl$getAvailableProducts$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ProductsEntity productsEntity = this.cachedProductsEntity;
                        if (productsEntity != null) {
                            return new Either.Right(productsEntity);
                        }
                        defaultRaise3 = new DefaultRaise(false);
                        DefaultRaise defaultRaise10 = defaultRaise3;
                        userDataSourceImpl$getAvailableProducts$1.L$0 = list;
                        userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise3;
                        userDataSourceImpl$getAvailableProducts$1.L$2 = defaultRaise10;
                        userDataSourceImpl$getAvailableProducts$1.L$3 = defaultRaise10;
                        userDataSourceImpl$getAvailableProducts$1.I$0 = 0;
                        userDataSourceImpl$getAvailableProducts$1.I$1 = 0;
                        userDataSourceImpl$getAvailableProducts$1.I$2 = 0;
                        userDataSourceImpl$getAvailableProducts$1.I$3 = 0;
                        userDataSourceImpl$getAvailableProducts$1.label = 1;
                        Object user = getUser(userDataSourceImpl$getAvailableProducts$1);
                        if (user == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        list2 = list;
                        obj = user;
                        i2 = 0;
                        i3 = 0;
                        i4 = 0;
                        defaultRaise4 = defaultRaise10;
                        defaultRaise5 = defaultRaise4;
                        i5 = 0;
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                i2 = userDataSourceImpl$getAvailableProducts$1.I$3;
                                i3 = userDataSourceImpl$getAvailableProducts$1.I$2;
                                int i13 = userDataSourceImpl$getAvailableProducts$1.I$1;
                                int i14 = userDataSourceImpl$getAvailableProducts$1.I$0;
                                UserEntity userEntity4 = (UserEntity) userDataSourceImpl$getAvailableProducts$1.L$4;
                                ?? r12 = (Raise) userDataSourceImpl$getAvailableProducts$1.L$3;
                                ?? r13 = (Raise) userDataSourceImpl$getAvailableProducts$1.L$2;
                                DefaultRaise defaultRaise11 = (DefaultRaise) userDataSourceImpl$getAvailableProducts$1.L$1;
                                List<? extends ProductEntity> list7 = (List) userDataSourceImpl$getAvailableProducts$1.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    i7 = i13;
                                    list3 = list7;
                                    defaultRaise6 = r13;
                                    i6 = i14;
                                    defaultRaise3 = defaultRaise11;
                                    defaultRaise7 = r12;
                                    userEntity = userEntity4;
                                    List list8 = (List) defaultRaise7.bind((Either) obj);
                                    userDataSourceImpl$getAvailableProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(list3);
                                    userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise3;
                                    userDataSourceImpl$getAvailableProducts$1.L$2 = defaultRaise6;
                                    userDataSourceImpl$getAvailableProducts$1.L$3 = defaultRaise6;
                                    userDataSourceImpl$getAvailableProducts$1.L$4 = userEntity;
                                    userDataSourceImpl$getAvailableProducts$1.L$5 = list8;
                                    userDataSourceImpl$getAvailableProducts$1.I$0 = i6;
                                    userDataSourceImpl$getAvailableProducts$1.I$1 = i7;
                                    userDataSourceImpl$getAvailableProducts$1.I$2 = i3;
                                    userDataSourceImpl$getAvailableProducts$1.I$3 = i2;
                                    userDataSourceImpl$getAvailableProducts$1.label = 3;
                                    activePortfolioApplications = getActivePortfolioApplications(list3, userDataSourceImpl$getAvailableProducts$1);
                                    if (activePortfolioApplications != coroutine_suspended) {
                                        i8 = i6;
                                        userEntity2 = userEntity;
                                        i9 = i7;
                                        defaultRaise8 = defaultRaise3;
                                        list4 = list3;
                                        i10 = i3;
                                        i11 = i2;
                                        list5 = list8;
                                        obj = activePortfolioApplications;
                                        raise = defaultRaise6;
                                        List list9 = (List) defaultRaise6.bind((Either) obj);
                                        ProductsRepository productsRepository = this.productsRepository;
                                        userDataSourceImpl$getAvailableProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(list4);
                                        userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise8;
                                        userDataSourceImpl$getAvailableProducts$1.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                                        userDataSourceImpl$getAvailableProducts$1.L$3 = raise;
                                        userDataSourceImpl$getAvailableProducts$1.L$4 = userEntity2;
                                        userDataSourceImpl$getAvailableProducts$1.L$5 = list5;
                                        userDataSourceImpl$getAvailableProducts$1.L$6 = list9;
                                        userDataSourceImpl$getAvailableProducts$1.I$0 = i8;
                                        userDataSourceImpl$getAvailableProducts$1.I$1 = i9;
                                        userDataSourceImpl$getAvailableProducts$1.I$2 = i10;
                                        userDataSourceImpl$getAvailableProducts$1.I$3 = i11;
                                        userDataSourceImpl$getAvailableProducts$1.label = 4;
                                        products = productsRepository.getProducts(userDataSourceImpl$getAvailableProducts$1);
                                        if (products != coroutine_suspended) {
                                        }
                                    }
                                    return coroutine_suspended;
                                } catch (RaiseCancellationException e) {
                                    e = e;
                                    defaultRaise2 = defaultRaise11;
                                    defaultRaise2.complete();
                                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                                } catch (Throwable th) {
                                    th = th;
                                    defaultRaise = defaultRaise11;
                                    defaultRaise.complete();
                                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                }
                            }
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i15 = userDataSourceImpl$getAvailableProducts$1.I$3;
                                int i16 = userDataSourceImpl$getAvailableProducts$1.I$2;
                                int i17 = userDataSourceImpl$getAvailableProducts$1.I$1;
                                int i18 = userDataSourceImpl$getAvailableProducts$1.I$0;
                                list6 = (List) userDataSourceImpl$getAvailableProducts$1.L$6;
                                list5 = (List) userDataSourceImpl$getAvailableProducts$1.L$5;
                                userEntity3 = (UserEntity) userDataSourceImpl$getAvailableProducts$1.L$4;
                                raise = (Raise) userDataSourceImpl$getAvailableProducts$1.L$3;
                                defaultRaise9 = (DefaultRaise) userDataSourceImpl$getAvailableProducts$1.L$1;
                                ResultKt.throwOnFailure(obj);
                                List<ProductsEntity.Product> products2 = ((ProductsEntity) raise.bind((Either) obj)).getProducts();
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : products2) {
                                    ProductsEntity.Product.LegalEntity legalEntity2 = ((ProductsEntity.Product) obj2).getLegalEntity();
                                    int i19 = WhenMappings.$EnumSwitchMapping$0[userEntity3.getPlatform().ordinal()];
                                    if (i19 == 1) {
                                        legalEntity = ProductsEntity.Product.LegalEntity.MoneyfarmGB;
                                    } else {
                                        if (i19 != 2) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        legalEntity = ProductsEntity.Product.LegalEntity.MoneyfarmIT;
                                    }
                                    if (legalEntity2 == legalEntity) {
                                        arrayList3.add(obj2);
                                    }
                                }
                                ArrayList arrayList4 = arrayList3;
                                arrayList = arrayList4;
                                if ((arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                    it = arrayList.iterator();
                                    i12 = 0;
                                    while (it.hasNext()) {
                                        if ((((ProductsEntity.Product) it.next()).getInvestmentType() == PortfolioTypeEntity.GIA) && (i12 = i12 + 1) < 0) {
                                            CollectionsKt.throwCountOverflow();
                                        }
                                    }
                                } else {
                                    i12 = 0;
                                }
                                if (i12 <= 1) {
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj3 : arrayList4) {
                                        ProductsEntity.Product product = (ProductsEntity.Product) obj3;
                                        if (product.getInvestmentType() == PortfolioTypeEntity.GIA && product.getInvestmentStrategy() == InvestmentStrategyEntity.Advisory) {
                                            z = false;
                                            if (!z) {
                                                arrayList5.add(obj3);
                                            }
                                        }
                                        z = true;
                                        if (!z) {
                                        }
                                    }
                                    arrayList2 = arrayList5;
                                } else {
                                    arrayList2 = arrayList4;
                                }
                                ArrayList arrayList6 = arrayList4;
                                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList6, 10));
                                it2 = arrayList6.iterator();
                                while (it2.hasNext()) {
                                    arrayList7.add(((ProductsEntity.Product) it2.next()).getInvestmentStrategy());
                                }
                                Pair pair = TuplesKt.to(arrayList2, CollectionsKt.toSet(arrayList7));
                                List list10 = (List) pair.component1();
                                Set set = (Set) pair.component2();
                                List<ProductsEntity.Product> list11 = list10;
                                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list11, 10));
                                for (ProductsEntity.Product product2 : list11) {
                                    arrayList8.add(new ProductsEntity.Product(product2.getId(), product2.getName(), product2.getLegalEntity(), product2.getMinNumberOfPortfolios(), product2.getMaxNumberOfPortfolios(), product2.getMaxNumberOfAccounts(), product2.getInvestmentStrategy(), product2.getInvestmentType(), canCreateAdditionalApplications(list5, product2, list6)));
                                }
                                ProductsEntity productsEntity2 = new ProductsEntity(arrayList8, set);
                                this.cachedProductsEntity = productsEntity2;
                                defaultRaise9.complete();
                                return new Either.Right(productsEntity2);
                            }
                            int i20 = userDataSourceImpl$getAvailableProducts$1.I$3;
                            int i21 = userDataSourceImpl$getAvailableProducts$1.I$2;
                            int i22 = userDataSourceImpl$getAvailableProducts$1.I$1;
                            int i23 = userDataSourceImpl$getAvailableProducts$1.I$0;
                            List list12 = (List) userDataSourceImpl$getAvailableProducts$1.L$5;
                            userEntity2 = (UserEntity) userDataSourceImpl$getAvailableProducts$1.L$4;
                            ?? r14 = (Raise) userDataSourceImpl$getAvailableProducts$1.L$3;
                            Raise raise2 = (Raise) userDataSourceImpl$getAvailableProducts$1.L$2;
                            DefaultRaise defaultRaise12 = (DefaultRaise) userDataSourceImpl$getAvailableProducts$1.L$1;
                            List<? extends ProductEntity> list13 = (List) userDataSourceImpl$getAvailableProducts$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                i11 = i20;
                                list5 = list12;
                                i9 = i22;
                                list4 = list13;
                                i10 = i21;
                                raise = raise2;
                                defaultRaise6 = r14;
                                i8 = i23;
                                defaultRaise8 = defaultRaise12;
                            } catch (RaiseCancellationException e2) {
                                e = e2;
                                defaultRaise2 = defaultRaise12;
                                defaultRaise2.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            } catch (Throwable th2) {
                                th = th2;
                                defaultRaise = defaultRaise12;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            try {
                                List list92 = (List) defaultRaise6.bind((Either) obj);
                                ProductsRepository productsRepository2 = this.productsRepository;
                                userDataSourceImpl$getAvailableProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(list4);
                                userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise8;
                                userDataSourceImpl$getAvailableProducts$1.L$2 = SpillingKt.nullOutSpilledVariable(raise);
                                userDataSourceImpl$getAvailableProducts$1.L$3 = raise;
                                userDataSourceImpl$getAvailableProducts$1.L$4 = userEntity2;
                                userDataSourceImpl$getAvailableProducts$1.L$5 = list5;
                                userDataSourceImpl$getAvailableProducts$1.L$6 = list92;
                                userDataSourceImpl$getAvailableProducts$1.I$0 = i8;
                                userDataSourceImpl$getAvailableProducts$1.I$1 = i9;
                                userDataSourceImpl$getAvailableProducts$1.I$2 = i10;
                                userDataSourceImpl$getAvailableProducts$1.I$3 = i11;
                                userDataSourceImpl$getAvailableProducts$1.label = 4;
                                products = productsRepository2.getProducts(userDataSourceImpl$getAvailableProducts$1);
                                if (products != coroutine_suspended) {
                                    list6 = list92;
                                    obj = products;
                                    defaultRaise9 = defaultRaise8;
                                    userEntity3 = userEntity2;
                                    List<ProductsEntity.Product> products22 = ((ProductsEntity) raise.bind((Either) obj)).getProducts();
                                    ArrayList arrayList32 = new ArrayList();
                                    while (r0.hasNext()) {
                                    }
                                    ArrayList arrayList42 = arrayList32;
                                    arrayList = arrayList42;
                                    if (arrayList instanceof Collection) {
                                    }
                                    it = arrayList.iterator();
                                    i12 = 0;
                                    while (it.hasNext()) {
                                    }
                                    if (i12 <= 1) {
                                    }
                                    ArrayList arrayList62 = arrayList42;
                                    ArrayList arrayList72 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList62, 10));
                                    it2 = arrayList62.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    Pair pair2 = TuplesKt.to(arrayList2, CollectionsKt.toSet(arrayList72));
                                    List list102 = (List) pair2.component1();
                                    Set set2 = (Set) pair2.component2();
                                    List<ProductsEntity.Product> list112 = list102;
                                    ArrayList arrayList82 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list112, 10));
                                    while (r2.hasNext()) {
                                    }
                                    ProductsEntity productsEntity22 = new ProductsEntity(arrayList82, set2);
                                    this.cachedProductsEntity = productsEntity22;
                                    defaultRaise9.complete();
                                    return new Either.Right(productsEntity22);
                                }
                                return coroutine_suspended;
                            } catch (RaiseCancellationException e3) {
                                e = e3;
                                defaultRaise2 = defaultRaise8;
                                defaultRaise2.complete();
                                return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            } catch (Throwable th3) {
                                th = th3;
                                defaultRaise = defaultRaise8;
                                defaultRaise.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                        }
                        i2 = userDataSourceImpl$getAvailableProducts$1.I$3;
                        i3 = userDataSourceImpl$getAvailableProducts$1.I$2;
                        i4 = userDataSourceImpl$getAvailableProducts$1.I$1;
                        int i24 = userDataSourceImpl$getAvailableProducts$1.I$0;
                        ?? r11 = (Raise) userDataSourceImpl$getAvailableProducts$1.L$3;
                        ?? r122 = (Raise) userDataSourceImpl$getAvailableProducts$1.L$2;
                        DefaultRaise defaultRaise13 = (DefaultRaise) userDataSourceImpl$getAvailableProducts$1.L$1;
                        list2 = (List) userDataSourceImpl$getAvailableProducts$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            i5 = i24;
                            defaultRaise3 = defaultRaise13;
                            defaultRaise5 = r122;
                            defaultRaise4 = r11;
                        } catch (RaiseCancellationException e4) {
                            e = e4;
                            defaultRaise2 = defaultRaise13;
                            defaultRaise2.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        } catch (Throwable th4) {
                            th = th4;
                            defaultRaise = defaultRaise13;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    UserEntity userEntity5 = (UserEntity) defaultRaise4.bind((Either) obj);
                    userDataSourceImpl$getAvailableProducts$1.L$0 = list2;
                    userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise3;
                    userDataSourceImpl$getAvailableProducts$1.L$2 = defaultRaise5;
                    userDataSourceImpl$getAvailableProducts$1.L$3 = defaultRaise5;
                    userDataSourceImpl$getAvailableProducts$1.L$4 = userEntity5;
                    userDataSourceImpl$getAvailableProducts$1.I$0 = i5;
                    userDataSourceImpl$getAvailableProducts$1.I$1 = i4;
                    userDataSourceImpl$getAvailableProducts$1.I$2 = i3;
                    userDataSourceImpl$getAvailableProducts$1.I$3 = i2;
                    userDataSourceImpl$getAvailableProducts$1.label = 2;
                    accountsNotBlocking = getAccountsNotBlocking(userDataSourceImpl$getAvailableProducts$1);
                    if (accountsNotBlocking != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userEntity = userEntity5;
                    obj = accountsNotBlocking;
                    defaultRaise6 = defaultRaise5;
                    i6 = i5;
                    i7 = i4;
                    list3 = list2;
                    defaultRaise7 = defaultRaise6;
                    List list82 = (List) defaultRaise7.bind((Either) obj);
                    userDataSourceImpl$getAvailableProducts$1.L$0 = SpillingKt.nullOutSpilledVariable(list3);
                    userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise3;
                    userDataSourceImpl$getAvailableProducts$1.L$2 = defaultRaise6;
                    userDataSourceImpl$getAvailableProducts$1.L$3 = defaultRaise6;
                    userDataSourceImpl$getAvailableProducts$1.L$4 = userEntity;
                    userDataSourceImpl$getAvailableProducts$1.L$5 = list82;
                    userDataSourceImpl$getAvailableProducts$1.I$0 = i6;
                    userDataSourceImpl$getAvailableProducts$1.I$1 = i7;
                    userDataSourceImpl$getAvailableProducts$1.I$2 = i3;
                    userDataSourceImpl$getAvailableProducts$1.I$3 = i2;
                    userDataSourceImpl$getAvailableProducts$1.label = 3;
                    activePortfolioApplications = getActivePortfolioApplications(list3, userDataSourceImpl$getAvailableProducts$1);
                    if (activePortfolioApplications != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
            }
            if (i != 0) {
            }
            UserEntity userEntity52 = (UserEntity) defaultRaise4.bind((Either) obj);
            userDataSourceImpl$getAvailableProducts$1.L$0 = list2;
            userDataSourceImpl$getAvailableProducts$1.L$1 = defaultRaise3;
            userDataSourceImpl$getAvailableProducts$1.L$2 = defaultRaise5;
            userDataSourceImpl$getAvailableProducts$1.L$3 = defaultRaise5;
            userDataSourceImpl$getAvailableProducts$1.L$4 = userEntity52;
            userDataSourceImpl$getAvailableProducts$1.I$0 = i5;
            userDataSourceImpl$getAvailableProducts$1.I$1 = i4;
            userDataSourceImpl$getAvailableProducts$1.I$2 = i3;
            userDataSourceImpl$getAvailableProducts$1.I$3 = i2;
            userDataSourceImpl$getAvailableProducts$1.label = 2;
            accountsNotBlocking = getAccountsNotBlocking(userDataSourceImpl$getAvailableProducts$1);
            if (accountsNotBlocking != coroutine_suspended) {
            }
        } catch (RaiseCancellationException e5) {
            e = e5;
        } catch (Throwable th5) {
            th = th5;
        }
        userDataSourceImpl$getAvailableProducts$1 = new UserDataSourceImpl$getAvailableProducts$1(this, continuation);
        Object obj4 = userDataSourceImpl$getAvailableProducts$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = userDataSourceImpl$getAvailableProducts$1.label;
    }

    @Override // com.moneyfarm.domain.datasource.UserDataSource
    public void clearProducts() {
        this.cachedProductsEntity = null;
    }
}

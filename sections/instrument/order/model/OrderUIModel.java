package com.moneyfarm.sections.instrument.order.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.moneyfarm.domain.DoubleExtensions;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.trading.CreditTypeEntity;
import com.moneyfarm.domain.entities.trading.MarketFeeTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountEntity;
import com.moneyfarm.domain.entities.trading.TradingAmountTypeEntity;
import com.moneyfarm.domain.entities.trading.TradingCancellation;
import com.moneyfarm.domain.entities.trading.TradingCostEntity;
import com.moneyfarm.domain.entities.trading.TradingCreditEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderDetailEntity;
import com.moneyfarm.domain.entities.trading.TradingReservationEntity;
import com.moneyfarm.domain.entities.trading.TradingTimeInForce;
import com.moneyfarm.domain.entities.trading.TradingTypeEntity;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.instrument.trading.InstrumentUtilsKt;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import org.apache.commons.lang3.StringUtils;

/* compiled from: OrderUIModel.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bk\b\u0087\b\u0018\u0000 \u009f\u00012\u00020\u0001:\u0004\u009e\u0001\u009f\u0001BÇ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020 \u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"\u0012\b\b\u0002\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010*\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010+\u001a\u00020\u0012\u0012\b\u0010,\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010-\u001a\u00020.\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u00100\u001a\u00020\u0006\u0012\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\"\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\"¢\u0006\u0004\b6\u00107J\u0006\u0010e\u001a\u00020\u0003J\b\u0010f\u001a\u0004\u0018\u00010\u0003J\u0006\u0010g\u001a\u00020\u0003J\b\u0010h\u001a\u0004\u0018\u00010\u0003J\u0010\u0010i\u001a\u00020\u00032\b\b\u0002\u0010j\u001a\u00020\u001cJ\u0006\u0010k\u001a\u00020\u0012J\b\u0010l\u001a\u00020\u0012H\u0002J\u0006\u0010m\u001a\u00020\u0012J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\r\u0010n\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010JJ\u0006\u0010o\u001a\u00020\u0012J\b\u0010p\u001a\u00020\u0012H\u0002J\b\u0010q\u001a\u00020\u0012H\u0002J\u0006\u0010r\u001a\u00020\u0012J\b\u0010s\u001a\u00020\u0012H\u0002J\u0010\u0010t\u001a\u00020\u00032\b\b\u0002\u0010u\u001a\u00020\u001cJ\b\u0010v\u001a\u0004\u0018\u00010\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\u0010\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010<J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0006HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010}\u001a\u00020\u000bHÆ\u0003J\u0016\u0010~\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eHÆ\u0003¢\u0006\u0002\u0010EJ\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0011\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010JJ\u0011\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010JJ\n\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010JJ\n\u0010\u0086\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\u001cHÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\u001eHÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020 HÆ\u0003J\u0010\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020#0\"HÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020%HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020'HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010JJ\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000bHÂ\u0003J\n\u0010\u0090\u0001\u001a\u00020\u0012HÂ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000bHÂ\u0003J\n\u0010\u0092\u0001\u001a\u00020.HÆ\u0003J\u0011\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0012HÂ\u0003¢\u0006\u0002\u0010JJ\n\u0010\u0094\u0001\u001a\u00020\u0006HÂ\u0003J\u0010\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u0002020\"HÂ\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u0002050\"HÆ\u0003J\u008c\u0003\u0010\u0098\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010+\u001a\u00020\u00122\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00100\u001a\u00020\u00062\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002020\"2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u00104\u001a\b\u0012\u0004\u0012\u0002050\"HÆ\u0001¢\u0006\u0003\u0010\u0099\u0001J\u0015\u0010\u009a\u0001\u001a\u00020\u001c2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0006HÖ\u0001J\n\u0010\u009d\u0001\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00109R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00109R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00109R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u001b\u0010\f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e¢\u0006\n\n\u0002\u0010F\u001a\u0004\bD\u0010ER\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010K\u001a\u0004\bI\u0010JR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010K\u001a\u0004\bL\u0010JR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00109R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u00109R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010K\u001a\u0004\bQ\u0010JR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010TR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u00109R\u0015\u0010)\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010K\u001a\u0004\b`\u0010JR\u0010\u0010*\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010-\u001a\u00020.¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0012\u0010/\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010KR\u000e\u00100\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u00103\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u00109R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002050\"¢\u0006\b\n\u0000\u001a\u0004\bd\u0010Z¨\u0006 \u0001"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "", "id", "", "portfolioId", "iconRes", "", "iconUrl", "iconPlaceholderRes", "instrumentId", "creationDate", "Ljava/util/Date;", "expireOn", "", "Lcom/moneyfarm/domain/entities/DateTime;", "timeInForce", "Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "currentPrice", "", "limitPrice", "nameStock", InstrumentTradingActivity.PARAM_INITIAL_ORDER_TYPE, "Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "orderTypeLabel", "filledPrice", "status", "Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;", "isLimitOrder", "", "cancellationRequest", "Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "side", "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "costs", "", "Lcom/moneyfarm/domain/entities/trading/TradingCostEntity;", "instrumentDetail", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;", "assetType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "currency", "fxRate", "priceUpdatedAt", "filledQuantity", "filledDate", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "filledAmount", "fractionalQuantityPrecision", "credits", "Lcom/moneyfarm/domain/entities/trading/TradingCreditEntity;", "rejectionSubtitle", "tradingReservation", "Lcom/moneyfarm/domain/entities/trading/TradingReservationEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/util/Date;Ljava/lang/Long;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;ZLcom/moneyfarm/domain/entities/trading/TradingCancellation;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Ljava/util/List;Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Date;DLjava/util/Date;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/lang/Double;ILjava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getPortfolioId", "getIconRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconUrl", "getIconPlaceholderRes", "()I", "getInstrumentId", "getCreationDate", "()Ljava/util/Date;", "getExpireOn", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimeInForce", "()Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;", "getCurrentPrice", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLimitPrice", "getNameStock", "getOrderType", "()Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;", "getOrderTypeLabel", "getFilledPrice", "getStatus", "()Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;", "()Z", "getCancellationRequest", "()Lcom/moneyfarm/domain/entities/trading/TradingCancellation;", "getSide", "()Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;", "getCosts", "()Ljava/util/List;", "getInstrumentDetail", "()Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;", "getAssetType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;", "getCurrency", "getFxRate", "getAmount", "()Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;", "getRejectionSubtitle", "getTradingReservation", "getTitleHeader", "getSubTitleHeader", "orderCostAmount", "getLastUpdatePrice", "quantityFormatted", "withTotal", "quantity", "calculateQuantity", "price", "localAmount", "totalAmount", "totalFees", "totalCredits", "totalWithholdingTaxCosts", "calculateTotalAmount", "orderCostAmountFormatted", "showSymbol", "getFxRateFormatted", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/String;Ljava/util/Date;Ljava/lang/Long;Lcom/moneyfarm/domain/entities/trading/TradingTimeInForce;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lcom/moneyfarm/domain/entities/trading/TradingTypeEntity;Ljava/lang/String;Ljava/lang/Double;Lcom/moneyfarm/sections/instrument/order/model/OrderStatus;ZLcom/moneyfarm/domain/entities/trading/TradingCancellation;Lcom/moneyfarm/sections/instrument/trading/model/InstrumentTradingFlowTypeUI;Ljava/util/List;Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/AssetTypeEntity;Ljava/lang/String;Ljava/lang/Double;Ljava/util/Date;DLjava/util/Date;Lcom/moneyfarm/domain/entities/trading/TradingAmountEntity;Ljava/lang/Double;ILjava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "InstrumentUiModel", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class OrderUIModel {
    private final TradingAmountEntity amount;
    private final AssetTypeEntity assetType;
    private final TradingCancellation cancellationRequest;
    private final List<TradingCostEntity> costs;
    private final Date creationDate;
    private final List<TradingCreditEntity> credits;
    private final String currency;
    private final Double currentPrice;
    private final Long expireOn;
    private final Double filledAmount;
    private final Date filledDate;
    private final Double filledPrice;
    private final double filledQuantity;
    private final int fractionalQuantityPrecision;
    private final Double fxRate;
    private final int iconPlaceholderRes;
    private final Integer iconRes;
    private final String iconUrl;
    private final String id;
    private final InstrumentUiModel instrumentDetail;
    private final String instrumentId;
    private final boolean isLimitOrder;
    private final Double limitPrice;
    private final String nameStock;
    private final TradingTypeEntity orderType;
    private final String orderTypeLabel;
    private final String portfolioId;
    private final Date priceUpdatedAt;
    private final String rejectionSubtitle;
    private final InstrumentTradingFlowTypeUI side;
    private final OrderStatus status;
    private final TradingTimeInForce timeInForce;
    private final List<TradingReservationEntity> tradingReservation;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<CreditTypeEntity> WITHHOLDING_TAX_CREDITS_TYPES = CollectionsKt.listOf((Object[]) new CreditTypeEntity[]{CreditTypeEntity.AccruedInterestWithholdingTax, CreditTypeEntity.IssueDiscountWithholdingTax});

    /* compiled from: OrderUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OrderStatus.values().length];
            try {
                iArr[OrderStatus.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrderStatus.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrderStatus.Filled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrderStatus.Rejected.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrderStatus.MissingResource.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OrderStatus.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OrderStatus.PartiallyFilledExpired.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OrderStatus.Cancelled.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OrderStatus.PartiallyFilledCancelled.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OrderStatus.Unknown.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OrderStatus.PartiallyFilled.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InstrumentTradingFlowTypeUI.values().length];
            try {
                iArr2[InstrumentTradingFlowTypeUI.Buy.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[InstrumentTradingFlowTypeUI.Sell.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* renamed from: component25, reason: from getter */
    private final Date getPriceUpdatedAt() {
        return this.priceUpdatedAt;
    }

    /* renamed from: component26, reason: from getter */
    private final double getFilledQuantity() {
        return this.filledQuantity;
    }

    /* renamed from: component27, reason: from getter */
    private final Date getFilledDate() {
        return this.filledDate;
    }

    /* renamed from: component29, reason: from getter */
    private final Double getFilledAmount() {
        return this.filledAmount;
    }

    /* renamed from: component30, reason: from getter */
    private final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    private final List<TradingCreditEntity> component31() {
        return this.credits;
    }

    public static /* synthetic */ OrderUIModel copy$default(OrderUIModel orderUIModel, String str, String str2, Integer num, String str3, int i, String str4, Date date, Long l, TradingTimeInForce tradingTimeInForce, Double d, Double d2, String str5, TradingTypeEntity tradingTypeEntity, String str6, Double d3, OrderStatus orderStatus, boolean z, TradingCancellation tradingCancellation, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, List list, InstrumentUiModel instrumentUiModel, AssetTypeEntity assetTypeEntity, String str7, Double d4, Date date2, double d5, Date date3, TradingAmountEntity tradingAmountEntity, Double d6, int i2, List list2, String str8, List list3, int i3, int i4, Object obj) {
        List list4;
        String str9;
        TradingCancellation tradingCancellation2;
        InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI2;
        List list5;
        InstrumentUiModel instrumentUiModel2;
        AssetTypeEntity assetTypeEntity2;
        String str10;
        Double d7;
        Date date4;
        double d8;
        Date date5;
        Double d9;
        int i5;
        List list6;
        TradingAmountEntity tradingAmountEntity2;
        Integer num2;
        String str11;
        int i6;
        String str12;
        Date date6;
        Long l2;
        TradingTimeInForce tradingTimeInForce2;
        Double d10;
        String str13;
        TradingTypeEntity tradingTypeEntity2;
        String str14;
        OrderStatus orderStatus2;
        boolean z2;
        Double d11;
        String str15;
        String str16 = (i3 & 1) != 0 ? orderUIModel.id : str;
        String str17 = (i3 & 2) != 0 ? orderUIModel.portfolioId : str2;
        Integer num3 = (i3 & 4) != 0 ? orderUIModel.iconRes : num;
        String str18 = (i3 & 8) != 0 ? orderUIModel.iconUrl : str3;
        int i7 = (i3 & 16) != 0 ? orderUIModel.iconPlaceholderRes : i;
        String str19 = (i3 & 32) != 0 ? orderUIModel.instrumentId : str4;
        Date date7 = (i3 & 64) != 0 ? orderUIModel.creationDate : date;
        Long l3 = (i3 & 128) != 0 ? orderUIModel.expireOn : l;
        TradingTimeInForce tradingTimeInForce3 = (i3 & 256) != 0 ? orderUIModel.timeInForce : tradingTimeInForce;
        Double d12 = (i3 & 512) != 0 ? orderUIModel.currentPrice : d;
        Double d13 = (i3 & 1024) != 0 ? orderUIModel.limitPrice : d2;
        String str20 = (i3 & 2048) != 0 ? orderUIModel.nameStock : str5;
        TradingTypeEntity tradingTypeEntity3 = (i3 & 4096) != 0 ? orderUIModel.orderType : tradingTypeEntity;
        String str21 = (i3 & 8192) != 0 ? orderUIModel.orderTypeLabel : str6;
        String str22 = str16;
        Double d14 = (i3 & 16384) != 0 ? orderUIModel.filledPrice : d3;
        OrderStatus orderStatus3 = (i3 & 32768) != 0 ? orderUIModel.status : orderStatus;
        boolean z3 = (i3 & 65536) != 0 ? orderUIModel.isLimitOrder : z;
        TradingCancellation tradingCancellation3 = (i3 & 131072) != 0 ? orderUIModel.cancellationRequest : tradingCancellation;
        InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI3 = (i3 & 262144) != 0 ? orderUIModel.side : instrumentTradingFlowTypeUI;
        List list7 = (i3 & 524288) != 0 ? orderUIModel.costs : list;
        InstrumentUiModel instrumentUiModel3 = (i3 & 1048576) != 0 ? orderUIModel.instrumentDetail : instrumentUiModel;
        AssetTypeEntity assetTypeEntity3 = (i3 & 2097152) != 0 ? orderUIModel.assetType : assetTypeEntity;
        String str23 = (i3 & 4194304) != 0 ? orderUIModel.currency : str7;
        Double d15 = (i3 & 8388608) != 0 ? orderUIModel.fxRate : d4;
        Date date8 = (i3 & 16777216) != 0 ? orderUIModel.priceUpdatedAt : date2;
        Double d16 = d14;
        double d17 = (i3 & 33554432) != 0 ? orderUIModel.filledQuantity : d5;
        Date date9 = (i3 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? orderUIModel.filledDate : date3;
        TradingAmountEntity tradingAmountEntity3 = (i3 & 134217728) != 0 ? orderUIModel.amount : tradingAmountEntity;
        Date date10 = date9;
        Double d18 = (i3 & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? orderUIModel.filledAmount : d6;
        int i8 = (i3 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 ? orderUIModel.fractionalQuantityPrecision : i2;
        List list8 = (i3 & 1073741824) != 0 ? orderUIModel.credits : list2;
        String str24 = (i3 & Integer.MIN_VALUE) != 0 ? orderUIModel.rejectionSubtitle : str8;
        if ((i4 & 1) != 0) {
            str9 = str24;
            list4 = orderUIModel.tradingReservation;
            instrumentTradingFlowTypeUI2 = instrumentTradingFlowTypeUI3;
            list5 = list7;
            instrumentUiModel2 = instrumentUiModel3;
            assetTypeEntity2 = assetTypeEntity3;
            str10 = str23;
            d7 = d15;
            date4 = date8;
            d8 = d17;
            date5 = date10;
            d9 = d18;
            i5 = i8;
            list6 = list8;
            tradingAmountEntity2 = tradingAmountEntity3;
            str11 = str18;
            i6 = i7;
            str12 = str19;
            date6 = date7;
            l2 = l3;
            tradingTimeInForce2 = tradingTimeInForce3;
            d10 = d13;
            str13 = str20;
            tradingTypeEntity2 = tradingTypeEntity3;
            str14 = str21;
            orderStatus2 = orderStatus3;
            z2 = z3;
            tradingCancellation2 = tradingCancellation3;
            d11 = d16;
            str15 = str17;
            num2 = num3;
        } else {
            list4 = list3;
            str9 = str24;
            tradingCancellation2 = tradingCancellation3;
            instrumentTradingFlowTypeUI2 = instrumentTradingFlowTypeUI3;
            list5 = list7;
            instrumentUiModel2 = instrumentUiModel3;
            assetTypeEntity2 = assetTypeEntity3;
            str10 = str23;
            d7 = d15;
            date4 = date8;
            d8 = d17;
            date5 = date10;
            d9 = d18;
            i5 = i8;
            list6 = list8;
            tradingAmountEntity2 = tradingAmountEntity3;
            num2 = num3;
            str11 = str18;
            i6 = i7;
            str12 = str19;
            date6 = date7;
            l2 = l3;
            tradingTimeInForce2 = tradingTimeInForce3;
            d10 = d13;
            str13 = str20;
            tradingTypeEntity2 = tradingTypeEntity3;
            str14 = str21;
            orderStatus2 = orderStatus3;
            z2 = z3;
            d11 = d16;
            str15 = str17;
        }
        return orderUIModel.copy(str22, str15, num2, str11, i6, str12, date6, l2, tradingTimeInForce2, d12, d10, str13, tradingTypeEntity2, str14, d11, orderStatus2, z2, tradingCancellation2, instrumentTradingFlowTypeUI2, list5, instrumentUiModel2, assetTypeEntity2, str10, d7, date4, d8, date5, tradingAmountEntity2, d9, i5, list6, str9, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final Double getCurrentPrice() {
        return this.currentPrice;
    }

    /* renamed from: component11, reason: from getter */
    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    /* renamed from: component12, reason: from getter */
    public final String getNameStock() {
        return this.nameStock;
    }

    /* renamed from: component13, reason: from getter */
    public final TradingTypeEntity getOrderType() {
        return this.orderType;
    }

    /* renamed from: component14, reason: from getter */
    public final String getOrderTypeLabel() {
        return this.orderTypeLabel;
    }

    /* renamed from: component15, reason: from getter */
    public final Double getFilledPrice() {
        return this.filledPrice;
    }

    /* renamed from: component16, reason: from getter */
    public final OrderStatus getStatus() {
        return this.status;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getIsLimitOrder() {
        return this.isLimitOrder;
    }

    /* renamed from: component18, reason: from getter */
    public final TradingCancellation getCancellationRequest() {
        return this.cancellationRequest;
    }

    /* renamed from: component19, reason: from getter */
    public final InstrumentTradingFlowTypeUI getSide() {
        return this.side;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final List<TradingCostEntity> component20() {
        return this.costs;
    }

    /* renamed from: component21, reason: from getter */
    public final InstrumentUiModel getInstrumentDetail() {
        return this.instrumentDetail;
    }

    /* renamed from: component22, reason: from getter */
    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    /* renamed from: component23, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component24, reason: from getter */
    public final Double getFxRate() {
        return this.fxRate;
    }

    /* renamed from: component28, reason: from getter */
    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    /* renamed from: component32, reason: from getter */
    public final String getRejectionSubtitle() {
        return this.rejectionSubtitle;
    }

    public final List<TradingReservationEntity> component33() {
        return this.tradingReservation;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    /* renamed from: component6, reason: from getter */
    public final String getInstrumentId() {
        return this.instrumentId;
    }

    /* renamed from: component7, reason: from getter */
    public final Date getCreationDate() {
        return this.creationDate;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getExpireOn() {
        return this.expireOn;
    }

    /* renamed from: component9, reason: from getter */
    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final OrderUIModel copy(String id, String portfolioId, Integer iconRes, String iconUrl, int iconPlaceholderRes, String instrumentId, Date creationDate, Long expireOn, TradingTimeInForce timeInForce, Double currentPrice, Double limitPrice, String nameStock, TradingTypeEntity orderType, String orderTypeLabel, Double filledPrice, OrderStatus status, boolean isLimitOrder, TradingCancellation cancellationRequest, InstrumentTradingFlowTypeUI side, List<TradingCostEntity> costs, InstrumentUiModel instrumentDetail, AssetTypeEntity assetType, String currency, Double fxRate, Date priceUpdatedAt, double filledQuantity, Date filledDate, TradingAmountEntity amount, Double filledAmount, int fractionalQuantityPrecision, List<TradingCreditEntity> credits, String rejectionSubtitle, List<TradingReservationEntity> tradingReservation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(creationDate, "creationDate");
        Intrinsics.checkNotNullParameter(nameStock, "nameStock");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(orderTypeLabel, "orderTypeLabel");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(cancellationRequest, "cancellationRequest");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(costs, "costs");
        Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(credits, "credits");
        Intrinsics.checkNotNullParameter(tradingReservation, "tradingReservation");
        return new OrderUIModel(id, portfolioId, iconRes, iconUrl, iconPlaceholderRes, instrumentId, creationDate, expireOn, timeInForce, currentPrice, limitPrice, nameStock, orderType, orderTypeLabel, filledPrice, status, isLimitOrder, cancellationRequest, side, costs, instrumentDetail, assetType, currency, fxRate, priceUpdatedAt, filledQuantity, filledDate, amount, filledAmount, fractionalQuantityPrecision, credits, rejectionSubtitle, tradingReservation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderUIModel)) {
            return false;
        }
        OrderUIModel orderUIModel = (OrderUIModel) other;
        return Intrinsics.areEqual(this.id, orderUIModel.id) && Intrinsics.areEqual(this.portfolioId, orderUIModel.portfolioId) && Intrinsics.areEqual(this.iconRes, orderUIModel.iconRes) && Intrinsics.areEqual(this.iconUrl, orderUIModel.iconUrl) && this.iconPlaceholderRes == orderUIModel.iconPlaceholderRes && Intrinsics.areEqual(this.instrumentId, orderUIModel.instrumentId) && Intrinsics.areEqual(this.creationDate, orderUIModel.creationDate) && Intrinsics.areEqual(this.expireOn, orderUIModel.expireOn) && this.timeInForce == orderUIModel.timeInForce && Intrinsics.areEqual((Object) this.currentPrice, (Object) orderUIModel.currentPrice) && Intrinsics.areEqual((Object) this.limitPrice, (Object) orderUIModel.limitPrice) && Intrinsics.areEqual(this.nameStock, orderUIModel.nameStock) && this.orderType == orderUIModel.orderType && Intrinsics.areEqual(this.orderTypeLabel, orderUIModel.orderTypeLabel) && Intrinsics.areEqual((Object) this.filledPrice, (Object) orderUIModel.filledPrice) && this.status == orderUIModel.status && this.isLimitOrder == orderUIModel.isLimitOrder && Intrinsics.areEqual(this.cancellationRequest, orderUIModel.cancellationRequest) && this.side == orderUIModel.side && Intrinsics.areEqual(this.costs, orderUIModel.costs) && Intrinsics.areEqual(this.instrumentDetail, orderUIModel.instrumentDetail) && this.assetType == orderUIModel.assetType && Intrinsics.areEqual(this.currency, orderUIModel.currency) && Intrinsics.areEqual((Object) this.fxRate, (Object) orderUIModel.fxRate) && Intrinsics.areEqual(this.priceUpdatedAt, orderUIModel.priceUpdatedAt) && Double.compare(this.filledQuantity, orderUIModel.filledQuantity) == 0 && Intrinsics.areEqual(this.filledDate, orderUIModel.filledDate) && Intrinsics.areEqual(this.amount, orderUIModel.amount) && Intrinsics.areEqual((Object) this.filledAmount, (Object) orderUIModel.filledAmount) && this.fractionalQuantityPrecision == orderUIModel.fractionalQuantityPrecision && Intrinsics.areEqual(this.credits, orderUIModel.credits) && Intrinsics.areEqual(this.rejectionSubtitle, orderUIModel.rejectionSubtitle) && Intrinsics.areEqual(this.tradingReservation, orderUIModel.tradingReservation);
    }

    public int hashCode() {
        int hashCode = ((this.id.hashCode() * 31) + this.portfolioId.hashCode()) * 31;
        Integer num = this.iconRes;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.iconUrl;
        int hashCode3 = (((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.iconPlaceholderRes)) * 31;
        String str2 = this.instrumentId;
        int hashCode4 = (((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.creationDate.hashCode()) * 31;
        Long l = this.expireOn;
        int hashCode5 = (hashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        TradingTimeInForce tradingTimeInForce = this.timeInForce;
        int hashCode6 = (hashCode5 + (tradingTimeInForce == null ? 0 : tradingTimeInForce.hashCode())) * 31;
        Double d = this.currentPrice;
        int hashCode7 = (hashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.limitPrice;
        int hashCode8 = (((((((hashCode7 + (d2 == null ? 0 : d2.hashCode())) * 31) + this.nameStock.hashCode()) * 31) + this.orderType.hashCode()) * 31) + this.orderTypeLabel.hashCode()) * 31;
        Double d3 = this.filledPrice;
        int hashCode9 = (((((((((((((((((hashCode8 + (d3 == null ? 0 : d3.hashCode())) * 31) + this.status.hashCode()) * 31) + Boolean.hashCode(this.isLimitOrder)) * 31) + this.cancellationRequest.hashCode()) * 31) + this.side.hashCode()) * 31) + this.costs.hashCode()) * 31) + this.instrumentDetail.hashCode()) * 31) + this.assetType.hashCode()) * 31) + this.currency.hashCode()) * 31;
        Double d4 = this.fxRate;
        int hashCode10 = (hashCode9 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Date date = this.priceUpdatedAt;
        int hashCode11 = (((hashCode10 + (date == null ? 0 : date.hashCode())) * 31) + Double.hashCode(this.filledQuantity)) * 31;
        Date date2 = this.filledDate;
        int hashCode12 = (((hashCode11 + (date2 == null ? 0 : date2.hashCode())) * 31) + this.amount.hashCode()) * 31;
        Double d5 = this.filledAmount;
        int hashCode13 = (((((hashCode12 + (d5 == null ? 0 : d5.hashCode())) * 31) + Integer.hashCode(this.fractionalQuantityPrecision)) * 31) + this.credits.hashCode()) * 31;
        String str3 = this.rejectionSubtitle;
        return ((hashCode13 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.tradingReservation.hashCode();
    }

    public String toString() {
        return "OrderUIModel(id=" + this.id + ", portfolioId=" + this.portfolioId + ", iconRes=" + this.iconRes + ", iconUrl=" + this.iconUrl + ", iconPlaceholderRes=" + this.iconPlaceholderRes + ", instrumentId=" + this.instrumentId + ", creationDate=" + this.creationDate + ", expireOn=" + this.expireOn + ", timeInForce=" + this.timeInForce + ", currentPrice=" + this.currentPrice + ", limitPrice=" + this.limitPrice + ", nameStock=" + this.nameStock + ", orderType=" + this.orderType + ", orderTypeLabel=" + this.orderTypeLabel + ", filledPrice=" + this.filledPrice + ", status=" + this.status + ", isLimitOrder=" + this.isLimitOrder + ", cancellationRequest=" + this.cancellationRequest + ", side=" + this.side + ", costs=" + this.costs + ", instrumentDetail=" + this.instrumentDetail + ", assetType=" + this.assetType + ", currency=" + this.currency + ", fxRate=" + this.fxRate + ", priceUpdatedAt=" + this.priceUpdatedAt + ", filledQuantity=" + this.filledQuantity + ", filledDate=" + this.filledDate + ", amount=" + this.amount + ", filledAmount=" + this.filledAmount + ", fractionalQuantityPrecision=" + this.fractionalQuantityPrecision + ", credits=" + this.credits + ", rejectionSubtitle=" + this.rejectionSubtitle + ", tradingReservation=" + this.tradingReservation + ")";
    }

    public OrderUIModel(String id, String portfolioId, Integer num, String str, int i, String str2, Date creationDate, Long l, TradingTimeInForce tradingTimeInForce, Double d, Double d2, String nameStock, TradingTypeEntity orderType, String orderTypeLabel, Double d3, OrderStatus status, boolean z, TradingCancellation cancellationRequest, InstrumentTradingFlowTypeUI side, List<TradingCostEntity> costs, InstrumentUiModel instrumentDetail, AssetTypeEntity assetType, String currency, Double d4, Date date, double d5, Date date2, TradingAmountEntity amount, Double d6, int i2, List<TradingCreditEntity> credits, String str3, List<TradingReservationEntity> tradingReservation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(creationDate, "creationDate");
        Intrinsics.checkNotNullParameter(nameStock, "nameStock");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        Intrinsics.checkNotNullParameter(orderTypeLabel, "orderTypeLabel");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(cancellationRequest, "cancellationRequest");
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(costs, "costs");
        Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(credits, "credits");
        Intrinsics.checkNotNullParameter(tradingReservation, "tradingReservation");
        this.id = id;
        this.portfolioId = portfolioId;
        this.iconRes = num;
        this.iconUrl = str;
        this.iconPlaceholderRes = i;
        this.instrumentId = str2;
        this.creationDate = creationDate;
        this.expireOn = l;
        this.timeInForce = tradingTimeInForce;
        this.currentPrice = d;
        this.limitPrice = d2;
        this.nameStock = nameStock;
        this.orderType = orderType;
        this.orderTypeLabel = orderTypeLabel;
        this.filledPrice = d3;
        this.status = status;
        this.isLimitOrder = z;
        this.cancellationRequest = cancellationRequest;
        this.side = side;
        this.costs = costs;
        this.instrumentDetail = instrumentDetail;
        this.assetType = assetType;
        this.currency = currency;
        this.fxRate = d4;
        this.priceUpdatedAt = date;
        this.filledQuantity = d5;
        this.filledDate = date2;
        this.amount = amount;
        this.filledAmount = d6;
        this.fractionalQuantityPrecision = i2;
        this.credits = credits;
        this.rejectionSubtitle = str3;
        this.tradingReservation = tradingReservation;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final Integer getIconRes() {
        return this.iconRes;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getIconPlaceholderRes() {
        return this.iconPlaceholderRes;
    }

    public final String getInstrumentId() {
        return this.instrumentId;
    }

    public final Date getCreationDate() {
        return this.creationDate;
    }

    public final Long getExpireOn() {
        return this.expireOn;
    }

    public final TradingTimeInForce getTimeInForce() {
        return this.timeInForce;
    }

    public final Double getCurrentPrice() {
        return this.currentPrice;
    }

    public final Double getLimitPrice() {
        return this.limitPrice;
    }

    public final String getNameStock() {
        return this.nameStock;
    }

    public final TradingTypeEntity getOrderType() {
        return this.orderType;
    }

    public final String getOrderTypeLabel() {
        return this.orderTypeLabel;
    }

    public final Double getFilledPrice() {
        return this.filledPrice;
    }

    public final OrderStatus getStatus() {
        return this.status;
    }

    public final boolean isLimitOrder() {
        return this.isLimitOrder;
    }

    public final TradingCancellation getCancellationRequest() {
        return this.cancellationRequest;
    }

    public final InstrumentTradingFlowTypeUI getSide() {
        return this.side;
    }

    public final List<TradingCostEntity> getCosts() {
        return this.costs;
    }

    public /* synthetic */ OrderUIModel(String str, String str2, Integer num, String str3, int i, String str4, Date date, Long l, TradingTimeInForce tradingTimeInForce, Double d, Double d2, String str5, TradingTypeEntity tradingTypeEntity, String str6, Double d3, OrderStatus orderStatus, boolean z, TradingCancellation tradingCancellation, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI, List list, InstrumentUiModel instrumentUiModel, AssetTypeEntity assetTypeEntity, String str7, Double d4, Date date2, double d5, Date date3, TradingAmountEntity tradingAmountEntity, Double d6, int i2, List list2, String str8, List list3, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, num, str3, i, str4, date, l, tradingTimeInForce, d, d2, str5, tradingTypeEntity, str6, d3, orderStatus, z, tradingCancellation, instrumentTradingFlowTypeUI, list, (i3 & 1048576) != 0 ? InstrumentUiModel.None.INSTANCE : instrumentUiModel, assetTypeEntity, str7, d4, date2, d5, date3, tradingAmountEntity, d6, i2, list2, (i3 & Integer.MIN_VALUE) != 0 ? null : str8, list3);
    }

    public final InstrumentUiModel getInstrumentDetail() {
        return this.instrumentDetail;
    }

    public final AssetTypeEntity getAssetType() {
        return this.assetType;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Double getFxRate() {
        return this.fxRate;
    }

    public final TradingAmountEntity getAmount() {
        return this.amount;
    }

    public final String getRejectionSubtitle() {
        return this.rejectionSubtitle;
    }

    public final List<TradingReservationEntity> getTradingReservation() {
        return this.tradingReservation;
    }

    public final String getTitleHeader() {
        return this.side.getLabel() + StringUtils.SPACE + this.nameStock;
    }

    public final String getSubTitleHeader() {
        String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(this.creationDate);
        String formatTimeShort = MfStringUtils.INSTANCE.formatTimeShort(this.creationDate);
        if (formatDateMedium == null || formatTimeShort == null) {
            return null;
        }
        return formatDateMedium + ", " + formatTimeShort;
    }

    public final String orderCostAmount() {
        return orderCostAmountFormatted(false);
    }

    public final String getLastUpdatePrice() {
        return MfStringUtils.INSTANCE.formatTimeShort(this.priceUpdatedAt);
    }

    public static /* synthetic */ String quantityFormatted$default(OrderUIModel orderUIModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return orderUIModel.quantityFormatted(z);
    }

    public final String quantityFormatted(boolean withTotal) {
        switch (WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return InstrumentUtilsKt.parseWithFractional(Double.valueOf(quantity()), this.fractionalQuantityPrecision);
            case 11:
                if (withTotal) {
                    return MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(quantity()), this.fractionalQuantityPrecision, 0, 4, null) + DomExceptionUtils.SEPARATOR + MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(calculateQuantity()), this.fractionalQuantityPrecision, 0, 4, null);
                }
                return MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, Double.valueOf(quantity()), this.fractionalQuantityPrecision, 0, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final double quantity() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 8:
            case 10:
                return calculateQuantity();
            case 3:
            case 7:
            case 9:
            case 11:
                return this.filledQuantity;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final double calculateQuantity() {
        if (this.amount.getType() == TradingAmountTypeEntity.Quantity) {
            return DoubleExtensions.INSTANCE.round(this.amount.getValue(), this.fractionalQuantityPrecision);
        }
        if (this.amount.getValue() <= 0.0d || price() <= 0.0d) {
            return 0.0d;
        }
        return DoubleExtensions.INSTANCE.round(this.amount.getValue() / price(), this.fractionalQuantityPrecision);
    }

    public final double price() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()];
        if (i == 3 || i == 7 || i == 9 || i == 11) {
            Double d = this.filledPrice;
            return d != null ? d.doubleValue() : currentPrice();
        }
        return currentPrice();
    }

    private final double currentPrice() {
        Double d = this.isLimitOrder ? this.limitPrice : this.currentPrice;
        if (d != null) {
            return d.doubleValue();
        }
        return 0.0d;
    }

    public final Double localAmount() {
        Double d = this.fxRate;
        if (d == null) {
            return null;
        }
        return Double.valueOf(totalAmount() * d.doubleValue());
    }

    public final double totalAmount() {
        double calculateQuantity;
        InstrumentUiModel.SecondaryMarketBond secondaryMarketBond;
        TradingOrderDetailEntity.AccruedInterest accruedInterest;
        double doubleValue;
        TradingOrderDetailEntity.AccruedInterest accruedInterest2;
        switch (WhenMappings.$EnumSwitchMapping$0[this.status.ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 8:
            case 10:
                calculateQuantity = calculateQuantity() * price();
                InstrumentUiModel instrumentUiModel = this.instrumentDetail;
                secondaryMarketBond = instrumentUiModel instanceof InstrumentUiModel.SecondaryMarketBond ? (InstrumentUiModel.SecondaryMarketBond) instrumentUiModel : null;
                if (secondaryMarketBond != null && (accruedInterest = secondaryMarketBond.getAccruedInterest()) != null) {
                    doubleValue = accruedInterest.getAmount().doubleValue();
                    break;
                } else {
                    return calculateQuantity;
                }
            case 3:
            case 7:
            case 9:
            case 11:
                calculateQuantity = this.filledQuantity * price();
                InstrumentUiModel instrumentUiModel2 = this.instrumentDetail;
                secondaryMarketBond = instrumentUiModel2 instanceof InstrumentUiModel.SecondaryMarketBond ? (InstrumentUiModel.SecondaryMarketBond) instrumentUiModel2 : null;
                if (secondaryMarketBond != null && (accruedInterest2 = secondaryMarketBond.getAccruedInterest()) != null) {
                    doubleValue = accruedInterest2.getAmount().doubleValue();
                    break;
                } else {
                    return calculateQuantity;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return calculateQuantity + doubleValue;
    }

    private final double totalFees() {
        Iterator<T> it = this.costs.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((TradingCostEntity) it.next()).getValue();
        }
        return d;
    }

    private final double totalCredits() {
        Iterator<T> it = this.credits.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += ((TradingCreditEntity) it.next()).getValue();
        }
        return d;
    }

    public final double totalWithholdingTaxCosts() {
        List<TradingCreditEntity> list = this.credits;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (WITHHOLDING_TAX_CREDITS_TYPES.contains(((TradingCreditEntity) obj).getType())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        double d = 0.0d;
        double d2 = 0.0d;
        while (it.hasNext()) {
            d2 += ((TradingCreditEntity) it.next()).getValue();
        }
        List<TradingCostEntity> list2 = this.costs;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (ArraysKt.contains(MarketFeeTypeEntity.INSTANCE.getWithholdingTaxTypes(), ((TradingCostEntity) obj2).getType())) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            d += ((TradingCostEntity) it2.next()).getValue();
        }
        return d - d2;
    }

    private final double calculateTotalAmount() {
        int i = WhenMappings.$EnumSwitchMapping$1[this.side.ordinal()];
        if (i == 1) {
            Double localAmount = localAmount();
            return ((localAmount != null ? localAmount.doubleValue() : totalAmount()) + totalFees()) - totalCredits();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Double localAmount2 = localAmount();
        return ((localAmount2 != null ? localAmount2.doubleValue() : totalAmount()) - totalFees()) + totalCredits();
    }

    public static /* synthetic */ String orderCostAmountFormatted$default(OrderUIModel orderUIModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return orderUIModel.orderCostAmountFormatted(z);
    }

    public final String orderCostAmountFormatted(boolean showSymbol) {
        return OrderUIModelKt.access$formatAmountByTypeFlow(calculateTotalAmount(), this.side, showSymbol);
    }

    public final String getFxRateFormatted() {
        Double d = this.fxRate;
        if (d == null) {
            return null;
        }
        d.doubleValue();
        return MfStringUtils.INSTANCE.formatFxRate(this.currency, I18n.INSTANCE.getCurrencyCode(I18n.INSTANCE.getPlatformData()), this.fxRate);
    }

    /* compiled from: OrderUIModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;", "", "None", "GSBond", "SecondaryMarketBond", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$GSBond;", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$None;", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$SecondaryMarketBond;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface InstrumentUiModel {

        /* compiled from: OrderUIModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$None;", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class None implements InstrumentUiModel {
            public static final int $stable = 0;
            public static final None INSTANCE = new None();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof None)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1841329074;
            }

            public String toString() {
                return "None";
            }

            private None() {
            }
        }

        /* compiled from: OrderUIModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$GSBond;", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;", "issueDate", "Ljava/util/Date;", "maturityDate", "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "getIssueDate", "()Ljava/util/Date;", "getMaturityDate", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class GSBond implements InstrumentUiModel {
            public static final int $stable = 8;
            private final Date issueDate;
            private final Date maturityDate;

            public GSBond(Date date, Date date2) {
                this.issueDate = date;
                this.maturityDate = date2;
            }

            public final Date getIssueDate() {
                return this.issueDate;
            }

            public final Date getMaturityDate() {
                return this.maturityDate;
            }
        }

        /* compiled from: OrderUIModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel$SecondaryMarketBond;", "Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$InstrumentUiModel;", "accruedInterest", "Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;", "<init>", "(Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;)V", "getAccruedInterest", "()Lcom/moneyfarm/domain/entities/trading/TradingOrderDetailEntity$AccruedInterest;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class SecondaryMarketBond implements InstrumentUiModel {
            public static final int $stable = 8;
            private final TradingOrderDetailEntity.AccruedInterest accruedInterest;

            public SecondaryMarketBond(TradingOrderDetailEntity.AccruedInterest accruedInterest) {
                this.accruedInterest = accruedInterest;
            }

            public final TradingOrderDetailEntity.AccruedInterest getAccruedInterest() {
                return this.accruedInterest;
            }
        }
    }

    /* compiled from: OrderUIModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/instrument/order/model/OrderUIModel$Companion;", "", "<init>", "()V", "WITHHOLDING_TAX_CREDITS_TYPES", "", "Lcom/moneyfarm/domain/entities/trading/CreditTypeEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

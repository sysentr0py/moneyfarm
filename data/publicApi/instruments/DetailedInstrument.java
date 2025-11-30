package com.moneyfarm.data.publicApi.instruments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.room.FtsOptions;
import com.google.gson.annotations.SerializedName;
import com.moneyfarm.data.publicApi.instruments.DetailedInstrument;
import com.moneyfarm.data.publicApi.trading.TradingType;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import io.sentry.protocol.Request;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: DetailedInstrument.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\be\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u0000 ²\u00012\u00020\u0001:$¡\u0001¢\u0001£\u0001¤\u0001¥\u0001¦\u0001§\u0001¨\u0001©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001B\u0085\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0019\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\u0006\u0010%\u001a\u00020&\u0012\u0006\u0010'\u001a\u00020(\u0012\u0006\u0010)\u001a\u00020*¢\u0006\u0004\b+\u0010,BÃ\u0002\b\u0010\u0012\u0006\u0010-\u001a\u00020*\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001d\u0012\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0019\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010&\u0012\b\u0010'\u001a\u0004\u0018\u00010(\u0012\u0006\u0010)\u001a\u00020*\u0012\b\u0010.\u001a\u0004\u0018\u00010/¢\u0006\u0004\b+\u00100J\t\u0010v\u001a\u00020\u0003HÆ\u0003J\t\u0010w\u001a\u00020\u0003HÆ\u0003J\t\u0010x\u001a\u00020\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010z\u001a\u00020\u0003HÆ\u0003J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010\u007f\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u0010XJ\u0010\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019HÆ\u0003J\u0010\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010\u008b\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\u001dHÆ\u0003J\u0010\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0019HÆ\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010$HÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020&HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020(HÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020*HÆ\u0003JÆ\u0002\u0010\u0092\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001d2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00192\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*HÆ\u0001¢\u0006\u0003\u0010\u0093\u0001J\u0016\u0010\u0094\u0001\u001a\u00030\u0095\u00012\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0097\u0001\u001a\u00020*HÖ\u0001J\n\u0010\u0098\u0001\u001a\u00020\u0003HÖ\u0001J-\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u009b\u0001\u001a\u00020\u00002\b\u0010\u009c\u0001\u001a\u00030\u009d\u00012\b\u0010\u009e\u0001\u001a\u00030\u009f\u0001H\u0001¢\u0006\u0003\b \u0001R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b5\u00102\u001a\u0004\b6\u00104R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b7\u00102\u001a\u0004\b8\u00104R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b9\u00102\u001a\u0004\b:\u00104R\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b;\u00102\u001a\u0004\b<\u00104R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b=\u00102\u001a\u0004\b>\u00104R\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b?\u00102\u001a\u0004\b@\u00104R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bA\u00102\u001a\u0004\bB\u0010CR\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bD\u00102\u001a\u0004\bE\u0010FR\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bG\u00102\u001a\u0004\bH\u00104R\u001c\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bI\u00102\u001a\u0004\bJ\u00104R\u001c\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bK\u00102\u001a\u0004\bL\u00104R\u001c\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bM\u00102\u001a\u0004\bN\u00104R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bO\u00102\u001a\u0004\bP\u0010QR\u001c\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bR\u00102\u001a\u0004\bS\u00104R\u001c\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bT\u00102\u001a\u0004\bU\u00104R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010Y\u0012\u0004\bV\u00102\u001a\u0004\bW\u0010XR\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bZ\u00102\u001a\u0004\b[\u0010\\R\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b]\u00102\u001a\u0004\b^\u0010\\R\u001c\u0010\u001c\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b_\u00102\u001a\u0004\b`\u0010aR\u001c\u0010\u001e\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bb\u00102\u001a\u0004\bc\u0010aR\u001c\u0010\u001f\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bd\u00102\u001a\u0004\be\u0010aR\u001c\u0010 \u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bf\u00102\u001a\u0004\bg\u0010aR\"\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bh\u00102\u001a\u0004\bi\u0010\\R\u001e\u0010#\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bj\u00102\u001a\u0004\bk\u0010lR\u001c\u0010%\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bm\u00102\u001a\u0004\bn\u0010oR\u001c\u0010'\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bp\u00102\u001a\u0004\bq\u0010rR\u001c\u0010)\u001a\u00020*8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bs\u00102\u001a\u0004\bt\u0010u¨\u0006³\u0001"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "", "id", "", "name", "displayName", "logo", "isin", "exchange", "currency", "price", "Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "priceHistory", "Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;", "description", "assetClassID", "assetClassName", "assetClassSpecification", "assetType", "Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "issuer", "issuerCountryCode", "averageBidOfferSpread", "", "geographies", "", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentExtra;", "sectors", "minimumInitialAmount", "", "minimumInitialQuantity", "minimumAdditionalQuantity", "minimumAdditionalAmount", "supportedOrderTypes", "Lcom/moneyfarm/data/publicApi/trading/TradingType;", "tickSize", "Ljava/math/BigDecimal;", "complexityClassification", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Complexity;", "details", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;", "fractionalQuantityPrecision", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Complexity;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Complexity;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId$annotations", "()V", "getId", "()Ljava/lang/String;", "getName$annotations", "getName", "getDisplayName$annotations", "getDisplayName", "getLogo$annotations", "getLogo", "getIsin$annotations", "getIsin", "getExchange$annotations", "getExchange", "getCurrency$annotations", "getCurrency", "getPrice$annotations", "getPrice", "()Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;", "getPriceHistory$annotations", "getPriceHistory", "()Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;", "getDescription$annotations", "getDescription", "getAssetClassID$annotations", "getAssetClassID", "getAssetClassName$annotations", "getAssetClassName", "getAssetClassSpecification$annotations", "getAssetClassSpecification", "getAssetType$annotations", "getAssetType", "()Lcom/moneyfarm/data/publicApi/instruments/AssetType;", "getIssuer$annotations", "getIssuer", "getIssuerCountryCode$annotations", "getIssuerCountryCode", "getAverageBidOfferSpread$annotations", "getAverageBidOfferSpread", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getGeographies$annotations", "getGeographies", "()Ljava/util/List;", "getSectors$annotations", "getSectors", "getMinimumInitialAmount$annotations", "getMinimumInitialAmount", "()Ljava/lang/Number;", "getMinimumInitialQuantity$annotations", "getMinimumInitialQuantity", "getMinimumAdditionalQuantity$annotations", "getMinimumAdditionalQuantity", "getMinimumAdditionalAmount$annotations", "getMinimumAdditionalAmount", "getSupportedOrderTypes$annotations", "getSupportedOrderTypes", "getTickSize$annotations", "getTickSize", "()Ljava/math/BigDecimal;", "getComplexityClassification$annotations", "getComplexityClassification", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Complexity;", "getDetails$annotations", "getDetails", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;", "getFractionalQuantityPrecision$annotations", "getFractionalQuantityPrecision", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPrice;Lcom/moneyfarm/data/publicApi/instruments/InstrumentPriceHistory;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/AssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/util/List;Ljava/util/List;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/util/List;Ljava/math/BigDecimal;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Complexity;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;I)Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "FlattedDetails", "EtpType", "CertificateOutcome", "CertificateBarrierType", "DateFrequency", "MutualFundType", "MutualFundIncomePreference", "InstrumentProductType", "InstrumentExtra", "BondDayCountConvention", "CouponType", "AccruedInterest", "InterestType", "RedemptionType", "BondYield", "Complexity", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@Serializable
/* loaded from: classes9.dex */
public final /* data */ class DetailedInstrument {

    @SerializedName("assetClassId")
    private final String assetClassID;

    @SerializedName("assetClassName")
    private final String assetClassName;

    @SerializedName("assetClassSpecification")
    private final String assetClassSpecification;

    @SerializedName("assetType")
    private final AssetType assetType;

    @SerializedName("averageBidOfferSpread")
    private final Double averageBidOfferSpread;

    @SerializedName("complexityClassification")
    private final Complexity complexityClassification;

    @SerializedName("currency")
    private final String currency;

    @SerializedName("description")
    private final String description;

    @SerializedName("details")
    private final FlattedDetails details;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("exchange")
    private final String exchange;

    @SerializedName("fractionalQuantityPrecision")
    private final int fractionalQuantityPrecision;

    @SerializedName("geographies")
    private final List<InstrumentExtra> geographies;

    @SerializedName("id")
    private final String id;

    @SerializedName("isin")
    private final String isin;

    @SerializedName("issuer")
    private final String issuer;

    @SerializedName("issuerCountryCode")
    private final String issuerCountryCode;

    @SerializedName("logo")
    private final String logo;

    @SerializedName("minimumAdditionalAmount")
    private final Number minimumAdditionalAmount;

    @SerializedName("minimumAdditionalQuantity")
    private final Number minimumAdditionalQuantity;

    @SerializedName("minimumInitialAmount")
    private final Number minimumInitialAmount;

    @SerializedName("minimumInitialQuantity")
    private final Number minimumInitialQuantity;

    @SerializedName("name")
    private final String name;

    @SerializedName("price")
    private final InstrumentPrice price;

    @SerializedName("priceHistory")
    private final InstrumentPriceHistory priceHistory;

    @SerializedName("sectors")
    private final List<InstrumentExtra> sectors;

    @SerializedName("supportedOrderTypes")
    private final List<TradingType> supportedOrderTypes;

    @SerializedName("tickSize")
    private final BigDecimal tickSize;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = DetailedInstrument._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$0;
            _childSerializers$_anonymous_$0 = DetailedInstrument._childSerializers$_anonymous_$0();
            return _childSerializers$_anonymous_$0;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$1;
            _childSerializers$_anonymous_$1 = DetailedInstrument._childSerializers$_anonymous_$1();
            return _childSerializers$_anonymous_$1;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$2;
            _childSerializers$_anonymous_$2 = DetailedInstrument._childSerializers$_anonymous_$2();
            return _childSerializers$_anonymous_$2;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$3;
            _childSerializers$_anonymous_$3 = DetailedInstrument._childSerializers$_anonymous_$3();
            return _childSerializers$_anonymous_$3;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$4;
            _childSerializers$_anonymous_$4 = DetailedInstrument._childSerializers$_anonymous_$4();
            return _childSerializers$_anonymous_$4;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$5;
            _childSerializers$_anonymous_$5 = DetailedInstrument._childSerializers$_anonymous_$5();
            return _childSerializers$_anonymous_$5;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$6;
            _childSerializers$_anonymous_$6 = DetailedInstrument._childSerializers$_anonymous_$6();
            return _childSerializers$_anonymous_$6;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$7;
            _childSerializers$_anonymous_$7 = DetailedInstrument._childSerializers$_anonymous_$7();
            return _childSerializers$_anonymous_$7;
        }
    }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_$8;
            _childSerializers$_anonymous_$8 = DetailedInstrument._childSerializers$_anonymous_$8();
            return _childSerializers$_anonymous_$8;
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return AssetType.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(DetailedInstrument$InstrumentExtra$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return new ArrayListSerializer(DetailedInstrument$InstrumentExtra$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
        return new ArrayListSerializer(EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.trading.TradingType", TradingType.values(), new String[]{"market", "limit"}, new Annotation[][]{null, null}, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
        return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
        return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.Complexity", Complexity.values(), new String[]{"complex", FtsOptions.TOKENIZER_SIMPLE}, new Annotation[][]{null, null}, null);
    }

    public static /* synthetic */ DetailedInstrument copy$default(DetailedInstrument detailedInstrument, String str, String str2, String str3, String str4, String str5, String str6, String str7, InstrumentPrice instrumentPrice, InstrumentPriceHistory instrumentPriceHistory, String str8, String str9, String str10, String str11, AssetType assetType, String str12, String str13, Double d, List list, List list2, Number number, Number number2, Number number3, Number number4, List list3, BigDecimal bigDecimal, Complexity complexity, FlattedDetails flattedDetails, int i, int i2, Object obj) {
        int i3;
        FlattedDetails flattedDetails2;
        String str14 = (i2 & 1) != 0 ? detailedInstrument.id : str;
        String str15 = (i2 & 2) != 0 ? detailedInstrument.name : str2;
        String str16 = (i2 & 4) != 0 ? detailedInstrument.displayName : str3;
        String str17 = (i2 & 8) != 0 ? detailedInstrument.logo : str4;
        String str18 = (i2 & 16) != 0 ? detailedInstrument.isin : str5;
        String str19 = (i2 & 32) != 0 ? detailedInstrument.exchange : str6;
        String str20 = (i2 & 64) != 0 ? detailedInstrument.currency : str7;
        InstrumentPrice instrumentPrice2 = (i2 & 128) != 0 ? detailedInstrument.price : instrumentPrice;
        InstrumentPriceHistory instrumentPriceHistory2 = (i2 & 256) != 0 ? detailedInstrument.priceHistory : instrumentPriceHistory;
        String str21 = (i2 & 512) != 0 ? detailedInstrument.description : str8;
        String str22 = (i2 & 1024) != 0 ? detailedInstrument.assetClassID : str9;
        String str23 = (i2 & 2048) != 0 ? detailedInstrument.assetClassName : str10;
        String str24 = (i2 & 4096) != 0 ? detailedInstrument.assetClassSpecification : str11;
        AssetType assetType2 = (i2 & 8192) != 0 ? detailedInstrument.assetType : assetType;
        String str25 = str14;
        String str26 = (i2 & 16384) != 0 ? detailedInstrument.issuer : str12;
        String str27 = (i2 & 32768) != 0 ? detailedInstrument.issuerCountryCode : str13;
        Double d2 = (i2 & 65536) != 0 ? detailedInstrument.averageBidOfferSpread : d;
        List list4 = (i2 & 131072) != 0 ? detailedInstrument.geographies : list;
        List list5 = (i2 & 262144) != 0 ? detailedInstrument.sectors : list2;
        Number number5 = (i2 & 524288) != 0 ? detailedInstrument.minimumInitialAmount : number;
        Number number6 = (i2 & 1048576) != 0 ? detailedInstrument.minimumInitialQuantity : number2;
        Number number7 = (i2 & 2097152) != 0 ? detailedInstrument.minimumAdditionalQuantity : number3;
        Number number8 = (i2 & 4194304) != 0 ? detailedInstrument.minimumAdditionalAmount : number4;
        List list6 = (i2 & 8388608) != 0 ? detailedInstrument.supportedOrderTypes : list3;
        BigDecimal bigDecimal2 = (i2 & 16777216) != 0 ? detailedInstrument.tickSize : bigDecimal;
        Complexity complexity2 = (i2 & 33554432) != 0 ? detailedInstrument.complexityClassification : complexity;
        FlattedDetails flattedDetails3 = (i2 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? detailedInstrument.details : flattedDetails;
        if ((i2 & 134217728) != 0) {
            flattedDetails2 = flattedDetails3;
            i3 = detailedInstrument.fractionalQuantityPrecision;
        } else {
            i3 = i;
            flattedDetails2 = flattedDetails3;
        }
        return detailedInstrument.copy(str25, str15, str16, str17, str18, str19, str20, instrumentPrice2, instrumentPriceHistory2, str21, str22, str23, str24, assetType2, str26, str27, d2, list4, list5, number5, number6, number7, number8, list6, bigDecimal2, complexity2, flattedDetails2, i3);
    }

    @SerialName("assetClassId")
    public static /* synthetic */ void getAssetClassID$annotations() {
    }

    @SerialName("assetClassName")
    public static /* synthetic */ void getAssetClassName$annotations() {
    }

    @SerialName("assetClassSpecification")
    public static /* synthetic */ void getAssetClassSpecification$annotations() {
    }

    @SerialName("assetType")
    public static /* synthetic */ void getAssetType$annotations() {
    }

    @SerialName("averageBidOfferSpread")
    public static /* synthetic */ void getAverageBidOfferSpread$annotations() {
    }

    @SerialName("complexityClassification")
    public static /* synthetic */ void getComplexityClassification$annotations() {
    }

    @SerialName("currency")
    public static /* synthetic */ void getCurrency$annotations() {
    }

    @SerialName("description")
    public static /* synthetic */ void getDescription$annotations() {
    }

    @SerialName("details")
    public static /* synthetic */ void getDetails$annotations() {
    }

    @SerialName("displayName")
    public static /* synthetic */ void getDisplayName$annotations() {
    }

    @SerialName("exchange")
    public static /* synthetic */ void getExchange$annotations() {
    }

    @SerialName("fractionalQuantityPrecision")
    public static /* synthetic */ void getFractionalQuantityPrecision$annotations() {
    }

    @SerialName("geographies")
    public static /* synthetic */ void getGeographies$annotations() {
    }

    @SerialName("id")
    public static /* synthetic */ void getId$annotations() {
    }

    @SerialName("isin")
    public static /* synthetic */ void getIsin$annotations() {
    }

    @SerialName("issuer")
    public static /* synthetic */ void getIssuer$annotations() {
    }

    @SerialName("issuerCountryCode")
    public static /* synthetic */ void getIssuerCountryCode$annotations() {
    }

    @SerialName("logo")
    public static /* synthetic */ void getLogo$annotations() {
    }

    @SerialName("minimumAdditionalAmount")
    public static /* synthetic */ void getMinimumAdditionalAmount$annotations() {
    }

    @SerialName("minimumAdditionalQuantity")
    public static /* synthetic */ void getMinimumAdditionalQuantity$annotations() {
    }

    @SerialName("minimumInitialAmount")
    public static /* synthetic */ void getMinimumInitialAmount$annotations() {
    }

    @SerialName("minimumInitialQuantity")
    public static /* synthetic */ void getMinimumInitialQuantity$annotations() {
    }

    @SerialName("name")
    public static /* synthetic */ void getName$annotations() {
    }

    @SerialName("price")
    public static /* synthetic */ void getPrice$annotations() {
    }

    @SerialName("priceHistory")
    public static /* synthetic */ void getPriceHistory$annotations() {
    }

    @SerialName("sectors")
    public static /* synthetic */ void getSectors$annotations() {
    }

    @SerialName("supportedOrderTypes")
    public static /* synthetic */ void getSupportedOrderTypes$annotations() {
    }

    @SerialName("tickSize")
    public static /* synthetic */ void getTickSize$annotations() {
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: component11, reason: from getter */
    public final String getAssetClassID() {
        return this.assetClassID;
    }

    /* renamed from: component12, reason: from getter */
    public final String getAssetClassName() {
        return this.assetClassName;
    }

    /* renamed from: component13, reason: from getter */
    public final String getAssetClassSpecification() {
        return this.assetClassSpecification;
    }

    /* renamed from: component14, reason: from getter */
    public final AssetType getAssetType() {
        return this.assetType;
    }

    /* renamed from: component15, reason: from getter */
    public final String getIssuer() {
        return this.issuer;
    }

    /* renamed from: component16, reason: from getter */
    public final String getIssuerCountryCode() {
        return this.issuerCountryCode;
    }

    /* renamed from: component17, reason: from getter */
    public final Double getAverageBidOfferSpread() {
        return this.averageBidOfferSpread;
    }

    public final List<InstrumentExtra> component18() {
        return this.geographies;
    }

    public final List<InstrumentExtra> component19() {
        return this.sectors;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component20, reason: from getter */
    public final Number getMinimumInitialAmount() {
        return this.minimumInitialAmount;
    }

    /* renamed from: component21, reason: from getter */
    public final Number getMinimumInitialQuantity() {
        return this.minimumInitialQuantity;
    }

    /* renamed from: component22, reason: from getter */
    public final Number getMinimumAdditionalQuantity() {
        return this.minimumAdditionalQuantity;
    }

    /* renamed from: component23, reason: from getter */
    public final Number getMinimumAdditionalAmount() {
        return this.minimumAdditionalAmount;
    }

    public final List<TradingType> component24() {
        return this.supportedOrderTypes;
    }

    /* renamed from: component25, reason: from getter */
    public final BigDecimal getTickSize() {
        return this.tickSize;
    }

    /* renamed from: component26, reason: from getter */
    public final Complexity getComplexityClassification() {
        return this.complexityClassification;
    }

    /* renamed from: component27, reason: from getter */
    public final FlattedDetails getDetails() {
        return this.details;
    }

    /* renamed from: component28, reason: from getter */
    public final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIsin() {
        return this.isin;
    }

    /* renamed from: component6, reason: from getter */
    public final String getExchange() {
        return this.exchange;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: component8, reason: from getter */
    public final InstrumentPrice getPrice() {
        return this.price;
    }

    /* renamed from: component9, reason: from getter */
    public final InstrumentPriceHistory getPriceHistory() {
        return this.priceHistory;
    }

    public final DetailedInstrument copy(String id, String name, String displayName, String logo, String isin, String exchange, String currency, InstrumentPrice price, InstrumentPriceHistory priceHistory, String description, String assetClassID, String assetClassName, String assetClassSpecification, AssetType assetType, String issuer, String issuerCountryCode, Double averageBidOfferSpread, List<InstrumentExtra> geographies, List<InstrumentExtra> sectors, Number minimumInitialAmount, Number minimumInitialQuantity, Number minimumAdditionalQuantity, Number minimumAdditionalAmount, List<? extends TradingType> supportedOrderTypes, BigDecimal tickSize, Complexity complexityClassification, FlattedDetails details, int fractionalQuantityPrecision) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(assetClassID, "assetClassID");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(assetClassSpecification, "assetClassSpecification");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(issuerCountryCode, "issuerCountryCode");
        Intrinsics.checkNotNullParameter(geographies, "geographies");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        Intrinsics.checkNotNullParameter(minimumInitialAmount, "minimumInitialAmount");
        Intrinsics.checkNotNullParameter(minimumInitialQuantity, "minimumInitialQuantity");
        Intrinsics.checkNotNullParameter(minimumAdditionalQuantity, "minimumAdditionalQuantity");
        Intrinsics.checkNotNullParameter(minimumAdditionalAmount, "minimumAdditionalAmount");
        Intrinsics.checkNotNullParameter(supportedOrderTypes, "supportedOrderTypes");
        Intrinsics.checkNotNullParameter(complexityClassification, "complexityClassification");
        Intrinsics.checkNotNullParameter(details, "details");
        return new DetailedInstrument(id, name, displayName, logo, isin, exchange, currency, price, priceHistory, description, assetClassID, assetClassName, assetClassSpecification, assetType, issuer, issuerCountryCode, averageBidOfferSpread, geographies, sectors, minimumInitialAmount, minimumInitialQuantity, minimumAdditionalQuantity, minimumAdditionalAmount, supportedOrderTypes, tickSize, complexityClassification, details, fractionalQuantityPrecision);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailedInstrument)) {
            return false;
        }
        DetailedInstrument detailedInstrument = (DetailedInstrument) other;
        return Intrinsics.areEqual(this.id, detailedInstrument.id) && Intrinsics.areEqual(this.name, detailedInstrument.name) && Intrinsics.areEqual(this.displayName, detailedInstrument.displayName) && Intrinsics.areEqual(this.logo, detailedInstrument.logo) && Intrinsics.areEqual(this.isin, detailedInstrument.isin) && Intrinsics.areEqual(this.exchange, detailedInstrument.exchange) && Intrinsics.areEqual(this.currency, detailedInstrument.currency) && Intrinsics.areEqual(this.price, detailedInstrument.price) && Intrinsics.areEqual(this.priceHistory, detailedInstrument.priceHistory) && Intrinsics.areEqual(this.description, detailedInstrument.description) && Intrinsics.areEqual(this.assetClassID, detailedInstrument.assetClassID) && Intrinsics.areEqual(this.assetClassName, detailedInstrument.assetClassName) && Intrinsics.areEqual(this.assetClassSpecification, detailedInstrument.assetClassSpecification) && this.assetType == detailedInstrument.assetType && Intrinsics.areEqual(this.issuer, detailedInstrument.issuer) && Intrinsics.areEqual(this.issuerCountryCode, detailedInstrument.issuerCountryCode) && Intrinsics.areEqual((Object) this.averageBidOfferSpread, (Object) detailedInstrument.averageBidOfferSpread) && Intrinsics.areEqual(this.geographies, detailedInstrument.geographies) && Intrinsics.areEqual(this.sectors, detailedInstrument.sectors) && Intrinsics.areEqual(this.minimumInitialAmount, detailedInstrument.minimumInitialAmount) && Intrinsics.areEqual(this.minimumInitialQuantity, detailedInstrument.minimumInitialQuantity) && Intrinsics.areEqual(this.minimumAdditionalQuantity, detailedInstrument.minimumAdditionalQuantity) && Intrinsics.areEqual(this.minimumAdditionalAmount, detailedInstrument.minimumAdditionalAmount) && Intrinsics.areEqual(this.supportedOrderTypes, detailedInstrument.supportedOrderTypes) && Intrinsics.areEqual(this.tickSize, detailedInstrument.tickSize) && this.complexityClassification == detailedInstrument.complexityClassification && Intrinsics.areEqual(this.details, detailedInstrument.details) && this.fractionalQuantityPrecision == detailedInstrument.fractionalQuantityPrecision;
    }

    public int hashCode() {
        int hashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        String str = this.logo;
        int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.isin.hashCode()) * 31) + this.exchange.hashCode()) * 31) + this.currency.hashCode()) * 31;
        InstrumentPrice instrumentPrice = this.price;
        int hashCode3 = (hashCode2 + (instrumentPrice == null ? 0 : instrumentPrice.hashCode())) * 31;
        InstrumentPriceHistory instrumentPriceHistory = this.priceHistory;
        int hashCode4 = (((((((((hashCode3 + (instrumentPriceHistory == null ? 0 : instrumentPriceHistory.hashCode())) * 31) + this.description.hashCode()) * 31) + this.assetClassID.hashCode()) * 31) + this.assetClassName.hashCode()) * 31) + this.assetClassSpecification.hashCode()) * 31;
        AssetType assetType = this.assetType;
        int hashCode5 = (((((hashCode4 + (assetType == null ? 0 : assetType.hashCode())) * 31) + this.issuer.hashCode()) * 31) + this.issuerCountryCode.hashCode()) * 31;
        Double d = this.averageBidOfferSpread;
        int hashCode6 = (((((((((((((((hashCode5 + (d == null ? 0 : d.hashCode())) * 31) + this.geographies.hashCode()) * 31) + this.sectors.hashCode()) * 31) + this.minimumInitialAmount.hashCode()) * 31) + this.minimumInitialQuantity.hashCode()) * 31) + this.minimumAdditionalQuantity.hashCode()) * 31) + this.minimumAdditionalAmount.hashCode()) * 31) + this.supportedOrderTypes.hashCode()) * 31;
        BigDecimal bigDecimal = this.tickSize;
        return ((((((hashCode6 + (bigDecimal != null ? bigDecimal.hashCode() : 0)) * 31) + this.complexityClassification.hashCode()) * 31) + this.details.hashCode()) * 31) + Integer.hashCode(this.fractionalQuantityPrecision);
    }

    public String toString() {
        return "DetailedInstrument(id=" + this.id + ", name=" + this.name + ", displayName=" + this.displayName + ", logo=" + this.logo + ", isin=" + this.isin + ", exchange=" + this.exchange + ", currency=" + this.currency + ", price=" + this.price + ", priceHistory=" + this.priceHistory + ", description=" + this.description + ", assetClassID=" + this.assetClassID + ", assetClassName=" + this.assetClassName + ", assetClassSpecification=" + this.assetClassSpecification + ", assetType=" + this.assetType + ", issuer=" + this.issuer + ", issuerCountryCode=" + this.issuerCountryCode + ", averageBidOfferSpread=" + this.averageBidOfferSpread + ", geographies=" + this.geographies + ", sectors=" + this.sectors + ", minimumInitialAmount=" + this.minimumInitialAmount + ", minimumInitialQuantity=" + this.minimumInitialQuantity + ", minimumAdditionalQuantity=" + this.minimumAdditionalQuantity + ", minimumAdditionalAmount=" + this.minimumAdditionalAmount + ", supportedOrderTypes=" + this.supportedOrderTypes + ", tickSize=" + this.tickSize + ", complexityClassification=" + this.complexityClassification + ", details=" + this.details + ", fractionalQuantityPrecision=" + this.fractionalQuantityPrecision + ")";
    }

    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<DetailedInstrument> serializer() {
            return DetailedInstrument$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ DetailedInstrument(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, InstrumentPrice instrumentPrice, InstrumentPriceHistory instrumentPriceHistory, String str8, String str9, String str10, String str11, AssetType assetType, String str12, String str13, Double d, List list, List list2, Number number, Number number2, Number number3, Number number4, List list3, BigDecimal bigDecimal, Complexity complexity, FlattedDetails flattedDetails, int i2, SerializationConstructorMarker serializationConstructorMarker) {
        if (268435455 != (i & 268435455)) {
            PluginExceptionsKt.throwMissingFieldException(i, 268435455, DetailedInstrument$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.name = str2;
        this.displayName = str3;
        this.logo = str4;
        this.isin = str5;
        this.exchange = str6;
        this.currency = str7;
        this.price = instrumentPrice;
        this.priceHistory = instrumentPriceHistory;
        this.description = str8;
        this.assetClassID = str9;
        this.assetClassName = str10;
        this.assetClassSpecification = str11;
        this.assetType = assetType;
        this.issuer = str12;
        this.issuerCountryCode = str13;
        this.averageBidOfferSpread = d;
        this.geographies = list;
        this.sectors = list2;
        this.minimumInitialAmount = number;
        this.minimumInitialQuantity = number2;
        this.minimumAdditionalQuantity = number3;
        this.minimumAdditionalAmount = number4;
        this.supportedOrderTypes = list3;
        this.tickSize = bigDecimal;
        this.complexityClassification = complexity;
        this.details = flattedDetails;
        this.fractionalQuantityPrecision = i2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$data_playStoreRelease(DetailedInstrument self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.displayName);
        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.logo);
        output.encodeStringElement(serialDesc, 4, self.isin);
        output.encodeStringElement(serialDesc, 5, self.exchange);
        output.encodeStringElement(serialDesc, 6, self.currency);
        output.encodeNullableSerializableElement(serialDesc, 7, InstrumentPrice$$serializer.INSTANCE, self.price);
        output.encodeNullableSerializableElement(serialDesc, 8, InstrumentPriceHistory$$serializer.INSTANCE, self.priceHistory);
        output.encodeStringElement(serialDesc, 9, self.description);
        output.encodeStringElement(serialDesc, 10, self.assetClassID);
        output.encodeStringElement(serialDesc, 11, self.assetClassName);
        output.encodeStringElement(serialDesc, 12, self.assetClassSpecification);
        output.encodeNullableSerializableElement(serialDesc, 13, lazyArr[13].getValue(), self.assetType);
        output.encodeStringElement(serialDesc, 14, self.issuer);
        output.encodeStringElement(serialDesc, 15, self.issuerCountryCode);
        output.encodeNullableSerializableElement(serialDesc, 16, DoubleSerializer.INSTANCE, self.averageBidOfferSpread);
        output.encodeSerializableElement(serialDesc, 17, lazyArr[17].getValue(), self.geographies);
        output.encodeSerializableElement(serialDesc, 18, lazyArr[18].getValue(), self.sectors);
        output.encodeSerializableElement(serialDesc, 19, lazyArr[19].getValue(), self.minimumInitialAmount);
        output.encodeSerializableElement(serialDesc, 20, lazyArr[20].getValue(), self.minimumInitialQuantity);
        output.encodeSerializableElement(serialDesc, 21, lazyArr[21].getValue(), self.minimumAdditionalQuantity);
        output.encodeSerializableElement(serialDesc, 22, lazyArr[22].getValue(), self.minimumAdditionalAmount);
        output.encodeSerializableElement(serialDesc, 23, lazyArr[23].getValue(), self.supportedOrderTypes);
        output.encodeNullableSerializableElement(serialDesc, 24, lazyArr[24].getValue(), self.tickSize);
        output.encodeSerializableElement(serialDesc, 25, lazyArr[25].getValue(), self.complexityClassification);
        output.encodeSerializableElement(serialDesc, 26, DetailedInstrument$FlattedDetails$$serializer.INSTANCE, self.details);
        output.encodeIntElement(serialDesc, 27, self.fractionalQuantityPrecision);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DetailedInstrument(String id, String name, String displayName, String str, String isin, String exchange, String currency, InstrumentPrice instrumentPrice, InstrumentPriceHistory instrumentPriceHistory, String description, String assetClassID, String assetClassName, String assetClassSpecification, AssetType assetType, String issuer, String issuerCountryCode, Double d, List<InstrumentExtra> geographies, List<InstrumentExtra> sectors, Number minimumInitialAmount, Number minimumInitialQuantity, Number minimumAdditionalQuantity, Number minimumAdditionalAmount, List<? extends TradingType> supportedOrderTypes, BigDecimal bigDecimal, Complexity complexityClassification, FlattedDetails details, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(isin, "isin");
        Intrinsics.checkNotNullParameter(exchange, "exchange");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(assetClassID, "assetClassID");
        Intrinsics.checkNotNullParameter(assetClassName, "assetClassName");
        Intrinsics.checkNotNullParameter(assetClassSpecification, "assetClassSpecification");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(issuerCountryCode, "issuerCountryCode");
        Intrinsics.checkNotNullParameter(geographies, "geographies");
        Intrinsics.checkNotNullParameter(sectors, "sectors");
        Intrinsics.checkNotNullParameter(minimumInitialAmount, "minimumInitialAmount");
        Intrinsics.checkNotNullParameter(minimumInitialQuantity, "minimumInitialQuantity");
        Intrinsics.checkNotNullParameter(minimumAdditionalQuantity, "minimumAdditionalQuantity");
        Intrinsics.checkNotNullParameter(minimumAdditionalAmount, "minimumAdditionalAmount");
        Intrinsics.checkNotNullParameter(supportedOrderTypes, "supportedOrderTypes");
        Intrinsics.checkNotNullParameter(complexityClassification, "complexityClassification");
        Intrinsics.checkNotNullParameter(details, "details");
        this.id = id;
        this.name = name;
        this.displayName = displayName;
        this.logo = str;
        this.isin = isin;
        this.exchange = exchange;
        this.currency = currency;
        this.price = instrumentPrice;
        this.priceHistory = instrumentPriceHistory;
        this.description = description;
        this.assetClassID = assetClassID;
        this.assetClassName = assetClassName;
        this.assetClassSpecification = assetClassSpecification;
        this.assetType = assetType;
        this.issuer = issuer;
        this.issuerCountryCode = issuerCountryCode;
        this.averageBidOfferSpread = d;
        this.geographies = geographies;
        this.sectors = sectors;
        this.minimumInitialAmount = minimumInitialAmount;
        this.minimumInitialQuantity = minimumInitialQuantity;
        this.minimumAdditionalQuantity = minimumAdditionalQuantity;
        this.minimumAdditionalAmount = minimumAdditionalAmount;
        this.supportedOrderTypes = supportedOrderTypes;
        this.tickSize = bigDecimal;
        this.complexityClassification = complexityClassification;
        this.details = details;
        this.fractionalQuantityPrecision = i;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getIsin() {
        return this.isin;
    }

    public final String getExchange() {
        return this.exchange;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final InstrumentPrice getPrice() {
        return this.price;
    }

    public final InstrumentPriceHistory getPriceHistory() {
        return this.priceHistory;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getAssetClassID() {
        return this.assetClassID;
    }

    public final String getAssetClassName() {
        return this.assetClassName;
    }

    public final String getAssetClassSpecification() {
        return this.assetClassSpecification;
    }

    public final AssetType getAssetType() {
        return this.assetType;
    }

    public final String getIssuer() {
        return this.issuer;
    }

    public final String getIssuerCountryCode() {
        return this.issuerCountryCode;
    }

    public final Double getAverageBidOfferSpread() {
        return this.averageBidOfferSpread;
    }

    public final List<InstrumentExtra> getGeographies() {
        return this.geographies;
    }

    public final List<InstrumentExtra> getSectors() {
        return this.sectors;
    }

    public final Number getMinimumInitialAmount() {
        return this.minimumInitialAmount;
    }

    public final Number getMinimumInitialQuantity() {
        return this.minimumInitialQuantity;
    }

    public final Number getMinimumAdditionalQuantity() {
        return this.minimumAdditionalQuantity;
    }

    public final Number getMinimumAdditionalAmount() {
        return this.minimumAdditionalAmount;
    }

    public final List<TradingType> getSupportedOrderTypes() {
        return this.supportedOrderTypes;
    }

    public final BigDecimal getTickSize() {
        return this.tickSize;
    }

    public final Complexity getComplexityClassification() {
        return this.complexityClassification;
    }

    public final FlattedDetails getDetails() {
        return this.details;
    }

    public final int getFractionalQuantityPrecision() {
        return this.fractionalQuantityPrecision;
    }

    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0003\b\u00ad\u0001\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0080\u00022\u00020\u0001:\u0004ÿ\u0001\u0080\u0002B³\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\r\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\r\u0012\u0006\u0010\u001a\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010 \u001a\u00020!\u0012\b\u0010\"\u001a\u0004\u0018\u00010\r\u0012\b\u0010#\u001a\u0004\u0018\u00010\r\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010%\u001a\u0004\u0018\u00010\r\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010+\u001a\u0004\u0018\u00010,\u0012\u0006\u0010-\u001a\u00020\u0018\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010/\u001a\u00020\u0016\u0012\u0006\u00100\u001a\u00020\u0016\u0012\b\u00101\u001a\u0004\u0018\u000102\u0012\u0006\u00103\u001a\u000204\u0012\b\u00105\u001a\u0004\u0018\u00010\u0016\u0012\b\u00106\u001a\u0004\u0018\u000107\u0012\b\u00108\u001a\u0004\u0018\u000109\u0012\b\u0010:\u001a\u0004\u0018\u00010;\u0012\b\u0010<\u001a\u0004\u0018\u00010=\u0012\b\u0010>\u001a\u0004\u0018\u00010?\u0012\u0006\u0010@\u001a\u00020A\u0012\u0006\u0010B\u001a\u00020C\u0012\u0006\u0010D\u001a\u00020!¢\u0006\u0004\bE\u0010FBë\u0003\b\u0010\u0012\u0006\u0010G\u001a\u00020!\u0012\u0006\u0010H\u001a\u00020!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010 \u001a\u00020!\u0012\b\u0010\"\u001a\u0004\u0018\u00010\r\u0012\b\u0010#\u001a\u0004\u0018\u00010\r\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010%\u001a\u0004\u0018\u00010\r\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010(\u001a\u0004\u0018\u00010)\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010+\u001a\u0004\u0018\u00010,\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010/\u001a\u00020\u0016\u0012\u0006\u00100\u001a\u00020\u0016\u0012\b\u00101\u001a\u0004\u0018\u000102\u0012\u0006\u00103\u001a\u000204\u0012\b\u00105\u001a\u0004\u0018\u00010\u0016\u0012\b\u00106\u001a\u0004\u0018\u000107\u0012\b\u00108\u001a\u0004\u0018\u000109\u0012\b\u0010:\u001a\u0004\u0018\u00010;\u0012\b\u0010<\u001a\u0004\u0018\u00010=\u0012\b\u0010>\u001a\u0004\u0018\u00010?\u0012\b\u0010@\u001a\u0004\u0018\u00010A\u0012\b\u0010B\u001a\u0004\u0018\u00010C\u0012\u0006\u0010D\u001a\u00020!\u0012\b\u0010I\u001a\u0004\u0018\u00010J¢\u0006\u0004\bE\u0010KJ\f\u0010Â\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\u0003HÆ\u0003J\f\u0010È\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010É\u0001\u001a\u00020\u000bHÆ\u0003J\f\u0010Ê\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Ì\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Í\u0001\u001a\u00020\rHÆ\u0003J\f\u0010Î\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\n\u0010Ï\u0001\u001a\u00020\u0013HÆ\u0003J\n\u0010Ð\u0001\u001a\u00020\rHÆ\u0003J\n\u0010Ñ\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010Ò\u0001\u001a\u00020\u0018HÆ\u0003J\n\u0010Ó\u0001\u001a\u00020\rHÆ\u0003J\n\u0010Ô\u0001\u001a\u00020\rHÆ\u0003J\n\u0010Õ\u0001\u001a\u00020\u001cHÆ\u0003J\f\u0010Ö\u0001\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u0012\u0010×\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\n\u0010Ø\u0001\u001a\u00020!HÆ\u0003J\f\u0010Ù\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\f\u0010Ú\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0012\u0010Û\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\f\u0010Ü\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0012\u0010Ý\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\u0012\u0010Þ\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\u0012\u0010ß\u0001\u001a\u0004\u0018\u00010)HÆ\u0003¢\u0006\u0003\u0010\u0094\u0001J\u0012\u0010à\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\f\u0010á\u0001\u001a\u0004\u0018\u00010,HÆ\u0003J\n\u0010â\u0001\u001a\u00020\u0018HÆ\u0003J\u0012\u0010ã\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\n\u0010ä\u0001\u001a\u00020\u0016HÆ\u0003J\n\u0010å\u0001\u001a\u00020\u0016HÆ\u0003J\f\u0010æ\u0001\u001a\u0004\u0018\u000102HÆ\u0003J\n\u0010ç\u0001\u001a\u000204HÆ\u0003J\u0012\u0010è\u0001\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0003\u0010\u0081\u0001J\f\u0010é\u0001\u001a\u0004\u0018\u000107HÆ\u0003J\f\u0010ê\u0001\u001a\u0004\u0018\u000109HÆ\u0003J\f\u0010ë\u0001\u001a\u0004\u0018\u00010;HÆ\u0003J\f\u0010ì\u0001\u001a\u0004\u0018\u00010=HÆ\u0003J\f\u0010í\u0001\u001a\u0004\u0018\u00010?HÆ\u0003J\n\u0010î\u0001\u001a\u00020AHÆ\u0003J\n\u0010ï\u0001\u001a\u00020CHÆ\u0003J\n\u0010ð\u0001\u001a\u00020!HÆ\u0003J\u009a\u0004\u0010ñ\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010-\u001a\u00020\u00182\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010/\u001a\u00020\u00162\b\b\u0002\u00100\u001a\u00020\u00162\n\b\u0002\u00101\u001a\u0004\u0018\u0001022\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\n\b\u0002\u00108\u001a\u0004\u0018\u0001092\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?2\b\b\u0002\u0010@\u001a\u00020A2\b\b\u0002\u0010B\u001a\u00020C2\b\b\u0002\u0010D\u001a\u00020!HÆ\u0001¢\u0006\u0003\u0010ò\u0001J\u0015\u0010ó\u0001\u001a\u00020)2\t\u0010ô\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010õ\u0001\u001a\u00020!HÖ\u0001J\n\u0010ö\u0001\u001a\u00020\rHÖ\u0001J-\u0010÷\u0001\u001a\u00030ø\u00012\u0007\u0010ù\u0001\u001a\u00020\u00002\b\u0010ú\u0001\u001a\u00030û\u00012\b\u0010ü\u0001\u001a\u00030ý\u0001H\u0001¢\u0006\u0003\bþ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bP\u0010M\u001a\u0004\bQ\u0010OR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bR\u0010M\u001a\u0004\bS\u0010OR\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bT\u0010M\u001a\u0004\bU\u0010OR\u001c\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bV\u0010M\u001a\u0004\bW\u0010OR\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bX\u0010M\u001a\u0004\bY\u0010OR\u001e\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bZ\u0010M\u001a\u0004\b[\u0010OR\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\\\u0010M\u001a\u0004\b]\u0010^R\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b_\u0010M\u001a\u0004\b`\u0010aR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bb\u0010M\u001a\u0004\bc\u0010OR\u001c\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bd\u0010M\u001a\u0004\be\u0010OR\u001c\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bf\u0010M\u001a\u0004\bg\u0010aR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bh\u0010M\u001a\u0004\bi\u0010aR\u001c\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bj\u0010M\u001a\u0004\bk\u0010lR\u001c\u0010\u0014\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bm\u0010M\u001a\u0004\bn\u0010aR\u001c\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bo\u0010M\u001a\u0004\bp\u0010qR\u001c\u0010\u0017\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\br\u0010M\u001a\u0004\bs\u0010tR\u001c\u0010\u0019\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bu\u0010M\u001a\u0004\bv\u0010aR\u001c\u0010\u001a\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bw\u0010M\u001a\u0004\bx\u0010aR\u001c\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\by\u0010M\u001a\u0004\bz\u0010{R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b|\u0010M\u001a\u0004\b}\u0010~R#\u0010\u001f\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0013\n\u0003\u0010\u0082\u0001\u0012\u0004\b\u007f\u0010M\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010 \u001a\u00020!8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b\u0083\u0001\u0010M\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\"\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u0086\u0001\u0010M\u001a\u0005\b\u0087\u0001\u0010aR \u0010#\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u0088\u0001\u0010M\u001a\u0005\b\u0089\u0001\u0010aR$\u0010$\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0082\u0001\u0012\u0005\b\u008a\u0001\u0010M\u001a\u0006\b\u008b\u0001\u0010\u0081\u0001R \u0010%\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u008c\u0001\u0010M\u001a\u0005\b\u008d\u0001\u0010aR$\u0010&\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0082\u0001\u0012\u0005\b\u008e\u0001\u0010M\u001a\u0006\b\u008f\u0001\u0010\u0081\u0001R$\u0010'\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0082\u0001\u0012\u0005\b\u0090\u0001\u0010M\u001a\u0006\b\u0091\u0001\u0010\u0081\u0001R$\u0010(\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0095\u0001\u0012\u0005\b\u0092\u0001\u0010M\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R$\u0010*\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0082\u0001\u0012\u0005\b\u0096\u0001\u0010M\u001a\u0006\b\u0097\u0001\u0010\u0081\u0001R!\u0010+\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b\u0098\u0001\u0010M\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001e\u0010-\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u009b\u0001\u0010M\u001a\u0005\b\u009c\u0001\u0010tR$\u0010.\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0082\u0001\u0012\u0005\b\u009d\u0001\u0010M\u001a\u0006\b\u009e\u0001\u0010\u0081\u0001R\u001e\u0010/\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b\u009f\u0001\u0010M\u001a\u0005\b \u0001\u0010qR\u001e\u00100\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0010\n\u0000\u0012\u0005\b¡\u0001\u0010M\u001a\u0005\b¢\u0001\u0010qR!\u00101\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b£\u0001\u0010M\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001f\u00103\u001a\u0002048\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b¦\u0001\u0010M\u001a\u0006\b§\u0001\u0010¨\u0001R$\u00105\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u0014\n\u0003\u0010\u0082\u0001\u0012\u0005\b©\u0001\u0010M\u001a\u0006\bª\u0001\u0010\u0081\u0001R!\u00106\u001a\u0004\u0018\u0001078\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b«\u0001\u0010M\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R!\u00108\u001a\u0004\u0018\u0001098\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b®\u0001\u0010M\u001a\u0006\b¯\u0001\u0010°\u0001R!\u0010:\u001a\u0004\u0018\u00010;8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b±\u0001\u0010M\u001a\u0006\b²\u0001\u0010³\u0001R!\u0010<\u001a\u0004\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b´\u0001\u0010M\u001a\u0006\bµ\u0001\u0010¶\u0001R!\u0010>\u001a\u0004\u0018\u00010?8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b·\u0001\u0010M\u001a\u0006\b¸\u0001\u0010¹\u0001R\u001f\u0010@\u001a\u00020A8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\bº\u0001\u0010M\u001a\u0006\b»\u0001\u0010¼\u0001R\u001f\u0010B\u001a\u00020C8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\b½\u0001\u0010M\u001a\u0006\b¾\u0001\u0010¿\u0001R\u001f\u0010D\u001a\u00020!8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0005\bÀ\u0001\u0010M\u001a\u0006\bÁ\u0001\u0010\u0085\u0001¨\u0006\u0081\u0002"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;", "", "beta", "", "peRatio", "averageTargetPrice", "capitalization", ECommerceParamNames.REVENUE, "netIncome", "dividendYield", "etpType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$EtpType;", "issuerCountry", "", "wlPercentage", "totalExpenseRatio", "keyInformationDocumentUrl", "keyInvestorInformationDocumentUrl", "assetsUnderManagement", "", "position", "barrier", "", "certificateType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;", "issuanceDate", "maturityDate", "outcome", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;", "payFrequency", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;", "protection", "risk", "", "underlyingDescription", "productBrochureAndTargetMarketUrl", "annualEquivalentCost", "reserveByDate", "participationLevel", "interestTrigger", "memoryFeature", "", "autoCall", "barrierType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateBarrierType;", "productType", "outcomeInterestRate", "redemptionPrice", "issuePrice", "dayCountConvention", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondDayCountConvention;", "nominalAmount", "", "structuringCost", "couponType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CouponType;", "accruedInterest", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;", "interestType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InterestType;", "redemptionType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;", "yield", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;", "fundType", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundType;", "incomePreference", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundIncomePreference;", "riskLevel", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$EtpType;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;FLcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateBarrierType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;Ljava/lang/Float;FFLcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondDayCountConvention;DLjava/lang/Float;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CouponType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InterestType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundIncomePreference;I)V", "seen0", "seen1", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$EtpType;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;FLcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateBarrierType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;Ljava/lang/Float;FFLcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondDayCountConvention;DLjava/lang/Float;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CouponType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InterestType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundIncomePreference;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBeta$annotations", "()V", "getBeta", "()Ljava/lang/Number;", "getPeRatio$annotations", "getPeRatio", "getAverageTargetPrice$annotations", "getAverageTargetPrice", "getCapitalization$annotations", "getCapitalization", "getRevenue$annotations", "getRevenue", "getNetIncome$annotations", "getNetIncome", "getDividendYield$annotations", "getDividendYield", "getEtpType$annotations", "getEtpType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$EtpType;", "getIssuerCountry$annotations", "getIssuerCountry", "()Ljava/lang/String;", "getWlPercentage$annotations", "getWlPercentage", "getTotalExpenseRatio$annotations", "getTotalExpenseRatio", "getKeyInformationDocumentUrl$annotations", "getKeyInformationDocumentUrl", "getKeyInvestorInformationDocumentUrl$annotations", "getKeyInvestorInformationDocumentUrl", "getAssetsUnderManagement$annotations", "getAssetsUnderManagement", "()J", "getPosition$annotations", "getPosition", "getBarrier$annotations", "getBarrier", "()F", "getCertificateType$annotations", "getCertificateType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;", "getIssuanceDate$annotations", "getIssuanceDate", "getMaturityDate$annotations", "getMaturityDate", "getOutcome$annotations", "getOutcome", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;", "getPayFrequency$annotations", "getPayFrequency", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;", "getProtection$annotations", "getProtection", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getRisk$annotations", "getRisk", "()I", "getUnderlyingDescription$annotations", "getUnderlyingDescription", "getProductBrochureAndTargetMarketUrl$annotations", "getProductBrochureAndTargetMarketUrl", "getAnnualEquivalentCost$annotations", "getAnnualEquivalentCost", "getReserveByDate$annotations", "getReserveByDate", "getParticipationLevel$annotations", "getParticipationLevel", "getInterestTrigger$annotations", "getInterestTrigger", "getMemoryFeature$annotations", "getMemoryFeature", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAutoCall$annotations", "getAutoCall", "getBarrierType$annotations", "getBarrierType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateBarrierType;", "getProductType$annotations", "getProductType", "getOutcomeInterestRate$annotations", "getOutcomeInterestRate", "getRedemptionPrice$annotations", "getRedemptionPrice", "getIssuePrice$annotations", "getIssuePrice", "getDayCountConvention$annotations", "getDayCountConvention", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondDayCountConvention;", "getNominalAmount$annotations", "getNominalAmount", "()D", "getStructuringCost$annotations", "getStructuringCost", "getCouponType$annotations", "getCouponType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CouponType;", "getAccruedInterest$annotations", "getAccruedInterest", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;", "getInterestType$annotations", "getInterestType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InterestType;", "getRedemptionType$annotations", "getRedemptionType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;", "getYield$annotations", "getYield", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;", "getFundType$annotations", "getFundType", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundType;", "getIncomePreference$annotations", "getIncomePreference", "()Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundIncomePreference;", "getRiskLevel$annotations", "getRiskLevel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "copy", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$EtpType;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;FLcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;Ljava/lang/Float;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/Float;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateBarrierType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;Ljava/lang/Float;FFLcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondDayCountConvention;DLjava/lang/Float;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CouponType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InterestType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundType;Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundIncomePreference;I)Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class FlattedDetails {

        @SerializedName("accruedInterest")
        private final AccruedInterest accruedInterest;

        @SerializedName("annualEquivalentCost")
        private final Float annualEquivalentCost;

        @SerializedName("assetsUnderManagement")
        private final long assetsUnderManagement;

        @SerializedName("autoCall")
        private final Float autoCall;

        @SerializedName("averageTargetPrice")
        private final Number averageTargetPrice;

        @SerializedName("barrier")
        private final float barrier;

        @SerializedName("barrierType")
        private final CertificateBarrierType barrierType;

        @SerializedName("beta")
        private final Number beta;

        @SerializedName("capitalization")
        private final Number capitalization;

        @SerializedName("certificateType")
        private final InstrumentProductType certificateType;

        @SerializedName("couponType")
        private final CouponType couponType;

        @SerializedName("dayCountConvention")
        private final BondDayCountConvention dayCountConvention;

        @SerializedName("dividendYield")
        private final Number dividendYield;

        @SerializedName("etpType")
        private final EtpType etpType;

        @SerializedName("fundType")
        private final MutualFundType fundType;

        @SerializedName("incomePreference")
        private final MutualFundIncomePreference incomePreference;

        @SerializedName("interestTrigger")
        private final Float interestTrigger;

        @SerializedName("interestType")
        private final InterestType interestType;

        @SerializedName("issuanceDate")
        private final String issuanceDate;

        @SerializedName("issuePrice")
        private final float issuePrice;

        @SerializedName("issuerCountry")
        private final String issuerCountry;

        @SerializedName("keyInformationDocument")
        private final String keyInformationDocumentUrl;

        @SerializedName("keyInvestorInformationDocument")
        private final String keyInvestorInformationDocumentUrl;

        @SerializedName("maturityDate")
        private final String maturityDate;

        @SerializedName("memoryFeature")
        private final Boolean memoryFeature;

        @SerializedName("netIncome")
        private final Number netIncome;

        @SerializedName("nominalAmount")
        private final double nominalAmount;

        @SerializedName("outcome")
        private final CertificateOutcome outcome;

        @SerializedName("outcomeInterestRate")
        private final Float outcomeInterestRate;

        @SerializedName("participationLevel")
        private final Float participationLevel;

        @SerializedName("payoutFrequency")
        private final DateFrequency payFrequency;

        @SerializedName("peRatio")
        private final Number peRatio;

        @SerializedName("position")
        private final String position;

        @SerializedName("productBrochureAndTargetMarket")
        private final String productBrochureAndTargetMarketUrl;

        @SerializedName("productType")
        private final InstrumentProductType productType;

        @SerializedName("protection")
        private final Float protection;

        @SerializedName("redemptionPrice")
        private final float redemptionPrice;

        @SerializedName("redemptionType")
        private final RedemptionType redemptionType;

        @SerializedName("reserveBy")
        private final String reserveByDate;

        @SerializedName(ECommerceParamNames.REVENUE)
        private final Number revenue;

        @SerializedName("risk")
        private final int risk;

        @SerializedName("riskLevel")
        private final int riskLevel;

        @SerializedName("structuringCost")
        private final Float structuringCost;

        @SerializedName("totalExpenseRatio")
        private final Number totalExpenseRatio;

        @SerializedName("underlyingDescription")
        private final String underlyingDescription;

        @SerializedName("wlPercentage")
        private final Number wlPercentage;

        @SerializedName("yield")
        private final BondYield yield;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$2;
                _childSerializers$_anonymous_$2 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$3;
                _childSerializers$_anonymous_$3 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$3();
                return _childSerializers$_anonymous_$3;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$4;
                _childSerializers$_anonymous_$4 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$4();
                return _childSerializers$_anonymous_$4;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$5;
                _childSerializers$_anonymous_$5 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$5();
                return _childSerializers$_anonymous_$5;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$6;
                _childSerializers$_anonymous_$6 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$6();
                return _childSerializers$_anonymous_$6;
            }
        }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$7;
                _childSerializers$_anonymous_$7 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$7();
                return _childSerializers$_anonymous_$7;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$8;
                _childSerializers$_anonymous_$8 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$8();
                return _childSerializers$_anonymous_$8;
            }
        }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$9;
                _childSerializers$_anonymous_$9 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$9();
                return _childSerializers$_anonymous_$9;
            }
        }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$10;
                _childSerializers$_anonymous_$10 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$10();
                return _childSerializers$_anonymous_$10;
            }
        }), null, null, null, null, null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$11;
                _childSerializers$_anonymous_$11 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$11();
                return _childSerializers$_anonymous_$11;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$12;
                _childSerializers$_anonymous_$12 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$12();
                return _childSerializers$_anonymous_$12;
            }
        }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$13;
                _childSerializers$_anonymous_$13 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$13();
                return _childSerializers$_anonymous_$13;
            }
        }), null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$14;
                _childSerializers$_anonymous_$14 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$14();
                return _childSerializers$_anonymous_$14;
            }
        }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$15;
                _childSerializers$_anonymous_$15 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$15();
                return _childSerializers$_anonymous_$15;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$16;
                _childSerializers$_anonymous_$16 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$16();
                return _childSerializers$_anonymous_$16;
            }
        }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$17;
                _childSerializers$_anonymous_$17 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$17();
                return _childSerializers$_anonymous_$17;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$FlattedDetails$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$18;
                _childSerializers$_anonymous_$18 = DetailedInstrument.FlattedDetails._childSerializers$_anonymous_$18();
                return _childSerializers$_anonymous_$18;
            }
        }), null};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$10() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.DateFrequency", DateFrequency.values(), new String[]{"yearly", "semiannual", "biennially", "quarterly", "thrice-annually", "monthly", "semimonthly", "bimonthly", "weekly", "daily"}, new Annotation[][]{null, null, null, null, null, null, null, null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$11() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.CertificateBarrierType", CertificateBarrierType.values(), new String[]{"monthly", "quarterly", "semiannual", "yearly", "maturity"}, new Annotation[][]{null, null, null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$12() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.InstrumentProductType", InstrumentProductType.values(), new String[]{"income", "growth"}, new Annotation[][]{null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$13() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.BondDayCountConvention", BondDayCountConvention.values(), new String[]{"30/360", "30E/360", "ACT/ACT", "ACT/360", "ACT/365", "1/1", "Unknown"}, new Annotation[][]{null, null, null, null, null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$14() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.CouponType", CouponType.values(), new String[]{"zero-coupon", "recurring-coupon", "one-off-coupon"}, new Annotation[][]{null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$15() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.InterestType", InterestType.values(), new String[]{"short-term-discount", "fixed-rate", "zero-coupon", "floating-rate", "step-reset", "index-linked", "unknown"}, new Annotation[][]{null, null, null, null, null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$16() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.RedemptionType", RedemptionType.values(), new String[]{"maturity", "early", "partial"}, new Annotation[][]{null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$17() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.MutualFundType", MutualFundType.values(), new String[]{"oeic", "unit-trust"}, new Annotation[][]{null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$18() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.MutualFundIncomePreference", MutualFundIncomePreference.values(), new String[]{"accumulation", "income"}, new Annotation[][]{null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$3() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$4() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$5() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$6() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.EtpType", EtpType.values(), new String[]{"note", "commodity", "fund"}, new Annotation[][]{null, null, null}, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$7() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$8() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$9() {
            return EnumsKt.createAnnotatedEnumSerializer("com.moneyfarm.data.publicApi.instruments.DetailedInstrument.InstrumentProductType", InstrumentProductType.values(), new String[]{"income", "growth"}, new Annotation[][]{null, null}, null);
        }

        public static /* synthetic */ FlattedDetails copy$default(FlattedDetails flattedDetails, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, EtpType etpType, String str, Number number8, Number number9, String str2, String str3, long j, String str4, float f, InstrumentProductType instrumentProductType, String str5, String str6, CertificateOutcome certificateOutcome, DateFrequency dateFrequency, Float f2, int i, String str7, String str8, Float f3, String str9, Float f4, Float f5, Boolean bool, Float f6, CertificateBarrierType certificateBarrierType, InstrumentProductType instrumentProductType2, Float f7, float f8, float f9, BondDayCountConvention bondDayCountConvention, double d, Float f10, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, RedemptionType redemptionType, BondYield bondYield, MutualFundType mutualFundType, MutualFundIncomePreference mutualFundIncomePreference, int i2, int i3, int i4, Object obj) {
            float f11;
            double d2;
            Number number10 = (i3 & 1) != 0 ? flattedDetails.beta : number;
            Number number11 = (i3 & 2) != 0 ? flattedDetails.peRatio : number2;
            Number number12 = (i3 & 4) != 0 ? flattedDetails.averageTargetPrice : number3;
            Number number13 = (i3 & 8) != 0 ? flattedDetails.capitalization : number4;
            Number number14 = (i3 & 16) != 0 ? flattedDetails.revenue : number5;
            Number number15 = (i3 & 32) != 0 ? flattedDetails.netIncome : number6;
            Number number16 = (i3 & 64) != 0 ? flattedDetails.dividendYield : number7;
            EtpType etpType2 = (i3 & 128) != 0 ? flattedDetails.etpType : etpType;
            String str10 = (i3 & 256) != 0 ? flattedDetails.issuerCountry : str;
            Number number17 = (i3 & 512) != 0 ? flattedDetails.wlPercentage : number8;
            Number number18 = (i3 & 1024) != 0 ? flattedDetails.totalExpenseRatio : number9;
            String str11 = (i3 & 2048) != 0 ? flattedDetails.keyInformationDocumentUrl : str2;
            String str12 = (i3 & 4096) != 0 ? flattedDetails.keyInvestorInformationDocumentUrl : str3;
            Number number19 = number10;
            Number number20 = number11;
            long j2 = (i3 & 8192) != 0 ? flattedDetails.assetsUnderManagement : j;
            String str13 = (i3 & 16384) != 0 ? flattedDetails.position : str4;
            float f12 = (32768 & i3) != 0 ? flattedDetails.barrier : f;
            InstrumentProductType instrumentProductType3 = (i3 & 65536) != 0 ? flattedDetails.certificateType : instrumentProductType;
            String str14 = (i3 & 131072) != 0 ? flattedDetails.issuanceDate : str5;
            String str15 = (i3 & 262144) != 0 ? flattedDetails.maturityDate : str6;
            CertificateOutcome certificateOutcome2 = (i3 & 524288) != 0 ? flattedDetails.outcome : certificateOutcome;
            DateFrequency dateFrequency2 = (i3 & 1048576) != 0 ? flattedDetails.payFrequency : dateFrequency;
            Float f13 = (i3 & 2097152) != 0 ? flattedDetails.protection : f2;
            int i5 = (i3 & 4194304) != 0 ? flattedDetails.risk : i;
            String str16 = (i3 & 8388608) != 0 ? flattedDetails.underlyingDescription : str7;
            String str17 = (i3 & 16777216) != 0 ? flattedDetails.productBrochureAndTargetMarketUrl : str8;
            Float f14 = (i3 & 33554432) != 0 ? flattedDetails.annualEquivalentCost : f3;
            String str18 = (i3 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? flattedDetails.reserveByDate : str9;
            Float f15 = (i3 & 134217728) != 0 ? flattedDetails.participationLevel : f4;
            Float f16 = (i3 & SQLiteDatabase.CREATE_IF_NECESSARY) != 0 ? flattedDetails.interestTrigger : f5;
            Boolean bool2 = (i3 & SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING) != 0 ? flattedDetails.memoryFeature : bool;
            Float f17 = (i3 & 1073741824) != 0 ? flattedDetails.autoCall : f6;
            CertificateBarrierType certificateBarrierType2 = (i3 & Integer.MIN_VALUE) != 0 ? flattedDetails.barrierType : certificateBarrierType;
            InstrumentProductType instrumentProductType4 = (i4 & 1) != 0 ? flattedDetails.productType : instrumentProductType2;
            Float f18 = (i4 & 2) != 0 ? flattedDetails.outcomeInterestRate : f7;
            float f19 = (i4 & 4) != 0 ? flattedDetails.redemptionPrice : f8;
            float f20 = (i4 & 8) != 0 ? flattedDetails.issuePrice : f9;
            BondDayCountConvention bondDayCountConvention2 = (i4 & 16) != 0 ? flattedDetails.dayCountConvention : bondDayCountConvention;
            String str19 = str13;
            if ((i4 & 32) != 0) {
                f11 = f12;
                d2 = flattedDetails.nominalAmount;
            } else {
                f11 = f12;
                d2 = d;
            }
            return flattedDetails.copy(number19, number20, number12, number13, number14, number15, number16, etpType2, str10, number17, number18, str11, str12, j2, str19, f11, instrumentProductType3, str14, str15, certificateOutcome2, dateFrequency2, f13, i5, str16, str17, f14, str18, f15, f16, bool2, f17, certificateBarrierType2, instrumentProductType4, f18, f19, f20, bondDayCountConvention2, d2, (i4 & 64) != 0 ? flattedDetails.structuringCost : f10, (i4 & 128) != 0 ? flattedDetails.couponType : couponType, (i4 & 256) != 0 ? flattedDetails.accruedInterest : accruedInterest, (i4 & 512) != 0 ? flattedDetails.interestType : interestType, (i4 & 1024) != 0 ? flattedDetails.redemptionType : redemptionType, (i4 & 2048) != 0 ? flattedDetails.yield : bondYield, (i4 & 4096) != 0 ? flattedDetails.fundType : mutualFundType, (i4 & 8192) != 0 ? flattedDetails.incomePreference : mutualFundIncomePreference, (i4 & 16384) != 0 ? flattedDetails.riskLevel : i2);
        }

        @SerialName("accruedInterest")
        public static /* synthetic */ void getAccruedInterest$annotations() {
        }

        @SerialName("annualEquivalentCost")
        public static /* synthetic */ void getAnnualEquivalentCost$annotations() {
        }

        @SerialName("assetsUnderManagement")
        public static /* synthetic */ void getAssetsUnderManagement$annotations() {
        }

        @SerialName("autoCall")
        public static /* synthetic */ void getAutoCall$annotations() {
        }

        @SerialName("averageTargetPrice")
        public static /* synthetic */ void getAverageTargetPrice$annotations() {
        }

        @SerialName("barrier")
        public static /* synthetic */ void getBarrier$annotations() {
        }

        @SerialName("barrierType")
        public static /* synthetic */ void getBarrierType$annotations() {
        }

        @SerialName("beta")
        public static /* synthetic */ void getBeta$annotations() {
        }

        @SerialName("capitalization")
        public static /* synthetic */ void getCapitalization$annotations() {
        }

        @SerialName("certificateType")
        public static /* synthetic */ void getCertificateType$annotations() {
        }

        @SerialName("couponType")
        public static /* synthetic */ void getCouponType$annotations() {
        }

        @SerialName("dayCountConvention")
        public static /* synthetic */ void getDayCountConvention$annotations() {
        }

        @SerialName("dividendYield")
        public static /* synthetic */ void getDividendYield$annotations() {
        }

        @SerialName("etpType")
        public static /* synthetic */ void getEtpType$annotations() {
        }

        @SerialName("fundType")
        public static /* synthetic */ void getFundType$annotations() {
        }

        @SerialName("incomePreference")
        public static /* synthetic */ void getIncomePreference$annotations() {
        }

        @SerialName("interestTrigger")
        public static /* synthetic */ void getInterestTrigger$annotations() {
        }

        @SerialName("interestType")
        public static /* synthetic */ void getInterestType$annotations() {
        }

        @SerialName("issuanceDate")
        public static /* synthetic */ void getIssuanceDate$annotations() {
        }

        @SerialName("issuePrice")
        public static /* synthetic */ void getIssuePrice$annotations() {
        }

        @SerialName("issuerCountry")
        public static /* synthetic */ void getIssuerCountry$annotations() {
        }

        @SerialName("keyInformationDocument")
        public static /* synthetic */ void getKeyInformationDocumentUrl$annotations() {
        }

        @SerialName("keyInvestorInformationDocument")
        public static /* synthetic */ void getKeyInvestorInformationDocumentUrl$annotations() {
        }

        @SerialName("maturityDate")
        public static /* synthetic */ void getMaturityDate$annotations() {
        }

        @SerialName("memoryFeature")
        public static /* synthetic */ void getMemoryFeature$annotations() {
        }

        @SerialName("netIncome")
        public static /* synthetic */ void getNetIncome$annotations() {
        }

        @SerialName("nominalAmount")
        public static /* synthetic */ void getNominalAmount$annotations() {
        }

        @SerialName("outcome")
        public static /* synthetic */ void getOutcome$annotations() {
        }

        @SerialName("outcomeInterestRate")
        public static /* synthetic */ void getOutcomeInterestRate$annotations() {
        }

        @SerialName("participationLevel")
        public static /* synthetic */ void getParticipationLevel$annotations() {
        }

        @SerialName("payoutFrequency")
        public static /* synthetic */ void getPayFrequency$annotations() {
        }

        @SerialName("peRatio")
        public static /* synthetic */ void getPeRatio$annotations() {
        }

        @SerialName("position")
        public static /* synthetic */ void getPosition$annotations() {
        }

        @SerialName("productBrochureAndTargetMarket")
        public static /* synthetic */ void getProductBrochureAndTargetMarketUrl$annotations() {
        }

        @SerialName("productType")
        public static /* synthetic */ void getProductType$annotations() {
        }

        @SerialName("protection")
        public static /* synthetic */ void getProtection$annotations() {
        }

        @SerialName("redemptionPrice")
        public static /* synthetic */ void getRedemptionPrice$annotations() {
        }

        @SerialName("redemptionType")
        public static /* synthetic */ void getRedemptionType$annotations() {
        }

        @SerialName("reserveBy")
        public static /* synthetic */ void getReserveByDate$annotations() {
        }

        @SerialName(ECommerceParamNames.REVENUE)
        public static /* synthetic */ void getRevenue$annotations() {
        }

        @SerialName("risk")
        public static /* synthetic */ void getRisk$annotations() {
        }

        @SerialName("riskLevel")
        public static /* synthetic */ void getRiskLevel$annotations() {
        }

        @SerialName("structuringCost")
        public static /* synthetic */ void getStructuringCost$annotations() {
        }

        @SerialName("totalExpenseRatio")
        public static /* synthetic */ void getTotalExpenseRatio$annotations() {
        }

        @SerialName("underlyingDescription")
        public static /* synthetic */ void getUnderlyingDescription$annotations() {
        }

        @SerialName("wlPercentage")
        public static /* synthetic */ void getWlPercentage$annotations() {
        }

        @SerialName("yield")
        public static /* synthetic */ void getYield$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Number getBeta() {
            return this.beta;
        }

        /* renamed from: component10, reason: from getter */
        public final Number getWlPercentage() {
            return this.wlPercentage;
        }

        /* renamed from: component11, reason: from getter */
        public final Number getTotalExpenseRatio() {
            return this.totalExpenseRatio;
        }

        /* renamed from: component12, reason: from getter */
        public final String getKeyInformationDocumentUrl() {
            return this.keyInformationDocumentUrl;
        }

        /* renamed from: component13, reason: from getter */
        public final String getKeyInvestorInformationDocumentUrl() {
            return this.keyInvestorInformationDocumentUrl;
        }

        /* renamed from: component14, reason: from getter */
        public final long getAssetsUnderManagement() {
            return this.assetsUnderManagement;
        }

        /* renamed from: component15, reason: from getter */
        public final String getPosition() {
            return this.position;
        }

        /* renamed from: component16, reason: from getter */
        public final float getBarrier() {
            return this.barrier;
        }

        /* renamed from: component17, reason: from getter */
        public final InstrumentProductType getCertificateType() {
            return this.certificateType;
        }

        /* renamed from: component18, reason: from getter */
        public final String getIssuanceDate() {
            return this.issuanceDate;
        }

        /* renamed from: component19, reason: from getter */
        public final String getMaturityDate() {
            return this.maturityDate;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getPeRatio() {
            return this.peRatio;
        }

        /* renamed from: component20, reason: from getter */
        public final CertificateOutcome getOutcome() {
            return this.outcome;
        }

        /* renamed from: component21, reason: from getter */
        public final DateFrequency getPayFrequency() {
            return this.payFrequency;
        }

        /* renamed from: component22, reason: from getter */
        public final Float getProtection() {
            return this.protection;
        }

        /* renamed from: component23, reason: from getter */
        public final int getRisk() {
            return this.risk;
        }

        /* renamed from: component24, reason: from getter */
        public final String getUnderlyingDescription() {
            return this.underlyingDescription;
        }

        /* renamed from: component25, reason: from getter */
        public final String getProductBrochureAndTargetMarketUrl() {
            return this.productBrochureAndTargetMarketUrl;
        }

        /* renamed from: component26, reason: from getter */
        public final Float getAnnualEquivalentCost() {
            return this.annualEquivalentCost;
        }

        /* renamed from: component27, reason: from getter */
        public final String getReserveByDate() {
            return this.reserveByDate;
        }

        /* renamed from: component28, reason: from getter */
        public final Float getParticipationLevel() {
            return this.participationLevel;
        }

        /* renamed from: component29, reason: from getter */
        public final Float getInterestTrigger() {
            return this.interestTrigger;
        }

        /* renamed from: component3, reason: from getter */
        public final Number getAverageTargetPrice() {
            return this.averageTargetPrice;
        }

        /* renamed from: component30, reason: from getter */
        public final Boolean getMemoryFeature() {
            return this.memoryFeature;
        }

        /* renamed from: component31, reason: from getter */
        public final Float getAutoCall() {
            return this.autoCall;
        }

        /* renamed from: component32, reason: from getter */
        public final CertificateBarrierType getBarrierType() {
            return this.barrierType;
        }

        /* renamed from: component33, reason: from getter */
        public final InstrumentProductType getProductType() {
            return this.productType;
        }

        /* renamed from: component34, reason: from getter */
        public final Float getOutcomeInterestRate() {
            return this.outcomeInterestRate;
        }

        /* renamed from: component35, reason: from getter */
        public final float getRedemptionPrice() {
            return this.redemptionPrice;
        }

        /* renamed from: component36, reason: from getter */
        public final float getIssuePrice() {
            return this.issuePrice;
        }

        /* renamed from: component37, reason: from getter */
        public final BondDayCountConvention getDayCountConvention() {
            return this.dayCountConvention;
        }

        /* renamed from: component38, reason: from getter */
        public final double getNominalAmount() {
            return this.nominalAmount;
        }

        /* renamed from: component39, reason: from getter */
        public final Float getStructuringCost() {
            return this.structuringCost;
        }

        /* renamed from: component4, reason: from getter */
        public final Number getCapitalization() {
            return this.capitalization;
        }

        /* renamed from: component40, reason: from getter */
        public final CouponType getCouponType() {
            return this.couponType;
        }

        /* renamed from: component41, reason: from getter */
        public final AccruedInterest getAccruedInterest() {
            return this.accruedInterest;
        }

        /* renamed from: component42, reason: from getter */
        public final InterestType getInterestType() {
            return this.interestType;
        }

        /* renamed from: component43, reason: from getter */
        public final RedemptionType getRedemptionType() {
            return this.redemptionType;
        }

        /* renamed from: component44, reason: from getter */
        public final BondYield getYield() {
            return this.yield;
        }

        /* renamed from: component45, reason: from getter */
        public final MutualFundType getFundType() {
            return this.fundType;
        }

        /* renamed from: component46, reason: from getter */
        public final MutualFundIncomePreference getIncomePreference() {
            return this.incomePreference;
        }

        /* renamed from: component47, reason: from getter */
        public final int getRiskLevel() {
            return this.riskLevel;
        }

        /* renamed from: component5, reason: from getter */
        public final Number getRevenue() {
            return this.revenue;
        }

        /* renamed from: component6, reason: from getter */
        public final Number getNetIncome() {
            return this.netIncome;
        }

        /* renamed from: component7, reason: from getter */
        public final Number getDividendYield() {
            return this.dividendYield;
        }

        /* renamed from: component8, reason: from getter */
        public final EtpType getEtpType() {
            return this.etpType;
        }

        /* renamed from: component9, reason: from getter */
        public final String getIssuerCountry() {
            return this.issuerCountry;
        }

        public final FlattedDetails copy(Number beta, Number peRatio, Number averageTargetPrice, Number capitalization, Number revenue, Number netIncome, Number dividendYield, EtpType etpType, String issuerCountry, Number wlPercentage, Number totalExpenseRatio, String keyInformationDocumentUrl, String keyInvestorInformationDocumentUrl, long assetsUnderManagement, String position, float barrier, InstrumentProductType certificateType, String issuanceDate, String maturityDate, CertificateOutcome outcome, DateFrequency payFrequency, Float protection, int risk, String underlyingDescription, String productBrochureAndTargetMarketUrl, Float annualEquivalentCost, String reserveByDate, Float participationLevel, Float interestTrigger, Boolean memoryFeature, Float autoCall, CertificateBarrierType barrierType, InstrumentProductType productType, Float outcomeInterestRate, float redemptionPrice, float issuePrice, BondDayCountConvention dayCountConvention, double nominalAmount, Float structuringCost, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, RedemptionType redemptionType, BondYield yield, MutualFundType fundType, MutualFundIncomePreference incomePreference, int riskLevel) {
            Intrinsics.checkNotNullParameter(capitalization, "capitalization");
            Intrinsics.checkNotNullParameter(revenue, "revenue");
            Intrinsics.checkNotNullParameter(netIncome, "netIncome");
            Intrinsics.checkNotNullParameter(etpType, "etpType");
            Intrinsics.checkNotNullParameter(totalExpenseRatio, "totalExpenseRatio");
            Intrinsics.checkNotNullParameter(keyInformationDocumentUrl, "keyInformationDocumentUrl");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(certificateType, "certificateType");
            Intrinsics.checkNotNullParameter(issuanceDate, "issuanceDate");
            Intrinsics.checkNotNullParameter(maturityDate, "maturityDate");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(fundType, "fundType");
            Intrinsics.checkNotNullParameter(incomePreference, "incomePreference");
            return new FlattedDetails(beta, peRatio, averageTargetPrice, capitalization, revenue, netIncome, dividendYield, etpType, issuerCountry, wlPercentage, totalExpenseRatio, keyInformationDocumentUrl, keyInvestorInformationDocumentUrl, assetsUnderManagement, position, barrier, certificateType, issuanceDate, maturityDate, outcome, payFrequency, protection, risk, underlyingDescription, productBrochureAndTargetMarketUrl, annualEquivalentCost, reserveByDate, participationLevel, interestTrigger, memoryFeature, autoCall, barrierType, productType, outcomeInterestRate, redemptionPrice, issuePrice, dayCountConvention, nominalAmount, structuringCost, couponType, accruedInterest, interestType, redemptionType, yield, fundType, incomePreference, riskLevel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlattedDetails)) {
                return false;
            }
            FlattedDetails flattedDetails = (FlattedDetails) other;
            return Intrinsics.areEqual(this.beta, flattedDetails.beta) && Intrinsics.areEqual(this.peRatio, flattedDetails.peRatio) && Intrinsics.areEqual(this.averageTargetPrice, flattedDetails.averageTargetPrice) && Intrinsics.areEqual(this.capitalization, flattedDetails.capitalization) && Intrinsics.areEqual(this.revenue, flattedDetails.revenue) && Intrinsics.areEqual(this.netIncome, flattedDetails.netIncome) && Intrinsics.areEqual(this.dividendYield, flattedDetails.dividendYield) && this.etpType == flattedDetails.etpType && Intrinsics.areEqual(this.issuerCountry, flattedDetails.issuerCountry) && Intrinsics.areEqual(this.wlPercentage, flattedDetails.wlPercentage) && Intrinsics.areEqual(this.totalExpenseRatio, flattedDetails.totalExpenseRatio) && Intrinsics.areEqual(this.keyInformationDocumentUrl, flattedDetails.keyInformationDocumentUrl) && Intrinsics.areEqual(this.keyInvestorInformationDocumentUrl, flattedDetails.keyInvestorInformationDocumentUrl) && this.assetsUnderManagement == flattedDetails.assetsUnderManagement && Intrinsics.areEqual(this.position, flattedDetails.position) && Float.compare(this.barrier, flattedDetails.barrier) == 0 && this.certificateType == flattedDetails.certificateType && Intrinsics.areEqual(this.issuanceDate, flattedDetails.issuanceDate) && Intrinsics.areEqual(this.maturityDate, flattedDetails.maturityDate) && Intrinsics.areEqual(this.outcome, flattedDetails.outcome) && this.payFrequency == flattedDetails.payFrequency && Intrinsics.areEqual((Object) this.protection, (Object) flattedDetails.protection) && this.risk == flattedDetails.risk && Intrinsics.areEqual(this.underlyingDescription, flattedDetails.underlyingDescription) && Intrinsics.areEqual(this.productBrochureAndTargetMarketUrl, flattedDetails.productBrochureAndTargetMarketUrl) && Intrinsics.areEqual((Object) this.annualEquivalentCost, (Object) flattedDetails.annualEquivalentCost) && Intrinsics.areEqual(this.reserveByDate, flattedDetails.reserveByDate) && Intrinsics.areEqual((Object) this.participationLevel, (Object) flattedDetails.participationLevel) && Intrinsics.areEqual((Object) this.interestTrigger, (Object) flattedDetails.interestTrigger) && Intrinsics.areEqual(this.memoryFeature, flattedDetails.memoryFeature) && Intrinsics.areEqual((Object) this.autoCall, (Object) flattedDetails.autoCall) && this.barrierType == flattedDetails.barrierType && this.productType == flattedDetails.productType && Intrinsics.areEqual((Object) this.outcomeInterestRate, (Object) flattedDetails.outcomeInterestRate) && Float.compare(this.redemptionPrice, flattedDetails.redemptionPrice) == 0 && Float.compare(this.issuePrice, flattedDetails.issuePrice) == 0 && this.dayCountConvention == flattedDetails.dayCountConvention && Double.compare(this.nominalAmount, flattedDetails.nominalAmount) == 0 && Intrinsics.areEqual((Object) this.structuringCost, (Object) flattedDetails.structuringCost) && this.couponType == flattedDetails.couponType && Intrinsics.areEqual(this.accruedInterest, flattedDetails.accruedInterest) && this.interestType == flattedDetails.interestType && this.redemptionType == flattedDetails.redemptionType && Intrinsics.areEqual(this.yield, flattedDetails.yield) && this.fundType == flattedDetails.fundType && this.incomePreference == flattedDetails.incomePreference && this.riskLevel == flattedDetails.riskLevel;
        }

        public int hashCode() {
            Number number = this.beta;
            int hashCode = (number == null ? 0 : number.hashCode()) * 31;
            Number number2 = this.peRatio;
            int hashCode2 = (hashCode + (number2 == null ? 0 : number2.hashCode())) * 31;
            Number number3 = this.averageTargetPrice;
            int hashCode3 = (((((((hashCode2 + (number3 == null ? 0 : number3.hashCode())) * 31) + this.capitalization.hashCode()) * 31) + this.revenue.hashCode()) * 31) + this.netIncome.hashCode()) * 31;
            Number number4 = this.dividendYield;
            int hashCode4 = (((hashCode3 + (number4 == null ? 0 : number4.hashCode())) * 31) + this.etpType.hashCode()) * 31;
            String str = this.issuerCountry;
            int hashCode5 = (hashCode4 + (str == null ? 0 : str.hashCode())) * 31;
            Number number5 = this.wlPercentage;
            int hashCode6 = (((((hashCode5 + (number5 == null ? 0 : number5.hashCode())) * 31) + this.totalExpenseRatio.hashCode()) * 31) + this.keyInformationDocumentUrl.hashCode()) * 31;
            String str2 = this.keyInvestorInformationDocumentUrl;
            int hashCode7 = (((((((((((((((hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.assetsUnderManagement)) * 31) + this.position.hashCode()) * 31) + Float.hashCode(this.barrier)) * 31) + this.certificateType.hashCode()) * 31) + this.issuanceDate.hashCode()) * 31) + this.maturityDate.hashCode()) * 31) + this.outcome.hashCode()) * 31;
            DateFrequency dateFrequency = this.payFrequency;
            int hashCode8 = (hashCode7 + (dateFrequency == null ? 0 : dateFrequency.hashCode())) * 31;
            Float f = this.protection;
            int hashCode9 = (((hashCode8 + (f == null ? 0 : f.hashCode())) * 31) + Integer.hashCode(this.risk)) * 31;
            String str3 = this.underlyingDescription;
            int hashCode10 = (hashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.productBrochureAndTargetMarketUrl;
            int hashCode11 = (hashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Float f2 = this.annualEquivalentCost;
            int hashCode12 = (hashCode11 + (f2 == null ? 0 : f2.hashCode())) * 31;
            String str5 = this.reserveByDate;
            int hashCode13 = (hashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
            Float f3 = this.participationLevel;
            int hashCode14 = (hashCode13 + (f3 == null ? 0 : f3.hashCode())) * 31;
            Float f4 = this.interestTrigger;
            int hashCode15 = (hashCode14 + (f4 == null ? 0 : f4.hashCode())) * 31;
            Boolean bool = this.memoryFeature;
            int hashCode16 = (hashCode15 + (bool == null ? 0 : bool.hashCode())) * 31;
            Float f5 = this.autoCall;
            int hashCode17 = (hashCode16 + (f5 == null ? 0 : f5.hashCode())) * 31;
            CertificateBarrierType certificateBarrierType = this.barrierType;
            int hashCode18 = (((hashCode17 + (certificateBarrierType == null ? 0 : certificateBarrierType.hashCode())) * 31) + this.productType.hashCode()) * 31;
            Float f6 = this.outcomeInterestRate;
            int hashCode19 = (((((hashCode18 + (f6 == null ? 0 : f6.hashCode())) * 31) + Float.hashCode(this.redemptionPrice)) * 31) + Float.hashCode(this.issuePrice)) * 31;
            BondDayCountConvention bondDayCountConvention = this.dayCountConvention;
            int hashCode20 = (((hashCode19 + (bondDayCountConvention == null ? 0 : bondDayCountConvention.hashCode())) * 31) + Double.hashCode(this.nominalAmount)) * 31;
            Float f7 = this.structuringCost;
            int hashCode21 = (hashCode20 + (f7 == null ? 0 : f7.hashCode())) * 31;
            CouponType couponType = this.couponType;
            int hashCode22 = (hashCode21 + (couponType == null ? 0 : couponType.hashCode())) * 31;
            AccruedInterest accruedInterest = this.accruedInterest;
            int hashCode23 = (hashCode22 + (accruedInterest == null ? 0 : accruedInterest.hashCode())) * 31;
            InterestType interestType = this.interestType;
            int hashCode24 = (hashCode23 + (interestType == null ? 0 : interestType.hashCode())) * 31;
            RedemptionType redemptionType = this.redemptionType;
            int hashCode25 = (hashCode24 + (redemptionType == null ? 0 : redemptionType.hashCode())) * 31;
            BondYield bondYield = this.yield;
            return ((((((hashCode25 + (bondYield != null ? bondYield.hashCode() : 0)) * 31) + this.fundType.hashCode()) * 31) + this.incomePreference.hashCode()) * 31) + Integer.hashCode(this.riskLevel);
        }

        public String toString() {
            return "FlattedDetails(beta=" + this.beta + ", peRatio=" + this.peRatio + ", averageTargetPrice=" + this.averageTargetPrice + ", capitalization=" + this.capitalization + ", revenue=" + this.revenue + ", netIncome=" + this.netIncome + ", dividendYield=" + this.dividendYield + ", etpType=" + this.etpType + ", issuerCountry=" + this.issuerCountry + ", wlPercentage=" + this.wlPercentage + ", totalExpenseRatio=" + this.totalExpenseRatio + ", keyInformationDocumentUrl=" + this.keyInformationDocumentUrl + ", keyInvestorInformationDocumentUrl=" + this.keyInvestorInformationDocumentUrl + ", assetsUnderManagement=" + this.assetsUnderManagement + ", position=" + this.position + ", barrier=" + this.barrier + ", certificateType=" + this.certificateType + ", issuanceDate=" + this.issuanceDate + ", maturityDate=" + this.maturityDate + ", outcome=" + this.outcome + ", payFrequency=" + this.payFrequency + ", protection=" + this.protection + ", risk=" + this.risk + ", underlyingDescription=" + this.underlyingDescription + ", productBrochureAndTargetMarketUrl=" + this.productBrochureAndTargetMarketUrl + ", annualEquivalentCost=" + this.annualEquivalentCost + ", reserveByDate=" + this.reserveByDate + ", participationLevel=" + this.participationLevel + ", interestTrigger=" + this.interestTrigger + ", memoryFeature=" + this.memoryFeature + ", autoCall=" + this.autoCall + ", barrierType=" + this.barrierType + ", productType=" + this.productType + ", outcomeInterestRate=" + this.outcomeInterestRate + ", redemptionPrice=" + this.redemptionPrice + ", issuePrice=" + this.issuePrice + ", dayCountConvention=" + this.dayCountConvention + ", nominalAmount=" + this.nominalAmount + ", structuringCost=" + this.structuringCost + ", couponType=" + this.couponType + ", accruedInterest=" + this.accruedInterest + ", interestType=" + this.interestType + ", redemptionType=" + this.redemptionType + ", yield=" + this.yield + ", fundType=" + this.fundType + ", incomePreference=" + this.incomePreference + ", riskLevel=" + this.riskLevel + ")";
        }

        /* compiled from: DetailedInstrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$FlattedDetails;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<FlattedDetails> serializer() {
                return DetailedInstrument$FlattedDetails$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ FlattedDetails(int i, int i2, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, EtpType etpType, String str, Number number8, Number number9, String str2, String str3, long j, String str4, float f, InstrumentProductType instrumentProductType, String str5, String str6, CertificateOutcome certificateOutcome, DateFrequency dateFrequency, Float f2, int i3, String str7, String str8, Float f3, String str9, Float f4, Float f5, Boolean bool, Float f6, CertificateBarrierType certificateBarrierType, InstrumentProductType instrumentProductType2, Float f7, float f8, float f9, BondDayCountConvention bondDayCountConvention, double d, Float f10, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, RedemptionType redemptionType, BondYield bondYield, MutualFundType mutualFundType, MutualFundIncomePreference mutualFundIncomePreference, int i4, SerializationConstructorMarker serializationConstructorMarker) {
            if ((32767 != (i2 & 32767)) | (-1 != i)) {
                PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{-1, 32767}, DetailedInstrument$FlattedDetails$$serializer.INSTANCE.getDescriptor());
            }
            this.beta = number;
            this.peRatio = number2;
            this.averageTargetPrice = number3;
            this.capitalization = number4;
            this.revenue = number5;
            this.netIncome = number6;
            this.dividendYield = number7;
            this.etpType = etpType;
            this.issuerCountry = str;
            this.wlPercentage = number8;
            this.totalExpenseRatio = number9;
            this.keyInformationDocumentUrl = str2;
            this.keyInvestorInformationDocumentUrl = str3;
            this.assetsUnderManagement = j;
            this.position = str4;
            this.barrier = f;
            this.certificateType = instrumentProductType;
            this.issuanceDate = str5;
            this.maturityDate = str6;
            this.outcome = certificateOutcome;
            this.payFrequency = dateFrequency;
            this.protection = f2;
            this.risk = i3;
            this.underlyingDescription = str7;
            this.productBrochureAndTargetMarketUrl = str8;
            this.annualEquivalentCost = f3;
            this.reserveByDate = str9;
            this.participationLevel = f4;
            this.interestTrigger = f5;
            this.memoryFeature = bool;
            this.autoCall = f6;
            this.barrierType = certificateBarrierType;
            this.productType = instrumentProductType2;
            this.outcomeInterestRate = f7;
            this.redemptionPrice = f8;
            this.issuePrice = f9;
            this.dayCountConvention = bondDayCountConvention;
            this.nominalAmount = d;
            this.structuringCost = f10;
            this.couponType = couponType;
            this.accruedInterest = accruedInterest;
            this.interestType = interestType;
            this.redemptionType = redemptionType;
            this.yield = bondYield;
            this.fundType = mutualFundType;
            this.incomePreference = mutualFundIncomePreference;
            this.riskLevel = i4;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(FlattedDetails self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.beta);
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.peRatio);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.averageTargetPrice);
            output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.capitalization);
            output.encodeSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.revenue);
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.netIncome);
            output.encodeNullableSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.dividendYield);
            output.encodeSerializableElement(serialDesc, 7, lazyArr[7].getValue(), self.etpType);
            output.encodeNullableSerializableElement(serialDesc, 8, StringSerializer.INSTANCE, self.issuerCountry);
            output.encodeNullableSerializableElement(serialDesc, 9, lazyArr[9].getValue(), self.wlPercentage);
            output.encodeSerializableElement(serialDesc, 10, lazyArr[10].getValue(), self.totalExpenseRatio);
            output.encodeStringElement(serialDesc, 11, self.keyInformationDocumentUrl);
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.keyInvestorInformationDocumentUrl);
            output.encodeLongElement(serialDesc, 13, self.assetsUnderManagement);
            output.encodeStringElement(serialDesc, 14, self.position);
            output.encodeFloatElement(serialDesc, 15, self.barrier);
            output.encodeSerializableElement(serialDesc, 16, lazyArr[16].getValue(), self.certificateType);
            output.encodeStringElement(serialDesc, 17, self.issuanceDate);
            output.encodeStringElement(serialDesc, 18, self.maturityDate);
            output.encodeSerializableElement(serialDesc, 19, DetailedInstrument$CertificateOutcome$$serializer.INSTANCE, self.outcome);
            output.encodeNullableSerializableElement(serialDesc, 20, lazyArr[20].getValue(), self.payFrequency);
            output.encodeNullableSerializableElement(serialDesc, 21, FloatSerializer.INSTANCE, self.protection);
            output.encodeIntElement(serialDesc, 22, self.risk);
            output.encodeNullableSerializableElement(serialDesc, 23, StringSerializer.INSTANCE, self.underlyingDescription);
            output.encodeNullableSerializableElement(serialDesc, 24, StringSerializer.INSTANCE, self.productBrochureAndTargetMarketUrl);
            output.encodeNullableSerializableElement(serialDesc, 25, FloatSerializer.INSTANCE, self.annualEquivalentCost);
            output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.reserveByDate);
            output.encodeNullableSerializableElement(serialDesc, 27, FloatSerializer.INSTANCE, self.participationLevel);
            output.encodeNullableSerializableElement(serialDesc, 28, FloatSerializer.INSTANCE, self.interestTrigger);
            output.encodeNullableSerializableElement(serialDesc, 29, BooleanSerializer.INSTANCE, self.memoryFeature);
            output.encodeNullableSerializableElement(serialDesc, 30, FloatSerializer.INSTANCE, self.autoCall);
            output.encodeNullableSerializableElement(serialDesc, 31, lazyArr[31].getValue(), self.barrierType);
            output.encodeSerializableElement(serialDesc, 32, lazyArr[32].getValue(), self.productType);
            output.encodeNullableSerializableElement(serialDesc, 33, FloatSerializer.INSTANCE, self.outcomeInterestRate);
            output.encodeFloatElement(serialDesc, 34, self.redemptionPrice);
            output.encodeFloatElement(serialDesc, 35, self.issuePrice);
            output.encodeNullableSerializableElement(serialDesc, 36, lazyArr[36].getValue(), self.dayCountConvention);
            output.encodeDoubleElement(serialDesc, 37, self.nominalAmount);
            output.encodeNullableSerializableElement(serialDesc, 38, FloatSerializer.INSTANCE, self.structuringCost);
            output.encodeNullableSerializableElement(serialDesc, 39, lazyArr[39].getValue(), self.couponType);
            output.encodeNullableSerializableElement(serialDesc, 40, DetailedInstrument$AccruedInterest$$serializer.INSTANCE, self.accruedInterest);
            output.encodeNullableSerializableElement(serialDesc, 41, lazyArr[41].getValue(), self.interestType);
            output.encodeNullableSerializableElement(serialDesc, 42, lazyArr[42].getValue(), self.redemptionType);
            output.encodeNullableSerializableElement(serialDesc, 43, DetailedInstrument$BondYield$$serializer.INSTANCE, self.yield);
            output.encodeSerializableElement(serialDesc, 44, lazyArr[44].getValue(), self.fundType);
            output.encodeSerializableElement(serialDesc, 45, lazyArr[45].getValue(), self.incomePreference);
            output.encodeIntElement(serialDesc, 46, self.riskLevel);
        }

        public FlattedDetails(Number number, Number number2, Number number3, Number capitalization, Number revenue, Number netIncome, Number number4, EtpType etpType, String str, Number number5, Number totalExpenseRatio, String keyInformationDocumentUrl, String str2, long j, String position, float f, InstrumentProductType certificateType, String issuanceDate, String maturityDate, CertificateOutcome outcome, DateFrequency dateFrequency, Float f2, int i, String str3, String str4, Float f3, String str5, Float f4, Float f5, Boolean bool, Float f6, CertificateBarrierType certificateBarrierType, InstrumentProductType productType, Float f7, float f8, float f9, BondDayCountConvention bondDayCountConvention, double d, Float f10, CouponType couponType, AccruedInterest accruedInterest, InterestType interestType, RedemptionType redemptionType, BondYield bondYield, MutualFundType fundType, MutualFundIncomePreference incomePreference, int i2) {
            Intrinsics.checkNotNullParameter(capitalization, "capitalization");
            Intrinsics.checkNotNullParameter(revenue, "revenue");
            Intrinsics.checkNotNullParameter(netIncome, "netIncome");
            Intrinsics.checkNotNullParameter(etpType, "etpType");
            Intrinsics.checkNotNullParameter(totalExpenseRatio, "totalExpenseRatio");
            Intrinsics.checkNotNullParameter(keyInformationDocumentUrl, "keyInformationDocumentUrl");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(certificateType, "certificateType");
            Intrinsics.checkNotNullParameter(issuanceDate, "issuanceDate");
            Intrinsics.checkNotNullParameter(maturityDate, "maturityDate");
            Intrinsics.checkNotNullParameter(outcome, "outcome");
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(fundType, "fundType");
            Intrinsics.checkNotNullParameter(incomePreference, "incomePreference");
            this.beta = number;
            this.peRatio = number2;
            this.averageTargetPrice = number3;
            this.capitalization = capitalization;
            this.revenue = revenue;
            this.netIncome = netIncome;
            this.dividendYield = number4;
            this.etpType = etpType;
            this.issuerCountry = str;
            this.wlPercentage = number5;
            this.totalExpenseRatio = totalExpenseRatio;
            this.keyInformationDocumentUrl = keyInformationDocumentUrl;
            this.keyInvestorInformationDocumentUrl = str2;
            this.assetsUnderManagement = j;
            this.position = position;
            this.barrier = f;
            this.certificateType = certificateType;
            this.issuanceDate = issuanceDate;
            this.maturityDate = maturityDate;
            this.outcome = outcome;
            this.payFrequency = dateFrequency;
            this.protection = f2;
            this.risk = i;
            this.underlyingDescription = str3;
            this.productBrochureAndTargetMarketUrl = str4;
            this.annualEquivalentCost = f3;
            this.reserveByDate = str5;
            this.participationLevel = f4;
            this.interestTrigger = f5;
            this.memoryFeature = bool;
            this.autoCall = f6;
            this.barrierType = certificateBarrierType;
            this.productType = productType;
            this.outcomeInterestRate = f7;
            this.redemptionPrice = f8;
            this.issuePrice = f9;
            this.dayCountConvention = bondDayCountConvention;
            this.nominalAmount = d;
            this.structuringCost = f10;
            this.couponType = couponType;
            this.accruedInterest = accruedInterest;
            this.interestType = interestType;
            this.redemptionType = redemptionType;
            this.yield = bondYield;
            this.fundType = fundType;
            this.incomePreference = incomePreference;
            this.riskLevel = i2;
        }

        public final Number getBeta() {
            return this.beta;
        }

        public final Number getPeRatio() {
            return this.peRatio;
        }

        public final Number getAverageTargetPrice() {
            return this.averageTargetPrice;
        }

        public final Number getCapitalization() {
            return this.capitalization;
        }

        public final Number getRevenue() {
            return this.revenue;
        }

        public final Number getNetIncome() {
            return this.netIncome;
        }

        public final Number getDividendYield() {
            return this.dividendYield;
        }

        public final EtpType getEtpType() {
            return this.etpType;
        }

        public final String getIssuerCountry() {
            return this.issuerCountry;
        }

        public final Number getWlPercentage() {
            return this.wlPercentage;
        }

        public final Number getTotalExpenseRatio() {
            return this.totalExpenseRatio;
        }

        public final String getKeyInformationDocumentUrl() {
            return this.keyInformationDocumentUrl;
        }

        public final String getKeyInvestorInformationDocumentUrl() {
            return this.keyInvestorInformationDocumentUrl;
        }

        public final long getAssetsUnderManagement() {
            return this.assetsUnderManagement;
        }

        public final String getPosition() {
            return this.position;
        }

        public final float getBarrier() {
            return this.barrier;
        }

        public final InstrumentProductType getCertificateType() {
            return this.certificateType;
        }

        public final String getIssuanceDate() {
            return this.issuanceDate;
        }

        public final String getMaturityDate() {
            return this.maturityDate;
        }

        public final CertificateOutcome getOutcome() {
            return this.outcome;
        }

        public final DateFrequency getPayFrequency() {
            return this.payFrequency;
        }

        public final Float getProtection() {
            return this.protection;
        }

        public final int getRisk() {
            return this.risk;
        }

        public final String getUnderlyingDescription() {
            return this.underlyingDescription;
        }

        public final String getProductBrochureAndTargetMarketUrl() {
            return this.productBrochureAndTargetMarketUrl;
        }

        public final Float getAnnualEquivalentCost() {
            return this.annualEquivalentCost;
        }

        public final String getReserveByDate() {
            return this.reserveByDate;
        }

        public final Float getParticipationLevel() {
            return this.participationLevel;
        }

        public final Float getInterestTrigger() {
            return this.interestTrigger;
        }

        public final Boolean getMemoryFeature() {
            return this.memoryFeature;
        }

        public final Float getAutoCall() {
            return this.autoCall;
        }

        public final CertificateBarrierType getBarrierType() {
            return this.barrierType;
        }

        public final InstrumentProductType getProductType() {
            return this.productType;
        }

        public final Float getOutcomeInterestRate() {
            return this.outcomeInterestRate;
        }

        public final float getRedemptionPrice() {
            return this.redemptionPrice;
        }

        public final float getIssuePrice() {
            return this.issuePrice;
        }

        public final BondDayCountConvention getDayCountConvention() {
            return this.dayCountConvention;
        }

        public final double getNominalAmount() {
            return this.nominalAmount;
        }

        public final Float getStructuringCost() {
            return this.structuringCost;
        }

        public final CouponType getCouponType() {
            return this.couponType;
        }

        public final AccruedInterest getAccruedInterest() {
            return this.accruedInterest;
        }

        public final InterestType getInterestType() {
            return this.interestType;
        }

        public final RedemptionType getRedemptionType() {
            return this.redemptionType;
        }

        public final BondYield getYield() {
            return this.yield;
        }

        public final MutualFundType getFundType() {
            return this.fundType;
        }

        public final MutualFundIncomePreference getIncomePreference() {
            return this.incomePreference;
        }

        public final int getRiskLevel() {
            return this.riskLevel;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$EtpType;", "", "<init>", "(Ljava/lang/String;I)V", "NOTE", "COMMODITY", "FUND", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class EtpType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EtpType[] $VALUES;

        @SerializedName("note")
        @SerialName("note")
        public static final EtpType NOTE = new EtpType("NOTE", 0);

        @SerializedName("commodity")
        @SerialName("commodity")
        public static final EtpType COMMODITY = new EtpType("COMMODITY", 1);

        @SerializedName("fund")
        @SerialName("fund")
        public static final EtpType FUND = new EtpType("FUND", 2);

        private static final /* synthetic */ EtpType[] $values() {
            return new EtpType[]{NOTE, COMMODITY, FUND};
        }

        public static EnumEntries<EtpType> getEntries() {
            return $ENTRIES;
        }

        public static EtpType valueOf(String str) {
            return (EtpType) Enum.valueOf(EtpType.class, str);
        }

        public static EtpType[] values() {
            return (EtpType[]) $VALUES.clone();
        }

        private EtpType(String str, int i) {
        }

        static {
            EtpType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\tHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010¨\u0006+"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;", "", "maxCap", "", "maxInterest", "minInterest", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMaxCap$annotations", "()V", "getMaxCap", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMaxInterest$annotations", "getMaxInterest", "getMinInterest$annotations", "getMinInterest", "component1", "component2", "component3", "copy", "(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class CertificateOutcome {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName("maxCap")
        private final Float maxCap;

        @SerializedName("maxInterest")
        private final Float maxInterest;

        @SerializedName("minInterest")
        private final Float minInterest;

        public static /* synthetic */ CertificateOutcome copy$default(CertificateOutcome certificateOutcome, Float f, Float f2, Float f3, int i, Object obj) {
            if ((i & 1) != 0) {
                f = certificateOutcome.maxCap;
            }
            if ((i & 2) != 0) {
                f2 = certificateOutcome.maxInterest;
            }
            if ((i & 4) != 0) {
                f3 = certificateOutcome.minInterest;
            }
            return certificateOutcome.copy(f, f2, f3);
        }

        @SerialName("maxCap")
        public static /* synthetic */ void getMaxCap$annotations() {
        }

        @SerialName("maxInterest")
        public static /* synthetic */ void getMaxInterest$annotations() {
        }

        @SerialName("minInterest")
        public static /* synthetic */ void getMinInterest$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final Float getMaxCap() {
            return this.maxCap;
        }

        /* renamed from: component2, reason: from getter */
        public final Float getMaxInterest() {
            return this.maxInterest;
        }

        /* renamed from: component3, reason: from getter */
        public final Float getMinInterest() {
            return this.minInterest;
        }

        public final CertificateOutcome copy(Float maxCap, Float maxInterest, Float minInterest) {
            return new CertificateOutcome(maxCap, maxInterest, minInterest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CertificateOutcome)) {
                return false;
            }
            CertificateOutcome certificateOutcome = (CertificateOutcome) other;
            return Intrinsics.areEqual((Object) this.maxCap, (Object) certificateOutcome.maxCap) && Intrinsics.areEqual((Object) this.maxInterest, (Object) certificateOutcome.maxInterest) && Intrinsics.areEqual((Object) this.minInterest, (Object) certificateOutcome.minInterest);
        }

        public int hashCode() {
            Float f = this.maxCap;
            int hashCode = (f == null ? 0 : f.hashCode()) * 31;
            Float f2 = this.maxInterest;
            int hashCode2 = (hashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
            Float f3 = this.minInterest;
            return hashCode2 + (f3 != null ? f3.hashCode() : 0);
        }

        public String toString() {
            return "CertificateOutcome(maxCap=" + this.maxCap + ", maxInterest=" + this.maxInterest + ", minInterest=" + this.minInterest + ")";
        }

        /* compiled from: DetailedInstrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateOutcome;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<CertificateOutcome> serializer() {
                return DetailedInstrument$CertificateOutcome$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ CertificateOutcome(int i, Float f, Float f2, Float f3, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, DetailedInstrument$CertificateOutcome$$serializer.INSTANCE.getDescriptor());
            }
            this.maxCap = f;
            this.maxInterest = f2;
            this.minInterest = f3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(CertificateOutcome self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeNullableSerializableElement(serialDesc, 0, FloatSerializer.INSTANCE, self.maxCap);
            output.encodeNullableSerializableElement(serialDesc, 1, FloatSerializer.INSTANCE, self.maxInterest);
            output.encodeNullableSerializableElement(serialDesc, 2, FloatSerializer.INSTANCE, self.minInterest);
        }

        public CertificateOutcome(Float f, Float f2, Float f3) {
            this.maxCap = f;
            this.maxInterest = f2;
            this.minInterest = f3;
        }

        public final Float getMaxCap() {
            return this.maxCap;
        }

        public final Float getMaxInterest() {
            return this.maxInterest;
        }

        public final Float getMinInterest() {
            return this.minInterest;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CertificateBarrierType;", "", "<init>", "(Ljava/lang/String;I)V", "MONTHLY", "QUARTERLY", "SEMIANNUAL", "YEARLY", "MATURITY", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CertificateBarrierType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CertificateBarrierType[] $VALUES;

        @SerializedName("monthly")
        @SerialName("monthly")
        public static final CertificateBarrierType MONTHLY = new CertificateBarrierType("MONTHLY", 0);

        @SerializedName("quarterly")
        @SerialName("quarterly")
        public static final CertificateBarrierType QUARTERLY = new CertificateBarrierType("QUARTERLY", 1);

        @SerializedName("semiannual")
        @SerialName("semiannual")
        public static final CertificateBarrierType SEMIANNUAL = new CertificateBarrierType("SEMIANNUAL", 2);

        @SerializedName("yearly")
        @SerialName("yearly")
        public static final CertificateBarrierType YEARLY = new CertificateBarrierType("YEARLY", 3);

        @SerializedName("maturity")
        @SerialName("maturity")
        public static final CertificateBarrierType MATURITY = new CertificateBarrierType("MATURITY", 4);

        private static final /* synthetic */ CertificateBarrierType[] $values() {
            return new CertificateBarrierType[]{MONTHLY, QUARTERLY, SEMIANNUAL, YEARLY, MATURITY};
        }

        public static EnumEntries<CertificateBarrierType> getEntries() {
            return $ENTRIES;
        }

        public static CertificateBarrierType valueOf(String str) {
            return (CertificateBarrierType) Enum.valueOf(CertificateBarrierType.class, str);
        }

        public static CertificateBarrierType[] values() {
            return (CertificateBarrierType[]) $VALUES.clone();
        }

        private CertificateBarrierType(String str, int i) {
        }

        static {
            CertificateBarrierType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$DateFrequency;", "", "<init>", "(Ljava/lang/String;I)V", "YEARLY", "SEMIANNUAL", "BIENNIALLY", "QUARTERLY", "THRICE_ANNUALLY", "MONTHLY", "SEMIMONTHLY", "BIMONTHLY", "WEEKLY", "DAILY", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DateFrequency {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DateFrequency[] $VALUES;

        @SerializedName("yearly")
        @SerialName("yearly")
        public static final DateFrequency YEARLY = new DateFrequency("YEARLY", 0);

        @SerializedName("semiannual")
        @SerialName("semiannual")
        public static final DateFrequency SEMIANNUAL = new DateFrequency("SEMIANNUAL", 1);

        @SerializedName("biennially")
        @SerialName("biennially")
        public static final DateFrequency BIENNIALLY = new DateFrequency("BIENNIALLY", 2);

        @SerializedName("quarterly")
        @SerialName("quarterly")
        public static final DateFrequency QUARTERLY = new DateFrequency("QUARTERLY", 3);

        @SerializedName("thrice-annually")
        @SerialName("thrice-annually")
        public static final DateFrequency THRICE_ANNUALLY = new DateFrequency("THRICE_ANNUALLY", 4);

        @SerializedName("monthly")
        @SerialName("monthly")
        public static final DateFrequency MONTHLY = new DateFrequency("MONTHLY", 5);

        @SerializedName("semimonthly")
        @SerialName("semimonthly")
        public static final DateFrequency SEMIMONTHLY = new DateFrequency("SEMIMONTHLY", 6);

        @SerializedName("bimonthly")
        @SerialName("bimonthly")
        public static final DateFrequency BIMONTHLY = new DateFrequency("BIMONTHLY", 7);

        @SerializedName("weekly")
        @SerialName("weekly")
        public static final DateFrequency WEEKLY = new DateFrequency("WEEKLY", 8);

        @SerializedName("daily")
        @SerialName("daily")
        public static final DateFrequency DAILY = new DateFrequency("DAILY", 9);

        private static final /* synthetic */ DateFrequency[] $values() {
            return new DateFrequency[]{YEARLY, SEMIANNUAL, BIENNIALLY, QUARTERLY, THRICE_ANNUALLY, MONTHLY, SEMIMONTHLY, BIMONTHLY, WEEKLY, DAILY};
        }

        public static EnumEntries<DateFrequency> getEntries() {
            return $ENTRIES;
        }

        public static DateFrequency valueOf(String str) {
            return (DateFrequency) Enum.valueOf(DateFrequency.class, str);
        }

        public static DateFrequency[] values() {
            return (DateFrequency[]) $VALUES.clone();
        }

        private DateFrequency(String str, int i) {
        }

        static {
            DateFrequency[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundType;", "", "<init>", "(Ljava/lang/String;I)V", "OEIC", "UNIT_TRUST", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MutualFundType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MutualFundType[] $VALUES;

        @SerializedName("oeic")
        @SerialName("oeic")
        public static final MutualFundType OEIC = new MutualFundType("OEIC", 0);

        @SerializedName("unit-trust")
        @SerialName("unit-trust")
        public static final MutualFundType UNIT_TRUST = new MutualFundType("UNIT_TRUST", 1);

        private static final /* synthetic */ MutualFundType[] $values() {
            return new MutualFundType[]{OEIC, UNIT_TRUST};
        }

        public static EnumEntries<MutualFundType> getEntries() {
            return $ENTRIES;
        }

        public static MutualFundType valueOf(String str) {
            return (MutualFundType) Enum.valueOf(MutualFundType.class, str);
        }

        public static MutualFundType[] values() {
            return (MutualFundType[]) $VALUES.clone();
        }

        private MutualFundType(String str, int i) {
        }

        static {
            MutualFundType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$MutualFundIncomePreference;", "", "<init>", "(Ljava/lang/String;I)V", "ACCUMULATION", "INCOME", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class MutualFundIncomePreference {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MutualFundIncomePreference[] $VALUES;

        @SerializedName("accumulation")
        @SerialName("accumulation")
        public static final MutualFundIncomePreference ACCUMULATION = new MutualFundIncomePreference("ACCUMULATION", 0);

        @SerializedName("income")
        @SerialName("income")
        public static final MutualFundIncomePreference INCOME = new MutualFundIncomePreference("INCOME", 1);

        private static final /* synthetic */ MutualFundIncomePreference[] $values() {
            return new MutualFundIncomePreference[]{ACCUMULATION, INCOME};
        }

        public static EnumEntries<MutualFundIncomePreference> getEntries() {
            return $ENTRIES;
        }

        public static MutualFundIncomePreference valueOf(String str) {
            return (MutualFundIncomePreference) Enum.valueOf(MutualFundIncomePreference.class, str);
        }

        public static MutualFundIncomePreference[] values() {
            return (MutualFundIncomePreference[]) $VALUES.clone();
        }

        private MutualFundIncomePreference(String str, int i) {
        }

        static {
            MutualFundIncomePreference[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentProductType;", "", "<init>", "(Ljava/lang/String;I)V", "INCOME", "GROWTH", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InstrumentProductType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InstrumentProductType[] $VALUES;

        @SerializedName("income")
        @SerialName("income")
        public static final InstrumentProductType INCOME = new InstrumentProductType("INCOME", 0);

        @SerializedName("growth")
        @SerialName("growth")
        public static final InstrumentProductType GROWTH = new InstrumentProductType("GROWTH", 1);

        private static final /* synthetic */ InstrumentProductType[] $values() {
            return new InstrumentProductType[]{INCOME, GROWTH};
        }

        public static EnumEntries<InstrumentProductType> getEntries() {
            return $ENTRIES;
        }

        public static InstrumentProductType valueOf(String str) {
            return (InstrumentProductType) Enum.valueOf(InstrumentProductType.class, str);
        }

        public static InstrumentProductType[] values() {
            return (InstrumentProductType[]) $VALUES.clone();
        }

        private InstrumentProductType(String str, int i) {
        }

        static {
            InstrumentProductType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentExtra;", "", "code", "", "weight", "", "<init>", "(Ljava/lang/String;Ljava/lang/Number;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Number;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCode$annotations", "()V", "getCode", "()Ljava/lang/String;", "getWeight$annotations", "getWeight", "()Ljava/lang/Number;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class InstrumentExtra {

        @SerializedName("code")
        private final String code;

        @SerializedName("weight")
        private final Number weight;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$InstrumentExtra$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = DetailedInstrument.InstrumentExtra._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(Number.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ InstrumentExtra copy$default(InstrumentExtra instrumentExtra, String str, Number number, int i, Object obj) {
            if ((i & 1) != 0) {
                str = instrumentExtra.code;
            }
            if ((i & 2) != 0) {
                number = instrumentExtra.weight;
            }
            return instrumentExtra.copy(str, number);
        }

        @SerialName("code")
        public static /* synthetic */ void getCode$annotations() {
        }

        @SerialName("weight")
        public static /* synthetic */ void getWeight$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* renamed from: component2, reason: from getter */
        public final Number getWeight() {
            return this.weight;
        }

        public final InstrumentExtra copy(String code, Number weight) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(weight, "weight");
            return new InstrumentExtra(code, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentExtra)) {
                return false;
            }
            InstrumentExtra instrumentExtra = (InstrumentExtra) other;
            return Intrinsics.areEqual(this.code, instrumentExtra.code) && Intrinsics.areEqual(this.weight, instrumentExtra.weight);
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.weight.hashCode();
        }

        public String toString() {
            return "InstrumentExtra(code=" + this.code + ", weight=" + this.weight + ")";
        }

        /* compiled from: DetailedInstrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentExtra$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InstrumentExtra;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<InstrumentExtra> serializer() {
                return DetailedInstrument$InstrumentExtra$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ InstrumentExtra(int i, String str, Number number, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (i & 3)) {
                PluginExceptionsKt.throwMissingFieldException(i, 3, DetailedInstrument$InstrumentExtra$$serializer.INSTANCE.getDescriptor());
            }
            this.code = str;
            this.weight = number;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(InstrumentExtra self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeStringElement(serialDesc, 0, self.code);
            output.encodeSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.weight);
        }

        public InstrumentExtra(String code, Number weight) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(weight, "weight");
            this.code = code;
            this.weight = weight;
        }

        public final String getCode() {
            return this.code;
        }

        public final Number getWeight() {
            return this.weight;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondDayCountConvention;", "", "<init>", "(Ljava/lang/String;I)V", "CONV_30_360", "CONV_30E_360", "CONV_ACT_ACT", "CONV_ACT_360", "CONV_ACT_365", "CONV_1_1", "UNKNOWN", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class BondDayCountConvention {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BondDayCountConvention[] $VALUES;

        @SerializedName("30/360")
        @SerialName("30/360")
        public static final BondDayCountConvention CONV_30_360 = new BondDayCountConvention("CONV_30_360", 0);

        @SerializedName("30E/360")
        @SerialName("30E/360")
        public static final BondDayCountConvention CONV_30E_360 = new BondDayCountConvention("CONV_30E_360", 1);

        @SerializedName("ACT/ACT")
        @SerialName("ACT/ACT")
        public static final BondDayCountConvention CONV_ACT_ACT = new BondDayCountConvention("CONV_ACT_ACT", 2);

        @SerializedName("ACT/360")
        @SerialName("ACT/360")
        public static final BondDayCountConvention CONV_ACT_360 = new BondDayCountConvention("CONV_ACT_360", 3);

        @SerializedName("ACT/365")
        @SerialName("ACT/365")
        public static final BondDayCountConvention CONV_ACT_365 = new BondDayCountConvention("CONV_ACT_365", 4);

        @SerializedName("1/1")
        @SerialName("1/1")
        public static final BondDayCountConvention CONV_1_1 = new BondDayCountConvention("CONV_1_1", 5);

        @SerializedName("Unknown")
        @SerialName("Unknown")
        public static final BondDayCountConvention UNKNOWN = new BondDayCountConvention("UNKNOWN", 6);

        private static final /* synthetic */ BondDayCountConvention[] $values() {
            return new BondDayCountConvention[]{CONV_30_360, CONV_30E_360, CONV_ACT_ACT, CONV_ACT_360, CONV_ACT_365, CONV_1_1, UNKNOWN};
        }

        public static EnumEntries<BondDayCountConvention> getEntries() {
            return $ENTRIES;
        }

        public static BondDayCountConvention valueOf(String str) {
            return (BondDayCountConvention) Enum.valueOf(BondDayCountConvention.class, str);
        }

        public static BondDayCountConvention[] values() {
            return (BondDayCountConvention[]) $VALUES.clone();
        }

        private BondDayCountConvention(String str, int i) {
        }

        static {
            BondDayCountConvention[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$CouponType;", "", "<init>", "(Ljava/lang/String;I)V", "ZERO_COUPON", "RECURRING_COUPON", "ONE_OFF_COUPON", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class CouponType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CouponType[] $VALUES;

        @SerializedName("zero-coupon")
        @SerialName("zero-coupon")
        public static final CouponType ZERO_COUPON = new CouponType("ZERO_COUPON", 0);

        @SerializedName("recurring-coupon")
        @SerialName("recurring-coupon")
        public static final CouponType RECURRING_COUPON = new CouponType("RECURRING_COUPON", 1);

        @SerializedName("one-off-coupon")
        @SerialName("one-off-coupon")
        public static final CouponType ONE_OFF_COUPON = new CouponType("ONE_OFF_COUPON", 2);

        private static final /* synthetic */ CouponType[] $values() {
            return new CouponType[]{ZERO_COUPON, RECURRING_COUPON, ONE_OFF_COUPON};
        }

        public static EnumEntries<CouponType> getEntries() {
            return $ENTRIES;
        }

        public static CouponType valueOf(String str) {
            return (CouponType) Enum.valueOf(CouponType.class, str);
        }

        public static CouponType[] values() {
            return (CouponType[]) $VALUES.clone();
        }

        private CouponType(String str, int i) {
        }

        static {
            CouponType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "", "<init>", "(D)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IDLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAmount$annotations", "()V", "getAmount", "()D", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class AccruedInterest {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @SerializedName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        private final double amount;

        public static /* synthetic */ AccruedInterest copy$default(AccruedInterest accruedInterest, double d, int i, Object obj) {
            if ((i & 1) != 0) {
                d = accruedInterest.amount;
            }
            return accruedInterest.copy(d);
        }

        @SerialName(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT)
        public static /* synthetic */ void getAmount$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final double getAmount() {
            return this.amount;
        }

        public final AccruedInterest copy(double amount) {
            return new AccruedInterest(amount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AccruedInterest) && Double.compare(this.amount, ((AccruedInterest) other).amount) == 0;
        }

        public int hashCode() {
            return Double.hashCode(this.amount);
        }

        public String toString() {
            return "AccruedInterest(amount=" + this.amount + ")";
        }

        /* compiled from: DetailedInstrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$AccruedInterest;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<AccruedInterest> serializer() {
                return DetailedInstrument$AccruedInterest$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ AccruedInterest(int i, double d, SerializationConstructorMarker serializationConstructorMarker) {
            if (1 != (i & 1)) {
                PluginExceptionsKt.throwMissingFieldException(i, 1, DetailedInstrument$AccruedInterest$$serializer.INSTANCE.getDescriptor());
            }
            this.amount = d;
        }

        public AccruedInterest(double d) {
            this.amount = d;
        }

        public final double getAmount() {
            return this.amount;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$InterestType;", "", "<init>", "(Ljava/lang/String;I)V", "SHORT_TERM_DISCOUNT", "FIXED_RATE", "ZERO_COUPON", "FLOATING_RATE", "STEP_RESET", "INDEX_LINKED", "UNKNOWN", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class InterestType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ InterestType[] $VALUES;

        @SerializedName("short-term-discount")
        @SerialName("short-term-discount")
        public static final InterestType SHORT_TERM_DISCOUNT = new InterestType("SHORT_TERM_DISCOUNT", 0);

        @SerializedName("fixed-rate")
        @SerialName("fixed-rate")
        public static final InterestType FIXED_RATE = new InterestType("FIXED_RATE", 1);

        @SerializedName("zero-coupon")
        @SerialName("zero-coupon")
        public static final InterestType ZERO_COUPON = new InterestType("ZERO_COUPON", 2);

        @SerializedName("floating-rate")
        @SerialName("floating-rate")
        public static final InterestType FLOATING_RATE = new InterestType("FLOATING_RATE", 3);

        @SerializedName("step-reset")
        @SerialName("step-reset")
        public static final InterestType STEP_RESET = new InterestType("STEP_RESET", 4);

        @SerializedName("index-linked")
        @SerialName("index-linked")
        public static final InterestType INDEX_LINKED = new InterestType("INDEX_LINKED", 5);

        @SerializedName("unknown")
        @SerialName("unknown")
        public static final InterestType UNKNOWN = new InterestType("UNKNOWN", 6);

        private static final /* synthetic */ InterestType[] $values() {
            return new InterestType[]{SHORT_TERM_DISCOUNT, FIXED_RATE, ZERO_COUPON, FLOATING_RATE, STEP_RESET, INDEX_LINKED, UNKNOWN};
        }

        public static EnumEntries<InterestType> getEntries() {
            return $ENTRIES;
        }

        public static InterestType valueOf(String str) {
            return (InterestType) Enum.valueOf(InterestType.class, str);
        }

        public static InterestType[] values() {
            return (InterestType[]) $VALUES.clone();
        }

        private InterestType(String str, int i) {
        }

        static {
            InterestType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$RedemptionType;", "", "<init>", "(Ljava/lang/String;I)V", "MATURITY", "EARLY", "PARTIAL", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class RedemptionType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RedemptionType[] $VALUES;

        @SerializedName("maturity")
        @SerialName("maturity")
        public static final RedemptionType MATURITY = new RedemptionType("MATURITY", 0);

        @SerializedName("early")
        @SerialName("early")
        public static final RedemptionType EARLY = new RedemptionType("EARLY", 1);

        @SerializedName("partial")
        @SerialName("partial")
        public static final RedemptionType PARTIAL = new RedemptionType("PARTIAL", 2);

        private static final /* synthetic */ RedemptionType[] $values() {
            return new RedemptionType[]{MATURITY, EARLY, PARTIAL};
        }

        public static EnumEntries<RedemptionType> getEntries() {
            return $ENTRIES;
        }

        public static RedemptionType valueOf(String str) {
            return (RedemptionType) Enum.valueOf(RedemptionType.class, str);
        }

        public static RedemptionType[] values() {
            return (RedemptionType[]) $VALUES.clone();
        }

        private RedemptionType(String str, int i) {
        }

        static {
            RedemptionType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002'(B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J%\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0001¢\u0006\u0002\b&R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006)"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;", "", "ask", "Ljava/math/BigDecimal;", "bid", "mid", "<init>", "(Ljava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/math/BigDecimal;Ljava/math/BigDecimal;Ljava/math/BigDecimal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAsk$annotations", "()V", "getAsk", "()Ljava/math/BigDecimal;", "getBid$annotations", "getBid", "getMid$annotations", "getMid", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$data_playStoreRelease", "$serializer", "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @Serializable
    /* loaded from: classes9.dex */
    public static final /* data */ class BondYield {

        @SerializedName("ask")
        private final BigDecimal ask;

        @SerializedName("bid")
        private final BigDecimal bid;

        @SerializedName("mid")
        private final BigDecimal mid;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$BondYield$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_;
                _childSerializers$_anonymous_ = DetailedInstrument.BondYield._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$BondYield$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$0;
                _childSerializers$_anonymous_$0 = DetailedInstrument.BondYield._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.moneyfarm.data.publicApi.instruments.DetailedInstrument$BondYield$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer _childSerializers$_anonymous_$1;
                _childSerializers$_anonymous_$1 = DetailedInstrument.BondYield._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ContextualSerializer(Reflection.getOrCreateKotlinClass(BigDecimal.class), null, new KSerializer[0]);
        }

        public static /* synthetic */ BondYield copy$default(BondYield bondYield, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, int i, Object obj) {
            if ((i & 1) != 0) {
                bigDecimal = bondYield.ask;
            }
            if ((i & 2) != 0) {
                bigDecimal2 = bondYield.bid;
            }
            if ((i & 4) != 0) {
                bigDecimal3 = bondYield.mid;
            }
            return bondYield.copy(bigDecimal, bigDecimal2, bigDecimal3);
        }

        @SerialName("ask")
        public static /* synthetic */ void getAsk$annotations() {
        }

        @SerialName("bid")
        public static /* synthetic */ void getBid$annotations() {
        }

        @SerialName("mid")
        public static /* synthetic */ void getMid$annotations() {
        }

        /* renamed from: component1, reason: from getter */
        public final BigDecimal getAsk() {
            return this.ask;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getBid() {
            return this.bid;
        }

        /* renamed from: component3, reason: from getter */
        public final BigDecimal getMid() {
            return this.mid;
        }

        public final BondYield copy(BigDecimal ask, BigDecimal bid, BigDecimal mid) {
            return new BondYield(ask, bid, mid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BondYield)) {
                return false;
            }
            BondYield bondYield = (BondYield) other;
            return Intrinsics.areEqual(this.ask, bondYield.ask) && Intrinsics.areEqual(this.bid, bondYield.bid) && Intrinsics.areEqual(this.mid, bondYield.mid);
        }

        public int hashCode() {
            BigDecimal bigDecimal = this.ask;
            int hashCode = (bigDecimal == null ? 0 : bigDecimal.hashCode()) * 31;
            BigDecimal bigDecimal2 = this.bid;
            int hashCode2 = (hashCode + (bigDecimal2 == null ? 0 : bigDecimal2.hashCode())) * 31;
            BigDecimal bigDecimal3 = this.mid;
            return hashCode2 + (bigDecimal3 != null ? bigDecimal3.hashCode() : 0);
        }

        public String toString() {
            return "BondYield(ask=" + this.ask + ", bid=" + this.bid + ", mid=" + this.mid + ")";
        }

        /* compiled from: DetailedInstrument.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$BondYield;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<BondYield> serializer() {
                return DetailedInstrument$BondYield$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ BondYield(int i, BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3, SerializationConstructorMarker serializationConstructorMarker) {
            if (7 != (i & 7)) {
                PluginExceptionsKt.throwMissingFieldException(i, 7, DetailedInstrument$BondYield$$serializer.INSTANCE.getDescriptor());
            }
            this.ask = bigDecimal;
            this.bid = bigDecimal2;
            this.mid = bigDecimal3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$data_playStoreRelease(BondYield self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.ask);
            output.encodeNullableSerializableElement(serialDesc, 1, lazyArr[1].getValue(), self.bid);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.mid);
        }

        public BondYield(BigDecimal bigDecimal, BigDecimal bigDecimal2, BigDecimal bigDecimal3) {
            this.ask = bigDecimal;
            this.bid = bigDecimal2;
            this.mid = bigDecimal3;
        }

        public final BigDecimal getAsk() {
            return this.ask;
        }

        public final BigDecimal getBid() {
            return this.bid;
        }

        public final BigDecimal getMid() {
            return this.mid;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DetailedInstrument.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/data/publicApi/instruments/DetailedInstrument$Complexity;", "", "<init>", "(Ljava/lang/String;I)V", "COMPLEX", "SIMPLE", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Complexity {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Complexity[] $VALUES;

        @SerializedName("complex")
        @SerialName("complex")
        public static final Complexity COMPLEX = new Complexity("COMPLEX", 0);

        @SerializedName(FtsOptions.TOKENIZER_SIMPLE)
        @SerialName(FtsOptions.TOKENIZER_SIMPLE)
        public static final Complexity SIMPLE = new Complexity("SIMPLE", 1);

        private static final /* synthetic */ Complexity[] $values() {
            return new Complexity[]{COMPLEX, SIMPLE};
        }

        public static EnumEntries<Complexity> getEntries() {
            return $ENTRIES;
        }

        public static Complexity valueOf(String str) {
            return (Complexity) Enum.valueOf(Complexity.class, str);
        }

        public static Complexity[] values() {
            return (Complexity[]) $VALUES.clone();
        }

        private Complexity(String str, int i) {
        }

        static {
            Complexity[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}

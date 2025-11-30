package com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.profileinstaller.ProfileVerifier;
import arrow.core.None;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.domain.entities.portfolio.BreakdownIdType;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.ListContentItemKt;
import com.moneyfarm.ds.composables.MfChipGroupKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import com.moneyfarm.ui.compose.MfRangeSliderKt;
import com.moneyfarm.ui.compose.SimpleCardWithHeaderKt;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: AdvancedFilterAtoms.kt */
@Metadata(d1 = {"\u0000²\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u001aá\u0001\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u001c\u0010\u0011\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010\u001b\u001a¡\u0001\u0010\u001d\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00130 2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\n2\u001e\u0010\u0011\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00122\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0003¢\u0006\u0004\b%\u0010&\u001a\u007f\u0010'\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00130 2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010#\u001a\u00020\n2\u001e\u0010\u0011\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0003¢\u0006\u0002\u0010(\u001a©\u0001\u0010)\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u001e\u001a\u00020\u00102\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020*0 2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\b\u0002\u0010#\u001a\u00020\n2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100-2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100-2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0003¢\u0006\u0002\u0010/\u001a\u0091\u0001\u00100\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u0002012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002020\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u00122\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0003¢\u0006\u0002\u00107\u001a\u0091\u0001\u00108\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u0002092\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020:0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u00122\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0003¢\u0006\u0002\u0010;\u001ay\u0010<\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020=2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020>0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010@\u001a{\u0010A\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020B2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010E\u001a{\u0010F\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020G2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010H\u001a{\u0010I\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020J2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010K\u001ay\u0010L\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020M2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020N0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010O\u001ay\u0010P\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020Q2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020R0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010S\u001a\u0087\u0001\u0010T\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u00130 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002020\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010V\u001a{\u0010W\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020X2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010Y\u001a{\u0010Z\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020[2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010\\\u001a{\u0010]\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020^2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010_\u001ay\u0010`\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020b0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010c\u001a{\u0010d\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020e2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0007¢\u0006\u0002\u0010f\u001ay\u0010g\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020h2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00152<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020i0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0007¢\u0006\u0002\u0010j\u001a\u0091\u0001\u0010k\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020l2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020m0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u00122\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0003¢\u0006\u0002\u0010n\u001a\u0091\u0001\u0010o\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020p2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020q0\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u00122\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0003¢\u0006\u0002\u0010r\u001as\u0010s\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00130 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0001¢\u0006\u0002\u0010t\u001a»\u0001\u0010u\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020*0 2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(w\u0012\u0004\u0012\u00020\u00100-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(w\u0012\u0004\u0012\u00020\u00100-26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010x\u001a}\u0010y\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0012\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020{0 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010|\u001aÅ\u0001\u0010}\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0012\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020*0 2\u0014\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\f2!\u0010,\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(w\u0012\u0004\u0012\u00020\u00100-2!\u0010.\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(w\u0012\u0004\u0012\u00020\u00100-26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(C\u0012\u0013\u0012\u00110\r¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010~\u001at\u0010\u007f\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0013\u0010z\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002H\u00020\u0080\u00010 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0002\u0010t\u001a\u0094\u0001\u0010\u0081\u0001\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0012\b\u0002\u0010\u0082\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0083\u0001\u0018\u00010 2\u0013\u0010z\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002H\u00020\u0084\u00010 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2<\u0010\u0011\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u0002H\u00020\u0013¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(U\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u00010\u0012H\u0003¢\u0006\u0003\u0010\u0085\u0001\u001a;\u0010\u0086\u0001\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015H\u0003¢\u0006\u0003\u0010\u0087\u0001\u001aR\u0010\u0088\u0001\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020\n2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00152\u0013\u0010\u0089\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0003\b\u008a\u0001H\u0003¢\u0006\u0003\u0010\u008b\u0001\u001a\u000f\u0010\u008c\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u008e\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u008f\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0090\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0091\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0092\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0093\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0094\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0095\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0096\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0097\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0098\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u0099\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u009a\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u009b\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u009c\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u009d\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\u001a\u000f\u0010\u009e\u0001\u001a\u00020\u0001H\u0003¢\u0006\u0003\u0010\u008d\u0001\"\u000e\u0010\u001c\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u009f\u0001"}, d2 = {"DisplayAtom", "", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "atom", "modifier", "Landroidx/compose/ui/Modifier;", "maxItems", "", "clipContent", "", "rangeOptions", "Lkotlin/Pair;", "", "selectedOptions", "", "", "onSelectionChanged", "Lkotlin/Function2;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "onOpenCta", "Lkotlin/Function0;", "onSeeAllAssetClassClick", "onSeeAllEtfIssuerClick", "onSeeAllBondIssuerClick", "onSeeAllCouponFrequencyClick", "onRangeChanged", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;Landroidx/compose/ui/Modifier;IZLkotlin/Pair;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "DEFAULT_MAX_ITEMS", "DisplayFilterWithSeeAll", "title", ECommerceParamNames.FILTERS, "", "seeAllKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "hasCta", "onSeeAllClick", "DisplayFilterWithSeeAll-2UXyd7w", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;IZLjava/util/Set;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplaySimpleFilter", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Ljava/util/Set;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayRangeFilter", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "selectedRange", "leftValueFormatter", "Lkotlin/Function1;", "rightValueFormatter", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/Pair;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAssetClassAtom", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AssetClass;", "Lcom/moneyfarm/domain/entities/portfolio/BreakdownIdType;", "Lkotlin/ParameterName;", "name", "filterType", "isSelected", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AssetClass;Landroidx/compose/ui/Modifier;IZLjava/util/Set;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayIssuer", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer$EtfIssuer;", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Issuer;Landroidx/compose/ui/Modifier;IZLjava/util/Set;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayMarketCapAtom", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap$Type;", "optionId", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$MarketCap;Landroidx/compose/ui/Modifier;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomDividendYeld", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$DividendYeld;", "min", "max", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$DividendYeld;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomPeRatio", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$PeRatio;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$PeRatio;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomBeta", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Beta;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Beta;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomEtfTypes", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$EtfTypes;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$EtpType;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$EtfTypes;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomFees", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Fees;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity$OrderType;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Fees;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "BreakdownFilterDisplayAtom", "item", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLjava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomTer", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Ter;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$Ter;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomAnnualInterest", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AnnualInterest;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$AnnualInterest;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomAnnualYeldMaturity", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$YeldMaturity;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$YeldMaturity;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomCouponType", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponType;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponType;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomAnnualBondMaturity", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondMaturity;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondMaturity;Lkotlin/Pair;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayAtomBondType", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType$Type;", "(Landroidx/compose/ui/Modifier;Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondType;Ljava/util/Set;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DisplayCouponFrequencyAtom", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponFrequency;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$CouponFrequency;Landroidx/compose/ui/Modifier;IZLjava/util/Set;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisplayBondIssuerAtom", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer$Issuer;", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup$BondIssuer;Landroidx/compose/ui/Modifier;IZLjava/util/Set;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FiltersByType", "(Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "FiltersByTypeWithRange", "ranges", "value", "(Ljava/util/List;Lkotlin/Pair;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "CheckBoxAtom", "items", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "RangeAtomWithSelection", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/Pair;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ChipAtom", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "MultiChipAtom", "icons", "Lcom/moneyfarm/ds/HugeIcons;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Ljava/util/List;Ljava/util/Set;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "FilterTitle", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FilterCard", "content", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "PreviewMarketCap", "(Landroidx/compose/runtime/Composer;I)V", "PreviewAssetClass", "PreviewBeta", "PreviewEtfTypes", "PreviewBondType", "PreviewSector", "PreviewRegion", "PreviewDividendYield", "PreviewPeRatio", "PreviewFees", "PreviewTer", "PreviewIssuer", "PreviewAnnualInterest", "PreviewBondMaturity", "PreviewCouponType", "PreviewYieldMaturity", "PreviewBondIssuer", "PreviewCouponFrequency", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AdvancedFilterAtomsKt {
    private static final int DEFAULT_MAX_ITEMS = 4;

    /* compiled from: AdvancedFilterAtoms.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BreakdownIdType.values().length];
            try {
                iArr[BreakdownIdType.ConsumerCyclicals.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BreakdownIdType.Energy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BreakdownIdType.Finance.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BreakdownIdType.ConsumerNonCyclicals.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BreakdownIdType.Industrials.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BreakdownIdType.NonEnergyMaterials.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BreakdownIdType.Technology.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BreakdownIdType.Telecommunications.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BreakdownIdType.Utilities.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BreakdownIdType.NonCorporate.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BreakdownIdType.Etf.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BreakdownIdType.MutualFund.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BreakdownIdType.Stock.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BreakdownIdType.Bond.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BreakdownIdType.Right.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BreakdownIdType.CashAndShortTermGovernmentBonds.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BreakdownIdType.DevelopedMarketsGovernmentBonds.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BreakdownIdType.InvestmentGradeCorporateBonds.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BreakdownIdType.InflationLinkedBonds.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BreakdownIdType.HighYieldAndEmergingMarketsBonds.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BreakdownIdType.DevelopedMarketsEquity.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BreakdownIdType.EmergingMarketsEquity.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BreakdownIdType.CommoditiesAndRealEstate.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BreakdownIdType.Cash.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BreakdownIdType.MultiAsset.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BreakdownIdType.IndividualBond.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BreakdownIdType.Certificate.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BreakdownIdType.Other.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BreakdownIdType.Unknown.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[BreakdownIdType.China.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[BreakdownIdType.EmergingExChina.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[BreakdownIdType.Eurozone.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[BreakdownIdType.Global.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[BreakdownIdType.Japan.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[BreakdownIdType.OtherDeveloped.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[BreakdownIdType.UnitedKingdom.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[BreakdownIdType.UnitStates.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownFilterDisplayAtom$lambda$35(Modifier modifier, String str, boolean z, List list, Set set, Function2 function2, int i, int i2, Composer composer, int i3) {
        BreakdownFilterDisplayAtom(modifier, str, z, list, set, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckBoxAtom$lambda$70(Modifier modifier, List list, Set set, Function2 function2, int i, int i2, Composer composer, int i3) {
        CheckBoxAtom(modifier, list, set, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChipAtom$lambda$84(List list, Set set, Function2 function2, int i, Composer composer, int i2) {
        ChipAtom(list, set, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAssetClassAtom$lambda$11(AdvancedFilterGroup.AssetClass assetClass, Modifier modifier, int i, boolean z, Set set, Function2 function2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        DisplayAssetClassAtom(assetClass, modifier, i, z, set, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtom$lambda$0(AdvancedFilterGroup advancedFilterGroup, Modifier modifier, int i, boolean z, Pair pair, Set set, Function2 function2, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function2 function22, int i2, int i3, int i4, Composer composer, int i5) {
        DisplayAtom(advancedFilterGroup, modifier, i, z, pair, set, function2, function0, function02, function03, function04, function05, function22, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomAnnualBondMaturity$lambda$56(Modifier modifier, AdvancedFilterGroup.BondMaturity bondMaturity, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomAnnualBondMaturity(modifier, bondMaturity, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomAnnualInterest$lambda$45(Modifier modifier, AdvancedFilterGroup.AnnualInterest annualInterest, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomAnnualInterest(modifier, annualInterest, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomAnnualYeldMaturity$lambda$50(Modifier modifier, AdvancedFilterGroup.YeldMaturity yeldMaturity, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomAnnualYeldMaturity(modifier, yeldMaturity, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomBeta$lambda$28(Modifier modifier, AdvancedFilterGroup.Beta beta, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomBeta(modifier, beta, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomBondType$lambda$57(Modifier modifier, AdvancedFilterGroup.BondType bondType, Set set, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        DisplayAtomBondType(modifier, bondType, set, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomCouponType$lambda$51(Modifier modifier, AdvancedFilterGroup.CouponType couponType, Set set, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        DisplayAtomCouponType(modifier, couponType, set, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomDividendYeld$lambda$18(Modifier modifier, AdvancedFilterGroup.DividendYeld dividendYeld, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomDividendYeld(modifier, dividendYeld, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomEtfTypes$lambda$29(Modifier modifier, AdvancedFilterGroup.EtfTypes etfTypes, Set set, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        DisplayAtomEtfTypes(modifier, etfTypes, set, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomFees$lambda$30(Modifier modifier, AdvancedFilterGroup.Fees fees, Set set, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        DisplayAtomFees(modifier, fees, set, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomPeRatio$lambda$23(Modifier modifier, AdvancedFilterGroup.PeRatio peRatio, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomPeRatio(modifier, peRatio, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAtomTer$lambda$40(Modifier modifier, AdvancedFilterGroup.Ter ter, Pair pair, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayAtomTer(modifier, ter, pair, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayBondIssuerAtom$lambda$59(AdvancedFilterGroup.BondIssuer bondIssuer, Modifier modifier, int i, boolean z, Set set, Function2 function2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        DisplayBondIssuerAtom(bondIssuer, modifier, i, z, set, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayCouponFrequencyAtom$lambda$58(AdvancedFilterGroup.CouponFrequency couponFrequency, Modifier modifier, int i, boolean z, Set set, Function2 function2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        DisplayCouponFrequencyAtom(couponFrequency, modifier, i, z, set, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayFilterWithSeeAll_2UXyd7w$lambda$6(String str, List list, Modifier modifier, int i, boolean z, Set set, String str2, boolean z2, Function2 function2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        m19364DisplayFilterWithSeeAll2UXyd7w(str, list, modifier, i, z, set, str2, z2, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayIssuer$lambda$12(AdvancedFilterGroup.Issuer issuer, Modifier modifier, int i, boolean z, Set set, Function2 function2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        DisplayIssuer(issuer, modifier, i, z, set, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayMarketCapAtom$lambda$13(AdvancedFilterGroup.MarketCap marketCap, Modifier modifier, Set set, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        DisplayMarketCapAtom(marketCap, modifier, set, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayRangeFilter$lambda$10(String str, List list, Modifier modifier, Pair pair, boolean z, Function1 function1, Function1 function12, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplayRangeFilter(str, list, modifier, pair, z, function1, function12, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplaySimpleFilter$lambda$8(String str, List list, Modifier modifier, Set set, boolean z, Function2 function2, Function0 function0, int i, int i2, Composer composer, int i3) {
        DisplaySimpleFilter(str, list, modifier, set, z, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterCard$lambda$98(Modifier modifier, String str, boolean z, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        FilterCard(modifier, str, z, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterTitle$lambda$96(Modifier modifier, String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        FilterTitle(modifier, str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FiltersByType$lambda$63(List list, Set set, Function2 function2, int i, Composer composer, int i2) {
        FiltersByType(list, set, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FiltersByTypeWithRange$lambda$64(List list, Pair pair, Function1 function1, Function1 function12, Function2 function2, int i, Composer composer, int i2) {
        FiltersByTypeWithRange(list, pair, function1, function12, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiChipAtom$lambda$92(Modifier modifier, List list, List list2, Set set, Function2 function2, int i, int i2, Composer composer, int i3) {
        MultiChipAtom(modifier, list, list2, set, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewAnnualInterest$lambda$111(int i, Composer composer, int i2) {
        PreviewAnnualInterest(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewAssetClass$lambda$100(int i, Composer composer, int i2) {
        PreviewAssetClass(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBeta$lambda$101(int i, Composer composer, int i2) {
        PreviewBeta(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBondIssuer$lambda$115(int i, Composer composer, int i2) {
        PreviewBondIssuer(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBondMaturity$lambda$112(int i, Composer composer, int i2) {
        PreviewBondMaturity(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBondType$lambda$103(int i, Composer composer, int i2) {
        PreviewBondType(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewCouponFrequency$lambda$116(int i, Composer composer, int i2) {
        PreviewCouponFrequency(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewCouponType$lambda$113(int i, Composer composer, int i2) {
        PreviewCouponType(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewDividendYield$lambda$106(int i, Composer composer, int i2) {
        PreviewDividendYield(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewEtfTypes$lambda$102(int i, Composer composer, int i2) {
        PreviewEtfTypes(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFees$lambda$108(int i, Composer composer, int i2) {
        PreviewFees(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewIssuer$lambda$110(int i, Composer composer, int i2) {
        PreviewIssuer(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMarketCap$lambda$99(int i, Composer composer, int i2) {
        PreviewMarketCap(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewPeRatio$lambda$107(int i, Composer composer, int i2) {
        PreviewPeRatio(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewRegion$lambda$105(int i, Composer composer, int i2) {
        PreviewRegion(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewSector$lambda$104(int i, Composer composer, int i2) {
        PreviewSector(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewTer$lambda$109(int i, Composer composer, int i2) {
        PreviewTer(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewYieldMaturity$lambda$114(int i, Composer composer, int i2) {
        PreviewYieldMaturity(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeAtomWithSelection$lambda$78(Modifier modifier, List list, Pair pair, Function1 function1, Function1 function12, Function2 function2, int i, int i2, Composer composer, int i3) {
        RangeAtomWithSelection(modifier, list, pair, function1, function12, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T extends AdvancedFilterGroup> void DisplayAtom(final T atom, Modifier modifier, int i, boolean z, Pair<Float, Float> pair, final Set<String> selectedOptions, final Function2<? super AdvancedFilter<?>, ? super Boolean, Unit> onSelectionChanged, final Function0<Unit> onOpenCta, final Function0<Unit> onSeeAllAssetClassClick, final Function0<Unit> onSeeAllEtfIssuerClick, final Function0<Unit> onSeeAllBondIssuerClick, final Function0<Unit> onSeeAllCouponFrequencyClick, final Function2<? super Float, ? super Float, Unit> onRangeChanged, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        final boolean z2;
        final Pair<Float, Float> pair2;
        final Modifier.Companion companion;
        final int i11;
        ScopeUpdateScope endRestartGroup;
        Pair<Float, Float> pair3;
        Pair<Float, Float> pair4;
        Pair<Float, Float> pair5;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Intrinsics.checkNotNullParameter(onSeeAllAssetClassClick, "onSeeAllAssetClassClick");
        Intrinsics.checkNotNullParameter(onSeeAllEtfIssuerClick, "onSeeAllEtfIssuerClick");
        Intrinsics.checkNotNullParameter(onSeeAllBondIssuerClick, "onSeeAllBondIssuerClick");
        Intrinsics.checkNotNullParameter(onSeeAllCouponFrequencyClick, "onSeeAllCouponFrequencyClick");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Composer startRestartGroup = composer.startRestartGroup(-178546418);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtom)N(atom,modifier,maxItems,clipContent,rangeOptions,selectedOptions,onSelectionChanged,onOpenCta,onSeeAllAssetClassClick,onSeeAllEtfIssuerClick,onSeeAllBondIssuerClick,onSeeAllCouponFrequencyClick,onRangeChanged):AdvancedFilterAtoms.kt#yoj6jn");
        if ((i2 & 6) == 0) {
            i5 = ((i2 & 8) == 0 ? startRestartGroup.changed(atom) : startRestartGroup.changedInstance(atom) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        int i12 = i4 & 2;
        if (i12 != 0) {
            i5 |= 48;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i2 & 48) == 0) {
                i5 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            }
        }
        int i13 = i4 & 4;
        if (i13 != 0) {
            i5 |= 384;
        } else if ((i2 & 384) == 0) {
            i6 = i;
            i5 |= startRestartGroup.changed(i6) ? 256 : 128;
            i7 = i4 & 8;
            if (i7 == 0) {
                i5 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i5 |= startRestartGroup.changed(z) ? 2048 : 1024;
                i8 = i4 & 16;
                if (i8 != 0) {
                    i5 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    i5 |= startRestartGroup.changed(pair) ? 16384 : 8192;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i5 |= startRestartGroup.changedInstance(selectedOptions) ? 131072 : 65536;
                    }
                    if ((i2 & 1572864) == 0) {
                        i5 |= startRestartGroup.changedInstance(onSelectionChanged) ? 1048576 : 524288;
                    }
                    if ((i2 & 12582912) == 0) {
                        i5 |= startRestartGroup.changedInstance(onOpenCta) ? 8388608 : 4194304;
                    }
                    if ((i2 & 100663296) == 0) {
                        i5 |= startRestartGroup.changedInstance(onSeeAllAssetClassClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    if ((i2 & 805306368) == 0) {
                        i5 |= startRestartGroup.changedInstance(onSeeAllEtfIssuerClick) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                    }
                    if ((i3 & 6) != 0) {
                        i9 = i3 | (startRestartGroup.changedInstance(onSeeAllBondIssuerClick) ? 4 : 2);
                    } else {
                        i9 = i3;
                    }
                    if ((i3 & 48) == 0) {
                        i9 |= startRestartGroup.changedInstance(onSeeAllCouponFrequencyClick) ? 32 : 16;
                    }
                    if ((i3 & 384) == 0) {
                        i9 |= startRestartGroup.changedInstance(onRangeChanged) ? 256 : 128;
                    }
                    i10 = i9;
                    if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i10 & 147) != 146, i5 & 1)) {
                        startRestartGroup.skipToGroupEnd();
                        z2 = z;
                        pair2 = pair;
                        companion = modifier2;
                        i11 = i6;
                    } else {
                        companion = i12 != 0 ? Modifier.INSTANCE : modifier2;
                        int i14 = i13 != 0 ? 4 : i6;
                        boolean z3 = i7 != 0 ? true : z;
                        Pair<Float, Float> pair6 = i8 != 0 ? null : pair;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-178546418, i5, i10, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtom (AdvancedFilterAtoms.kt:59)");
                        }
                        if (atom instanceof AdvancedFilterGroup.AssetClass) {
                            startRestartGroup.startReplaceGroup(-1906172646);
                            ComposerKt.sourceInformation(startRestartGroup, "62@2808L410");
                            Modifier modifier3 = companion;
                            DisplayAssetClassAtom((AdvancedFilterGroup.AssetClass) atom, modifier3, i14, z3, selectedOptions, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), onSeeAllAssetClassClick, startRestartGroup, ((i5 >> 6) & 3670016) | (i5 & 8176) | ((i5 >> 3) & 57344), 0);
                            companion = modifier3;
                            startRestartGroup = startRestartGroup;
                            startRestartGroup.endReplaceGroup();
                            pair5 = pair6;
                        } else {
                            int i15 = i14;
                            boolean z4 = z3;
                            if (atom instanceof AdvancedFilterGroup.MarketCap) {
                                startRestartGroup.startReplaceGroup(-1905711180);
                                ComposerKt.sourceInformation(startRestartGroup, "73@3276L320");
                                Modifier modifier4 = companion;
                                DisplayMarketCapAtom((AdvancedFilterGroup.MarketCap) atom, modifier4, selectedOptions, onOpenCta, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, (i5 & b.p) | ((i5 >> 9) & 896) | ((i5 >> 12) & 7168), 0);
                                companion = modifier4;
                                startRestartGroup.endReplaceGroup();
                            } else if (atom instanceof AdvancedFilterGroup.Sector) {
                                startRestartGroup.startReplaceGroup(215632156);
                                ComposerKt.sourceInformation(startRestartGroup, "82@3651L366");
                                BreakdownFilterDisplayAtom(companion, atom.getTitle(), atom.getInfoMessage() != null, ((AdvancedFilterGroup.Sector) atom).getFilters(), selectedOptions, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, 57358 & (i5 >> 3), 0);
                                startRestartGroup = startRestartGroup;
                                startRestartGroup.endReplaceGroup();
                            } else if (atom instanceof AdvancedFilterGroup.Region) {
                                startRestartGroup.startReplaceGroup(215645628);
                                ComposerKt.sourceInformation(startRestartGroup, "92@4072L366");
                                BreakdownFilterDisplayAtom(companion, atom.getTitle(), atom.getInfoMessage() != null, ((AdvancedFilterGroup.Region) atom).getFilters(), selectedOptions, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, 57358 & (i5 >> 3), 0);
                                startRestartGroup = startRestartGroup;
                                startRestartGroup.endReplaceGroup();
                            } else {
                                if (atom instanceof AdvancedFilterGroup.Beta) {
                                    startRestartGroup.startReplaceGroup(215658491);
                                    ComposerKt.sourceInformation(startRestartGroup, "101@4479L205");
                                    pair3 = pair6;
                                    DisplayAtomBeta(companion, (AdvancedFilterGroup.Beta) atom, pair3, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    pair3 = pair6;
                                    if (atom instanceof AdvancedFilterGroup.DividendYeld) {
                                        startRestartGroup.startReplaceGroup(215666627);
                                        ComposerKt.sourceInformation(startRestartGroup, "109@4733L213");
                                        DisplayAtomDividendYeld(companion, (AdvancedFilterGroup.DividendYeld) atom, pair3, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                        startRestartGroup.endReplaceGroup();
                                    } else {
                                        if (atom instanceof AdvancedFilterGroup.PeRatio) {
                                            startRestartGroup.startReplaceGroup(215674846);
                                            ComposerKt.sourceInformation(startRestartGroup, "117@4990L208");
                                            DisplayAtomPeRatio(companion, (AdvancedFilterGroup.PeRatio) atom, pair3, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                            pair4 = pair3;
                                            startRestartGroup.endReplaceGroup();
                                        } else {
                                            pair4 = pair3;
                                            if (atom instanceof AdvancedFilterGroup.EtfTypes) {
                                                startRestartGroup.startReplaceGroup(-1903760753);
                                                ComposerKt.sourceInformation(startRestartGroup, "125@5243L293");
                                                DisplayAtomEtfTypes(companion, (AdvancedFilterGroup.EtfTypes) atom, selectedOptions, onOpenCta, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 9) & 896) | ((i5 >> 12) & 7168), 0);
                                                startRestartGroup.endReplaceGroup();
                                            } else if (atom instanceof AdvancedFilterGroup.Fees) {
                                                startRestartGroup.startReplaceGroup(-1903429425);
                                                ComposerKt.sourceInformation(startRestartGroup, "133@5577L293");
                                                DisplayAtomFees(companion, (AdvancedFilterGroup.Fees) atom, selectedOptions, onOpenCta, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 9) & 896) | ((i5 >> 12) & 7168), 0);
                                                startRestartGroup.endReplaceGroup();
                                            } else {
                                                if (atom instanceof AdvancedFilterGroup.Ter) {
                                                    startRestartGroup.startReplaceGroup(215704282);
                                                    ComposerKt.sourceInformation(startRestartGroup, "141@5910L204");
                                                    DisplayAtomTer(companion, (AdvancedFilterGroup.Ter) atom, pair4, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                                    pair5 = pair4;
                                                    startRestartGroup.endReplaceGroup();
                                                } else {
                                                    pair5 = pair4;
                                                    if (atom instanceof AdvancedFilterGroup.Issuer) {
                                                        startRestartGroup.startReplaceGroup(-1902851926);
                                                        ComposerKt.sourceInformation(startRestartGroup, "149@6157L362");
                                                        Modifier modifier5 = companion;
                                                        i14 = i15;
                                                        z3 = z4;
                                                        DisplayIssuer((AdvancedFilterGroup.Issuer) atom, modifier5, i14, z3, selectedOptions, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), onSeeAllEtfIssuerClick, startRestartGroup, (i5 & 8176) | ((i5 >> 3) & 57344) | ((i5 >> 9) & 3670016), 0);
                                                        companion = modifier5;
                                                        startRestartGroup = startRestartGroup;
                                                        startRestartGroup.endReplaceGroup();
                                                    } else if (atom instanceof AdvancedFilterGroup.AnnualInterest) {
                                                        startRestartGroup.startReplaceGroup(215725413);
                                                        ComposerKt.sourceInformation(startRestartGroup, "159@6570L215");
                                                        DisplayAtomAnnualInterest(companion, (AdvancedFilterGroup.AnnualInterest) atom, pair5, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                                        startRestartGroup.endReplaceGroup();
                                                    } else if (atom instanceof AdvancedFilterGroup.BondMaturity) {
                                                        startRestartGroup.startReplaceGroup(215733865);
                                                        ComposerKt.sourceInformation(startRestartGroup, "167@6834L219");
                                                        DisplayAtomAnnualBondMaturity(companion, (AdvancedFilterGroup.BondMaturity) atom, pair5, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                                        pair4 = pair5;
                                                        startRestartGroup.endReplaceGroup();
                                                    } else {
                                                        pair4 = pair5;
                                                        if (atom instanceof AdvancedFilterGroup.CouponType) {
                                                            startRestartGroup.startReplaceGroup(-1901918392);
                                                            ComposerKt.sourceInformation(startRestartGroup, "175@7100L300");
                                                            DisplayAtomCouponType(companion, (AdvancedFilterGroup.CouponType) atom, selectedOptions, onOpenCta, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 9) & 896) | ((i5 >> 12) & 7168), 0);
                                                            startRestartGroup.endReplaceGroup();
                                                        } else if (atom instanceof AdvancedFilterGroup.YeldMaturity) {
                                                            startRestartGroup.startReplaceGroup(215753545);
                                                            ComposerKt.sourceInformation(startRestartGroup, "183@7449L219");
                                                            DisplayAtomAnnualYeldMaturity(companion, (AdvancedFilterGroup.YeldMaturity) atom, pair4, onRangeChanged, onOpenCta, startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 6) & 896) | ((i10 << 3) & 7168) | ((i5 >> 9) & 57344), 0);
                                                            pair5 = pair4;
                                                            startRestartGroup.endReplaceGroup();
                                                        } else {
                                                            pair5 = pair4;
                                                            if (atom instanceof AdvancedFilterGroup.BondType) {
                                                                startRestartGroup.startReplaceGroup(-1901310482);
                                                                ComposerKt.sourceInformation(startRestartGroup, "191@7713L294");
                                                                DisplayAtomBondType(companion, (AdvancedFilterGroup.BondType) atom, selectedOptions, onOpenCta, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), startRestartGroup, ((i5 >> 3) & 14) | ((i5 >> 9) & 896) | ((i5 >> 12) & 7168), 0);
                                                                startRestartGroup.endReplaceGroup();
                                                            } else if (atom instanceof AdvancedFilterGroup.BondIssuer) {
                                                                startRestartGroup.startReplaceGroup(-1900956028);
                                                                ComposerKt.sourceInformation(startRestartGroup, "200@8066L432");
                                                                Modifier modifier6 = companion;
                                                                i14 = i15;
                                                                z3 = z4;
                                                                DisplayBondIssuerAtom((AdvancedFilterGroup.BondIssuer) atom, modifier6, i14, z3, selectedOptions, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), onSeeAllBondIssuerClick, startRestartGroup, (i5 & 8176) | ((i5 >> 3) & 57344) | ((i10 << 18) & 3670016), 0);
                                                                companion = modifier6;
                                                                startRestartGroup = startRestartGroup;
                                                                startRestartGroup.endReplaceGroup();
                                                            } else {
                                                                i14 = i15;
                                                                z3 = z4;
                                                                if (!(atom instanceof AdvancedFilterGroup.CouponFrequency)) {
                                                                    startRestartGroup.startReplaceGroup(215608821);
                                                                    startRestartGroup.endReplaceGroup();
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                startRestartGroup.startReplaceGroup(-1900463500);
                                                                ComposerKt.sourceInformation(startRestartGroup, "211@8562L448");
                                                                Modifier modifier7 = companion;
                                                                DisplayCouponFrequencyAtom((AdvancedFilterGroup.CouponFrequency) atom, modifier7, i14, z3, selectedOptions, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onSelectionChanged, 2), onSeeAllCouponFrequencyClick, startRestartGroup, (i5 & 8176) | ((i5 >> 3) & 57344) | ((i10 << 15) & 3670016), 0);
                                                                companion = modifier7;
                                                                startRestartGroup = startRestartGroup;
                                                                startRestartGroup.endReplaceGroup();
                                                            }
                                                        }
                                                    }
                                                }
                                                i14 = i15;
                                                z3 = z4;
                                            }
                                        }
                                        pair5 = pair4;
                                        i14 = i15;
                                        z3 = z4;
                                    }
                                }
                                pair5 = pair3;
                                i14 = i15;
                                z3 = z4;
                            }
                            i14 = i15;
                            pair5 = pair6;
                            z3 = z4;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        i11 = i14;
                        z2 = z3;
                        pair2 = pair5;
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda38
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit DisplayAtom$lambda$0;
                                DisplayAtom$lambda$0 = AdvancedFilterAtomsKt.DisplayAtom$lambda$0(AdvancedFilterGroup.this, companion, i11, z2, pair2, selectedOptions, onSelectionChanged, onOpenCta, onSeeAllAssetClassClick, onSeeAllEtfIssuerClick, onSeeAllBondIssuerClick, onSeeAllCouponFrequencyClick, onRangeChanged, i2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                                return DisplayAtom$lambda$0;
                            }
                        });
                        return;
                    }
                    return;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                if ((i2 & 805306368) == 0) {
                }
                if ((i3 & 6) != 0) {
                }
                if ((i3 & 48) == 0) {
                }
                if ((i3 & 384) == 0) {
                }
                i10 = i9;
                if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i10 & 147) != 146, i5 & 1)) {
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i8 = i4 & 16;
            if (i8 != 0) {
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            if ((i2 & 805306368) == 0) {
            }
            if ((i3 & 6) != 0) {
            }
            if ((i3 & 48) == 0) {
            }
            if ((i3 & 384) == 0) {
            }
            i10 = i9;
            if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i10 & 147) != 146, i5 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i6 = i;
        i7 = i4 & 8;
        if (i7 == 0) {
        }
        i8 = i4 & 16;
        if (i8 != 0) {
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        if ((i2 & 805306368) == 0) {
        }
        if ((i3 & 6) != 0) {
        }
        if ((i3 & 48) == 0) {
        }
        if ((i3 & 384) == 0) {
        }
        i10 = i9;
        if (startRestartGroup.shouldExecute((i5 & 306783379) == 306783378 || (i10 & 147) != 146, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: DisplayFilterWithSeeAll-2UXyd7w, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final <T> void m19364DisplayFilterWithSeeAll2UXyd7w(final String str, final List<? extends AdvancedFilter<? extends T>> list, Modifier modifier, int i, boolean z, final Set<String> set, final String str2, boolean z2, final Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> function2, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        Composer composer2;
        final boolean z4;
        final Function0<Unit> function02;
        final Modifier modifier3;
        final int i11;
        final boolean z5;
        ScopeUpdateScope endRestartGroup;
        String smithers;
        Composer startRestartGroup = composer.startRestartGroup(-1454585452);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayFilterWithSeeAll)N(title,filters,modifier,maxItems,clipContent,selectedOptions,seeAllKey:com.moneyfarm.i18n.MfSSmithersKey,hasCta,onSelectionChanged,onSeeAllClick)238@9505L7,240@9539L239,252@9887L989,248@9784L1092:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(list) ? 32 : 16;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 2048 : 1024;
                i7 = i3 & 16;
                if (i7 != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    z3 = z;
                    i4 |= startRestartGroup.changed(z3) ? 16384 : 8192;
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i4 |= startRestartGroup.changedInstance(set) ? 131072 : 65536;
                    }
                    if ((i2 & 1572864) == 0) {
                        i4 |= startRestartGroup.changed(str2) ? 1048576 : 524288;
                    }
                    i8 = i3 & 128;
                    if (i8 == 0) {
                        i4 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        i4 |= startRestartGroup.changed(z2) ? 8388608 : 4194304;
                    }
                    if ((i2 & 100663296) == 0) {
                        i4 |= startRestartGroup.changedInstance(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    i9 = i3 & 512;
                    if (i9 == 0) {
                        i4 |= 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        i10 = i9;
                        i4 |= startRestartGroup.changedInstance(function0) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
                        if (!startRestartGroup.shouldExecute((i4 & 306783379) != 306783378, i4 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z4 = z2;
                            function02 = function0;
                            modifier3 = modifier2;
                            i11 = i6;
                            z5 = z3;
                        } else {
                            Modifier.Companion companion = i12 != 0 ? Modifier.INSTANCE : modifier2;
                            final int i13 = i5 != 0 ? 4 : i6;
                            final boolean z6 = i7 != 0 ? true : z3;
                            boolean z7 = i8 != 0 ? false : z2;
                            final Function0<Unit> function03 = i10 != 0 ? null : function0;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1454585452, i4, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayFilterWithSeeAll (AdvancedFilterAtoms.kt:237)");
                            }
                            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localSmithers);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            final SmithersContext smithersContext = (SmithersContext) consume;
                            int size = set.size();
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1992232637, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                            boolean changed = startRestartGroup.changed(size) | ((57344 & i4) == 16384) | ((i4 & 14) == 4);
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                if (!set.isEmpty() && z6) {
                                    smithers = MfS.INSTANCE.smithers(str, new MfSParam[0]) + " (" + set.size() + ")";
                                } else {
                                    smithers = MfS.INSTANCE.smithers(str, new MfSParam[0]);
                                }
                                rememberedValue = smithers;
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            int i14 = i4;
                            Function2 function22 = new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda49
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit DisplayFilterWithSeeAll_2UXyd7w$lambda$5;
                                    DisplayFilterWithSeeAll_2UXyd7w$lambda$5 = AdvancedFilterAtomsKt.DisplayFilterWithSeeAll_2UXyd7w$lambda$5(list, z6, i13, set, function2, smithersContext, str2, function03, (Composer) obj, ((Integer) obj2).intValue());
                                    return DisplayFilterWithSeeAll_2UXyd7w$lambda$5;
                                }
                            };
                            int i15 = i13;
                            Function0<Unit> function04 = function03;
                            boolean z8 = z6;
                            Modifier modifier4 = companion;
                            boolean z9 = z7;
                            FilterCard(modifier4, (String) rememberedValue, z9, null, ComposableLambdaKt.rememberComposableLambda(-331824709, true, function22, startRestartGroup, 54), startRestartGroup, ((i14 >> 6) & 14) | 24576 | ((i14 >> 15) & 896), 8);
                            composer2 = startRestartGroup;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier4;
                            z4 = z9;
                            z5 = z8;
                            i11 = i15;
                            function02 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda50
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit DisplayFilterWithSeeAll_2UXyd7w$lambda$6;
                                    DisplayFilterWithSeeAll_2UXyd7w$lambda$6 = AdvancedFilterAtomsKt.DisplayFilterWithSeeAll_2UXyd7w$lambda$6(str, list, modifier3, i11, z5, set, str2, z4, function2, function02, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return DisplayFilterWithSeeAll_2UXyd7w$lambda$6;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i10 = i9;
                    if (!startRestartGroup.shouldExecute((i4 & 306783379) != 306783378, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                z3 = z;
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                i8 = i3 & 128;
                if (i8 == 0) {
                }
                if ((i2 & 100663296) == 0) {
                }
                i9 = i3 & 512;
                if (i9 == 0) {
                }
                i10 = i9;
                if (!startRestartGroup.shouldExecute((i4 & 306783379) != 306783378, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i6 = i;
            i7 = i3 & 16;
            if (i7 != 0) {
            }
            z3 = z;
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            i8 = i3 & 128;
            if (i8 == 0) {
            }
            if ((i2 & 100663296) == 0) {
            }
            i9 = i3 & 512;
            if (i9 == 0) {
            }
            i10 = i9;
            if (!startRestartGroup.shouldExecute((i4 & 306783379) != 306783378, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 16;
        if (i7 != 0) {
        }
        z3 = z;
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        i8 = i3 & 128;
        if (i8 == 0) {
        }
        if ((i2 & 100663296) == 0) {
        }
        i9 = i3 & 512;
        if (i9 == 0) {
        }
        i10 = i9;
        if (!startRestartGroup.shouldExecute((i4 & 306783379) != 306783378, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayFilterWithSeeAll_2UXyd7w$lambda$5(List list, boolean z, int i, Set set, Function2 function2, SmithersContext smithersContext, String str, Function0 function0, Composer composer, int i2) {
        Function0 function02;
        ComposerKt.sourceInformation(composer, "C:AdvancedFilterAtoms.kt#yoj6jn");
        if (!composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-331824709, i2, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayFilterWithSeeAll.<anonymous> (AdvancedFilterAtoms.kt:253)");
            }
            if (list.isEmpty()) {
                composer.startReplaceGroup(1615000679);
            } else {
                composer.startReplaceGroup(1624874644);
                ComposerKt.sourceInformation(composer, "254@9956L125,258@10095L175");
                ComposerKt.sourceInformationMarkerStart(composer, -1055963112, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed = composer.changed(z) | composer.changed(i) | composer.changed(list);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = z ? CollectionsKt.take(list, i) : list;
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                FiltersByType((List) rememberedValue, set, function2, composer, 0);
                if (list.size() < i || !z) {
                    composer.startReplaceGroup(1615000679);
                } else {
                    composer.startReplaceGroup(1625264500);
                    ComposerKt.sourceInformation(composer, "265@10347L499");
                    Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 9, null);
                    int m8705getEnde0LSkKk = TextAlign.INSTANCE.m8705getEnde0LSkKk();
                    Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                    String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(str, new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, list.size()));
                    if (function0 == null) {
                        composer.startReplaceGroup(1625688549);
                        ComposerKt.sourceInformation(composer, "272@10773L2");
                        ComposerKt.sourceInformationMarkerStart(composer, -1055937091, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                        Object rememberedValue2 = composer.rememberedValue();
                        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit;
                                    unit = Unit.INSTANCE;
                                    return unit;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        composer.endReplaceGroup();
                        function02 = (Function0) rememberedValue2;
                    } else {
                        composer.startReplaceGroup(-1055937618);
                        composer.endReplaceGroup();
                        function02 = function0;
                    }
                    LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, m8705getEnde0LSkKk, end, null, null, null, function0 != null, function02, composer, 3072, b.p);
                }
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final <T> void DisplaySimpleFilter(final String str, final List<? extends AdvancedFilter<? extends T>> list, Modifier modifier, final Set<String> set, boolean z, final Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> function2, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final Modifier modifier3;
        final boolean z2;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-230708047);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplaySimpleFilter)N(title,filters,modifier,selectedOptions,hasCta,onSelectionChanged,onOpenCta)295@11305L170,290@11180L295:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(list) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(set) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changed(z) ? 16384 : 8192;
                if ((196608 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
                }
                if ((1572864 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(function0) ? 1048576 : 524288;
                }
                if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z2 = z;
                } else {
                    Modifier modifier4 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    boolean z3 = i4 != 0 ? false : z;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-230708047, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplaySimpleFilter (AdvancedFilterAtoms.kt:289)");
                    }
                    int i6 = i3 >> 6;
                    FilterCard(modifier4, str, z3, function0, ComposableLambdaKt.rememberComposableLambda(1487658346, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda73
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DisplaySimpleFilter$lambda$7;
                            DisplaySimpleFilter$lambda$7 = AdvancedFilterAtomsKt.DisplaySimpleFilter$lambda$7(list, set, function2, (Composer) obj, ((Integer) obj2).intValue());
                            return DisplaySimpleFilter$lambda$7;
                        }
                    }, startRestartGroup, 54), startRestartGroup, (i6 & 896) | (i6 & 14) | 24576 | ((i3 << 3) & b.p) | ((i3 >> 9) & 7168), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier4;
                    z2 = z3;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DisplaySimpleFilter$lambda$8;
                            DisplaySimpleFilter$lambda$8 = AdvancedFilterAtomsKt.DisplaySimpleFilter$lambda$8(str, list, modifier3, set, z2, function2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return DisplaySimpleFilter$lambda$8;
                        }
                    });
                    return;
                }
                return;
            }
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplaySimpleFilter$lambda$7(List list, Set set, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C296@11315L154:AdvancedFilterAtoms.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1487658346, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplaySimpleFilter.<anonymous> (AdvancedFilterAtoms.kt:296)");
            }
            FiltersByType(list, set, function2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final <T> void DisplayRangeFilter(final String str, final List<AdvancedFilter.Range<T>> list, Modifier modifier, final Pair<Float, Float> pair, boolean z, final Function1<? super Float, String> function1, final Function1<? super Float, String> function12, final Function2<? super Float, ? super Float, Unit> function2, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        Function2<? super Float, ? super Float, Unit> function22;
        Function0<Unit> function02;
        final Modifier modifier3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-515450324);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayRangeFilter)N(title,filters,modifier,selectedRange,hasCta,leftValueFormatter,rightValueFormatter,onRangeChanged,onOpenCta)321@11984L274,316@11859L399:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(list) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changed(pair) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                z2 = z;
                i3 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                if ((196608 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(function1) ? 131072 : 65536;
                }
                if ((1572864 & i) == 0) {
                    i3 |= startRestartGroup.changedInstance(function12) ? 1048576 : 524288;
                }
                if ((12582912 & i) == 0) {
                    function22 = function2;
                    i3 |= startRestartGroup.changedInstance(function22) ? 8388608 : 4194304;
                } else {
                    function22 = function2;
                }
                if ((100663296 & i) == 0) {
                    function02 = function0;
                    i3 |= startRestartGroup.changedInstance(function02) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                } else {
                    function02 = function0;
                }
                if (!startRestartGroup.shouldExecute((38347923 & i3) != 38347922, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z3 = z2;
                } else {
                    if (i5 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    boolean z4 = i4 != 0 ? false : z2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-515450324, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayRangeFilter (AdvancedFilterAtoms.kt:315)");
                    }
                    final Function2<? super Float, ? super Float, Unit> function23 = function22;
                    int i6 = i3 >> 6;
                    Modifier modifier4 = modifier2;
                    FilterCard(modifier4, str, z4, function02, ComposableLambdaKt.rememberComposableLambda(-1572572059, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DisplayRangeFilter$lambda$9;
                            DisplayRangeFilter$lambda$9 = AdvancedFilterAtomsKt.DisplayRangeFilter$lambda$9(list, pair, function1, function12, function23, (Composer) obj, ((Integer) obj2).intValue());
                            return DisplayRangeFilter$lambda$9;
                        }
                    }, startRestartGroup, 54), startRestartGroup, (i6 & 896) | (i6 & 14) | 24576 | ((i3 << 3) & b.p) | ((i3 >> 15) & 7168), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                    modifier3 = modifier4;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit DisplayRangeFilter$lambda$10;
                            DisplayRangeFilter$lambda$10 = AdvancedFilterAtomsKt.DisplayRangeFilter$lambda$10(str, list, modifier3, pair, z3, function1, function12, function2, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return DisplayRangeFilter$lambda$10;
                        }
                    });
                    return;
                }
                return;
            }
            z2 = z;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            if ((12582912 & i) == 0) {
            }
            if ((100663296 & i) == 0) {
            }
            if (!startRestartGroup.shouldExecute((38347923 & i3) != 38347922, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        if ((i & 3072) == 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        if ((100663296 & i) == 0) {
        }
        if (!startRestartGroup.shouldExecute((38347923 & i3) != 38347922, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayRangeFilter$lambda$9(List list, Pair pair, Function1 function1, Function1 function12, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C322@11994L258:AdvancedFilterAtoms.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1572572059, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayRangeFilter.<anonymous> (AdvancedFilterAtoms.kt:322)");
            }
            FiltersByTypeWithRange(list, pair, function1, function12, function2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DisplayAssetClassAtom(AdvancedFilterGroup.AssetClass assetClass, Modifier modifier, int i, boolean z, final Set<String> set, final Function2<? super AdvancedFilter<? extends BreakdownIdType>, ? super Boolean, Unit> function2, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        AdvancedFilterGroup.AssetClass assetClass2;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function02;
        Composer composer2;
        final boolean z2;
        final int i9;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        boolean z3;
        Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(-114943230);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAssetClassAtom)N(atom,modifier,maxItems,clipContent,selectedOptions,onSelectionChanged,onSeeAllAssetClassClick)344@12698L452:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i2 & 6) == 0) {
            assetClass2 = assetClass;
            i4 = (startRestartGroup.changed(assetClass2) ? 4 : 2) | i2;
        } else {
            assetClass2 = assetClass;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 256 : 128;
                i7 = i3 & 8;
                if (i7 != 0) {
                    i4 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    i4 |= startRestartGroup.changed(z) ? 2048 : 1024;
                    if ((i2 & 24576) == 0) {
                        i4 |= startRestartGroup.changedInstance(set) ? 16384 : 8192;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                    } else if ((1572864 & i2) == 0) {
                        function02 = function0;
                        i4 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
                        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z2 = z;
                            i9 = i6;
                            function03 = function02;
                        } else {
                            Modifier modifier3 = i10 != 0 ? Modifier.INSTANCE : modifier2;
                            int i11 = i5 != 0 ? 4 : i6;
                            boolean z4 = i7 != 0 ? true : z;
                            if (i8 != 0) {
                                function04 = null;
                                z3 = true;
                            } else {
                                z3 = true;
                                function04 = function02;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-114943230, i4, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAssetClassAtom (AdvancedFilterAtoms.kt:343)");
                            }
                            int i12 = i4 << 9;
                            composer2 = startRestartGroup;
                            m19364DisplayFilterWithSeeAll2UXyd7w(assetClass2.getTitle(), assetClass2.getFilters(), modifier3, i11, z4, set, MfSSmithersKey.INSTANCE.m13553getDiscoverExecutionOnlySearchFilterAssetClassSeeAllJxLJQgU(), assetClass2.getInfoMessage() != null ? z3 : false, function2, function04, composer2, ((i4 << 3) & 524160) | (234881024 & i12) | (i12 & 1879048192), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier3;
                            i9 = i11;
                            z2 = z4;
                            function03 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            final AdvancedFilterGroup.AssetClass assetClass3 = assetClass2;
                            final Modifier modifier4 = modifier2;
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda40
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit DisplayAssetClassAtom$lambda$11;
                                    DisplayAssetClassAtom$lambda$11 = AdvancedFilterAtomsKt.DisplayAssetClassAtom$lambda$11(AdvancedFilterGroup.AssetClass.this, modifier4, i9, z2, set, function2, function03, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return DisplayAssetClassAtom$lambda$11;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function02 = function0;
                    if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                if ((i2 & 24576) == 0) {
                }
                if ((196608 & i2) == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                function02 = function0;
                if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i6 = i;
            i7 = i3 & 8;
            if (i7 != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            if ((196608 & i2) == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 8;
        if (i7 != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DisplayIssuer(AdvancedFilterGroup.Issuer issuer, Modifier modifier, int i, boolean z, final Set<String> set, final Function2<? super AdvancedFilter<? extends AdvancedFilterGroup.Issuer.EtfIssuer>, ? super Boolean, Unit> function2, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        AdvancedFilterGroup.Issuer issuer2;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function02;
        Composer composer2;
        final boolean z2;
        final int i9;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        boolean z3;
        Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(-1538902157);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayIssuer)N(atom,modifier,maxItems,clipContent,selectedOptions,onSelectionChanged,onSeeAllEtfIssuerClick)368@13523L447:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i2 & 6) == 0) {
            issuer2 = issuer;
            i4 = (startRestartGroup.changed(issuer2) ? 4 : 2) | i2;
        } else {
            issuer2 = issuer;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 256 : 128;
                i7 = i3 & 8;
                if (i7 != 0) {
                    i4 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    i4 |= startRestartGroup.changed(z) ? 2048 : 1024;
                    if ((i2 & 24576) == 0) {
                        i4 |= startRestartGroup.changedInstance(set) ? 16384 : 8192;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                    } else if ((1572864 & i2) == 0) {
                        function02 = function0;
                        i4 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
                        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z2 = z;
                            i9 = i6;
                            function03 = function02;
                        } else {
                            Modifier modifier3 = i10 != 0 ? Modifier.INSTANCE : modifier2;
                            int i11 = i5 != 0 ? 4 : i6;
                            boolean z4 = i7 != 0 ? true : z;
                            if (i8 != 0) {
                                function04 = null;
                                z3 = true;
                            } else {
                                z3 = true;
                                function04 = function02;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1538902157, i4, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayIssuer (AdvancedFilterAtoms.kt:367)");
                            }
                            int i12 = i4 << 9;
                            composer2 = startRestartGroup;
                            m19364DisplayFilterWithSeeAll2UXyd7w(issuer2.getTitle(), issuer2.getFilters(), modifier3, i11, z4, set, MfSSmithersKey.INSTANCE.m13572getDiscoverExecutionOnlySearchFilterIssuerSeeAllJxLJQgU(), issuer2.getInfoMessage() != null ? z3 : false, function2, function04, composer2, ((i4 << 3) & 524160) | (234881024 & i12) | (i12 & 1879048192), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier3;
                            i9 = i11;
                            z2 = z4;
                            function03 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            final AdvancedFilterGroup.Issuer issuer3 = issuer2;
                            final Modifier modifier4 = modifier2;
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit DisplayIssuer$lambda$12;
                                    DisplayIssuer$lambda$12 = AdvancedFilterAtomsKt.DisplayIssuer$lambda$12(AdvancedFilterGroup.Issuer.this, modifier4, i9, z2, set, function2, function03, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return DisplayIssuer$lambda$12;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function02 = function0;
                    if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                if ((i2 & 24576) == 0) {
                }
                if ((196608 & i2) == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                function02 = function0;
                if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i6 = i;
            i7 = i3 & 8;
            if (i7 != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            if ((196608 & i2) == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 8;
        if (i7 != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DisplayMarketCapAtom(AdvancedFilterGroup.MarketCap marketCap, Modifier modifier, final Set<String> set, final Function0<Unit> function0, final Function2<? super AdvancedFilter<? extends AdvancedFilterGroup.MarketCap.Type>, ? super Boolean, Unit> function2, Composer composer, final int i, final int i2) {
        final AdvancedFilterGroup.MarketCap marketCap2;
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        boolean z;
        Modifier modifier4;
        Composer startRestartGroup = composer.startRestartGroup(-1052076033);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayMarketCapAtom)N(atom,modifier,selectedOptions,onOpenCta,onSelectionChanged)390@14281L280:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i & 6) == 0) {
            marketCap2 = marketCap;
            i3 = (startRestartGroup.changed(marketCap2) ? 4 : 2) | i;
        } else {
            marketCap2 = marketCap;
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(set) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
            }
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i4 != 0) {
                    modifier4 = Modifier.INSTANCE;
                    z = true;
                } else {
                    z = true;
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1052076033, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayMarketCapAtom (AdvancedFilterAtoms.kt:389)");
                }
                DisplaySimpleFilter(marketCap2.getTitle(), marketCap2.getFilters(), modifier4, set, marketCap2.getInfoMessage() != null ? z : false, function2, function0, startRestartGroup, ((i3 << 3) & 466816) | ((i3 << 9) & 3670016), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda65
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit DisplayMarketCapAtom$lambda$13;
                        DisplayMarketCapAtom$lambda$13 = AdvancedFilterAtomsKt.DisplayMarketCapAtom$lambda$13(AdvancedFilterGroup.MarketCap.this, modifier3, set, function0, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return DisplayMarketCapAtom$lambda$13;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void DisplayAtomDividendYeld(Modifier modifier, final AdvancedFilterGroup.DividendYeld atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(-1648947927);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomDividendYeld)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)415@15033L14,416@15079L15,409@14813L359:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1648947927, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomDividendYeld (AdvancedFilterAtoms.kt:408)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 203989367, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomDividendYeld$lambda$15$lambda$14;
                        DisplayAtomDividendYeld$lambda$15$lambda$14 = AdvancedFilterAtomsKt.DisplayAtomDividendYeld$lambda$15$lambda$14(((Float) obj).floatValue());
                        return DisplayAtomDividendYeld$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 203990840, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomDividendYeld$lambda$17$lambda$16;
                        DisplayAtomDividendYeld$lambda$17$lambda$16 = AdvancedFilterAtomsKt.DisplayAtomDividendYeld$lambda$17$lambda$16(((Float) obj).floatValue());
                        return DisplayAtomDividendYeld$lambda$17$lambda$16;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomDividendYeld$lambda$18;
                    DisplayAtomDividendYeld$lambda$18 = AdvancedFilterAtomsKt.DisplayAtomDividendYeld$lambda$18(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomDividendYeld$lambda$18;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomDividendYeld$lambda$15$lambda$14(float f) {
        return f + "%";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomDividendYeld$lambda$17$lambda$16(float f) {
        return f + "%+";
    }

    public static final void DisplayAtomPeRatio(Modifier modifier, final AdvancedFilterGroup.PeRatio atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(-1611916535);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomPeRatio)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)430@15612L13,431@15657L13,424@15392L356:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1611916535, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomPeRatio (AdvancedFilterAtoms.kt:423)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1431417686, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String valueOf;
                        valueOf = String.valueOf(((Float) obj).floatValue());
                        return valueOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1431419126, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String valueOf;
                        valueOf = String.valueOf(((Float) obj).floatValue());
                        return valueOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomPeRatio$lambda$23;
                    DisplayAtomPeRatio$lambda$23 = AdvancedFilterAtomsKt.DisplayAtomPeRatio$lambda$23(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomPeRatio$lambda$23;
                }
            });
        }
    }

    public static final void DisplayAtomBeta(Modifier modifier, final AdvancedFilterGroup.Beta atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(708304931);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomBeta)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)445@16182L13,446@16227L13,439@15962L356:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(708304931, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomBeta (AdvancedFilterAtoms.kt:438)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2076219696, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String valueOf;
                        valueOf = String.valueOf(((Float) obj).floatValue());
                        return valueOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2076221136, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String valueOf;
                        valueOf = String.valueOf(((Float) obj).floatValue());
                        return valueOf;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomBeta$lambda$28;
                    DisplayAtomBeta$lambda$28 = AdvancedFilterAtomsKt.DisplayAtomBeta$lambda$28(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomBeta$lambda$28;
                }
            });
        }
    }

    public static final void DisplayAtomEtfTypes(Modifier modifier, final AdvancedFilterGroup.EtfTypes atom, final Set<String> selectedOptions, final Function0<Unit> onOpenCta, final Function2<? super AdvancedFilter<? extends DetailedInstrumentEntity.EtpType>, ? super Boolean, Unit> onSelectionChanged, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Composer startRestartGroup = composer.startRestartGroup(-901574421);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomEtfTypes)N(modifier,atom,selectedOptions,onOpenCta,onSelectionChanged)460@16617L280:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(selectedOptions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectionChanged) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-901574421, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomEtfTypes (AdvancedFilterAtoms.kt:459)");
            }
            int i5 = i3 << 3;
            int i6 = ((i3 << 6) & 896) | (i5 & 7168) | (i5 & 458752) | ((i3 << 9) & 3670016);
            Modifier modifier3 = modifier;
            DisplaySimpleFilter(atom.getTitle(), atom.getFilters(), modifier3, selectedOptions, atom.getInfoMessage() != null, onSelectionChanged, onOpenCta, startRestartGroup, i6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomEtfTypes$lambda$29;
                    DisplayAtomEtfTypes$lambda$29 = AdvancedFilterAtomsKt.DisplayAtomEtfTypes$lambda$29(Modifier.this, atom, selectedOptions, onOpenCta, onSelectionChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomEtfTypes$lambda$29;
                }
            });
        }
    }

    public static final void DisplayAtomFees(Modifier modifier, final AdvancedFilterGroup.Fees atom, final Set<String> selectedOptions, final Function0<Unit> onOpenCta, final Function2<? super AdvancedFilter<? extends PortfolioApplicationEntity.OrderType>, ? super Boolean, Unit> onSelectionChanged, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Composer startRestartGroup = composer.startRestartGroup(1178810325);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomFees)N(modifier,atom,selectedOptions,onOpenCta,onSelectionChanged)479@17192L280:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(selectedOptions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectionChanged) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1178810325, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomFees (AdvancedFilterAtoms.kt:478)");
            }
            int i5 = i3 << 3;
            int i6 = ((i3 << 6) & 896) | (i5 & 7168) | (i5 & 458752) | ((i3 << 9) & 3670016);
            Modifier modifier3 = modifier;
            DisplaySimpleFilter(atom.getTitle(), atom.getFilters(), modifier3, selectedOptions, atom.getInfoMessage() != null, onSelectionChanged, onOpenCta, startRestartGroup, i6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomFees$lambda$30;
                    DisplayAtomFees$lambda$30 = AdvancedFilterAtomsKt.DisplayAtomFees$lambda$30(Modifier.this, atom, selectedOptions, onOpenCta, onSelectionChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomFees$lambda$30;
                }
            });
        }
    }

    private static final void BreakdownFilterDisplayAtom(Modifier modifier, final String str, final boolean z, final List<? extends AdvancedFilter<? extends BreakdownIdType>> list, final Set<String> set, final Function2<? super AdvancedFilter<? extends BreakdownIdType>, ? super Boolean, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Composer startRestartGroup = composer.startRestartGroup(1384254181);
        ComposerKt.sourceInformation(startRestartGroup, "C(BreakdownFilterDisplayAtom)N(modifier,title,hasCta,filters,selectedOptions,onSelectionChanged)503@17884L2671,499@17790L2765:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(set) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1384254181, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.BreakdownFilterDisplayAtom (AdvancedFilterAtoms.kt:498)");
            }
            FilterCard(modifier4, str, z, null, ComposableLambdaKt.rememberComposableLambda(1675967692, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BreakdownFilterDisplayAtom$lambda$34;
                    BreakdownFilterDisplayAtom$lambda$34 = AdvancedFilterAtomsKt.BreakdownFilterDisplayAtom$lambda$34(list, set, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return BreakdownFilterDisplayAtom$lambda$34;
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 & 14) | 24576 | (i3 & b.p) | (i3 & 896), 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BreakdownFilterDisplayAtom$lambda$35;
                    BreakdownFilterDisplayAtom$lambda$35 = AdvancedFilterAtomsKt.BreakdownFilterDisplayAtom$lambda$35(Modifier.this, str, z, list, set, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return BreakdownFilterDisplayAtom$lambda$35;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownFilterDisplayAtom$lambda$34(List list, Set set, Function2 function2, Composer composer, int i) {
        HugeIcons icon;
        ComposerKt.sourceInformation(composer, "C504@17910L91,505@18022L2264,549@20296L253:AdvancedFilterAtoms.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1675967692, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.BreakdownFilterDisplayAtom.<anonymous> (AdvancedFilterAtoms.kt:504)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -7783065, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changed = composer.changed(list);
            ArrayList rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof AdvancedFilter.MultiChip) {
                        arrayList.add(obj);
                    }
                }
                rememberedValue = arrayList;
                composer.updateRememberedValue(rememberedValue);
            }
            List list2 = (List) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -7777308, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changed2 = composer.changed(list2);
            ArrayList rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    switch (WhenMappings.$EnumSwitchMapping$0[((BreakdownIdType) ((AdvancedFilter.MultiChip) it.next()).getItem()).ordinal()]) {
                        case 1:
                            icon = HugeIcons.INSTANCE.getIcon("car-03");
                            break;
                        case 2:
                            icon = HugeIcons.INSTANCE.getIcon("leaf-03");
                            break;
                        case 3:
                            icon = HugeIcons.INSTANCE.getIcon("pound-square");
                            break;
                        case 4:
                            icon = HugeIcons.INSTANCE.getIcon("shopping-cart-01");
                            break;
                        case 5:
                            icon = HugeIcons.INSTANCE.getIcon("factory");
                            break;
                        case 6:
                            icon = HugeIcons.INSTANCE.getIcon("delivery-box-01");
                            break;
                        case 7:
                            icon = HugeIcons.INSTANCE.getIcon("finger-access");
                            break;
                        case 8:
                            icon = HugeIcons.INSTANCE.getIcon("bubble-chat");
                            break;
                        case 9:
                            icon = HugeIcons.INSTANCE.getIcon("energy");
                            break;
                        case 10:
                            icon = HugeIcons.INSTANCE.getIcon("bank");
                            break;
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            icon = null;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (icon != null) {
                        arrayList2.add(icon);
                    }
                }
                rememberedValue2 = arrayList2;
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MultiChipAtom(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), (List) rememberedValue2, list2, set, function2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void DisplayAtomTer(Modifier modifier, final AdvancedFilterGroup.Ter atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(1219436649);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomTer)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)567@20987L14,568@21033L15,561@20767L359:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1219436649, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomTer (AdvancedFilterAtoms.kt:560)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -647438409, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomTer$lambda$37$lambda$36;
                        DisplayAtomTer$lambda$37$lambda$36 = AdvancedFilterAtomsKt.DisplayAtomTer$lambda$37$lambda$36(((Float) obj).floatValue());
                        return DisplayAtomTer$lambda$37$lambda$36;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -647436936, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomTer$lambda$39$lambda$38;
                        DisplayAtomTer$lambda$39$lambda$38 = AdvancedFilterAtomsKt.DisplayAtomTer$lambda$39$lambda$38(((Float) obj).floatValue());
                        return DisplayAtomTer$lambda$39$lambda$38;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomTer$lambda$40;
                    DisplayAtomTer$lambda$40 = AdvancedFilterAtomsKt.DisplayAtomTer$lambda$40(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomTer$lambda$40;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomTer$lambda$37$lambda$36(float f) {
        return f + "%";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomTer$lambda$39$lambda$38(float f) {
        return f + "%+";
    }

    public static final void DisplayAtomAnnualInterest(Modifier modifier, final AdvancedFilterGroup.AnnualInterest atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(1934399701);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomAnnualInterest)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)588@21602L14,589@21648L15,582@21382L359:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1934399701, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomAnnualInterest (AdvancedFilterAtoms.kt:581)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -762711389, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomAnnualInterest$lambda$42$lambda$41;
                        DisplayAtomAnnualInterest$lambda$42$lambda$41 = AdvancedFilterAtomsKt.DisplayAtomAnnualInterest$lambda$42$lambda$41(((Float) obj).floatValue());
                        return DisplayAtomAnnualInterest$lambda$42$lambda$41;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -762709916, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomAnnualInterest$lambda$44$lambda$43;
                        DisplayAtomAnnualInterest$lambda$44$lambda$43 = AdvancedFilterAtomsKt.DisplayAtomAnnualInterest$lambda$44$lambda$43(((Float) obj).floatValue());
                        return DisplayAtomAnnualInterest$lambda$44$lambda$43;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomAnnualInterest$lambda$45;
                    DisplayAtomAnnualInterest$lambda$45 = AdvancedFilterAtomsKt.DisplayAtomAnnualInterest$lambda$45(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomAnnualInterest$lambda$45;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomAnnualInterest$lambda$42$lambda$41(float f) {
        return f + "%";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomAnnualInterest$lambda$44$lambda$43(float f) {
        return f + "%+";
    }

    public static final void DisplayAtomAnnualYeldMaturity(Modifier modifier, final AdvancedFilterGroup.YeldMaturity atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(52491372);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomAnnualYeldMaturity)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)609@22219L14,610@22265L15,603@21999L359:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(52491372, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomAnnualYeldMaturity (AdvancedFilterAtoms.kt:602)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1095383878, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomAnnualYeldMaturity$lambda$47$lambda$46;
                        DisplayAtomAnnualYeldMaturity$lambda$47$lambda$46 = AdvancedFilterAtomsKt.DisplayAtomAnnualYeldMaturity$lambda$47$lambda$46(((Float) obj).floatValue());
                        return DisplayAtomAnnualYeldMaturity$lambda$47$lambda$46;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1095382405, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomAnnualYeldMaturity$lambda$49$lambda$48;
                        DisplayAtomAnnualYeldMaturity$lambda$49$lambda$48 = AdvancedFilterAtomsKt.DisplayAtomAnnualYeldMaturity$lambda$49$lambda$48(((Float) obj).floatValue());
                        return DisplayAtomAnnualYeldMaturity$lambda$49$lambda$48;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomAnnualYeldMaturity$lambda$50;
                    DisplayAtomAnnualYeldMaturity$lambda$50 = AdvancedFilterAtomsKt.DisplayAtomAnnualYeldMaturity$lambda$50(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomAnnualYeldMaturity$lambda$50;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomAnnualYeldMaturity$lambda$47$lambda$46(float f) {
        return f + "%";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomAnnualYeldMaturity$lambda$49$lambda$48(float f) {
        return f + "%+";
    }

    public static final void DisplayAtomCouponType(Modifier modifier, final AdvancedFilterGroup.CouponType atom, final Set<String> selectedOptions, final Function0<Unit> onOpenCta, final Function2<? super AdvancedFilter<? extends DetailedInstrumentEntity.InterestType>, ? super Boolean, Unit> onSelectionChanged, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Composer startRestartGroup = composer.startRestartGroup(336179183);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomCouponType)N(modifier,atom,selectedOptions,onOpenCta,onSelectionChanged)624@22666L280:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(selectedOptions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectionChanged) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(336179183, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomCouponType (AdvancedFilterAtoms.kt:623)");
            }
            int i5 = i3 << 3;
            int i6 = ((i3 << 6) & 896) | (i5 & 7168) | (i5 & 458752) | ((i3 << 9) & 3670016);
            Modifier modifier3 = modifier;
            DisplaySimpleFilter(atom.getTitle(), atom.getFilters(), modifier3, selectedOptions, atom.getInfoMessage() != null, onSelectionChanged, onOpenCta, startRestartGroup, i6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomCouponType$lambda$51;
                    DisplayAtomCouponType$lambda$51 = AdvancedFilterAtomsKt.DisplayAtomCouponType$lambda$51(Modifier.this, atom, selectedOptions, onOpenCta, onSelectionChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomCouponType$lambda$51;
                }
            });
        }
    }

    public static final void DisplayAtomAnnualBondMaturity(Modifier modifier, final AdvancedFilterGroup.BondMaturity atom, final Pair<Float, Float> pair, final Function2<? super Float, ? super Float, Unit> onRangeChanged, final Function0<Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(-1037152342);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomAnnualBondMaturity)N(modifier,atom,selectedRange,onRangeChanged,onOpenCta)649@23424L28,650@23484L28,643@23204L386:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1037152342, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomAnnualBondMaturity (AdvancedFilterAtoms.kt:642)");
            }
            String title = atom.getTitle();
            int i5 = i3;
            List<AdvancedFilter.Range<None>> filters = atom.getFilters();
            boolean z = atom.getInfoMessage() != null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -270972794, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomAnnualBondMaturity$lambda$53$lambda$52;
                        DisplayAtomAnnualBondMaturity$lambda$53$lambda$52 = AdvancedFilterAtomsKt.DisplayAtomAnnualBondMaturity$lambda$53$lambda$52(((Float) obj).floatValue());
                        return DisplayAtomAnnualBondMaturity$lambda$53$lambda$52;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function1 function1 = (Function1) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -270970874, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String DisplayAtomAnnualBondMaturity$lambda$55$lambda$54;
                        DisplayAtomAnnualBondMaturity$lambda$55$lambda$54 = AdvancedFilterAtomsKt.DisplayAtomAnnualBondMaturity$lambda$55$lambda$54(((Float) obj).floatValue());
                        return DisplayAtomAnnualBondMaturity$lambda$55$lambda$54;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function1 function12 = (Function1) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i6 = ((i5 << 6) & 896) | 1769472 | ((i5 << 3) & 7168);
            int i7 = i5 << 12;
            DisplayRangeFilter(title, filters, modifier3, pair, z, function1, function12, onRangeChanged, onOpenCta, startRestartGroup, i6 | (29360128 & i7) | (i7 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomAnnualBondMaturity$lambda$56;
                    DisplayAtomAnnualBondMaturity$lambda$56 = AdvancedFilterAtomsKt.DisplayAtomAnnualBondMaturity$lambda$56(Modifier.this, atom, pair, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomAnnualBondMaturity$lambda$56;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomAnnualBondMaturity$lambda$53$lambda$52(float f) {
        return String.valueOf(MathKt.roundToInt(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DisplayAtomAnnualBondMaturity$lambda$55$lambda$54(float f) {
        return String.valueOf(MathKt.roundToInt(f));
    }

    public static final void DisplayAtomBondType(Modifier modifier, final AdvancedFilterGroup.BondType atom, final Set<String> selectedOptions, final Function0<Unit> onOpenCta, final Function2<? super AdvancedFilter<? extends AdvancedFilterGroup.BondType.Type>, ? super Boolean, Unit> onSelectionChanged, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(atom, "atom");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Composer startRestartGroup = composer.startRestartGroup(510188533);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayAtomBondType)N(modifier,atom,selectedOptions,onOpenCta,onSelectionChanged)664@23890L280:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(atom) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(selectedOptions) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onOpenCta) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSelectionChanged) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(510188533, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayAtomBondType (AdvancedFilterAtoms.kt:663)");
            }
            int i5 = i3 << 3;
            int i6 = ((i3 << 6) & 896) | (i5 & 7168) | (i5 & 458752) | ((i3 << 9) & 3670016);
            Modifier modifier3 = modifier;
            DisplaySimpleFilter(atom.getTitle(), atom.getFilters(), modifier3, selectedOptions, atom.getInfoMessage() != null, onSelectionChanged, onOpenCta, startRestartGroup, i6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisplayAtomBondType$lambda$57;
                    DisplayAtomBondType$lambda$57 = AdvancedFilterAtomsKt.DisplayAtomBondType$lambda$57(Modifier.this, atom, selectedOptions, onOpenCta, onSelectionChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return DisplayAtomBondType$lambda$57;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DisplayCouponFrequencyAtom(AdvancedFilterGroup.CouponFrequency couponFrequency, Modifier modifier, int i, boolean z, final Set<String> set, final Function2<? super AdvancedFilter<? extends DetailedInstrumentEntity.DateFrequency>, ? super Boolean, Unit> function2, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        AdvancedFilterGroup.CouponFrequency couponFrequency2;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function02;
        Composer composer2;
        final boolean z2;
        final int i9;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        boolean z3;
        Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(-1838696288);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayCouponFrequencyAtom)N(atom,modifier,maxItems,clipContent,selectedOptions,onSelectionChanged,onSeeAllCouponFrequencyClick)685@24600L462:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i2 & 6) == 0) {
            couponFrequency2 = couponFrequency;
            i4 = (startRestartGroup.changed(couponFrequency2) ? 4 : 2) | i2;
        } else {
            couponFrequency2 = couponFrequency;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 256 : 128;
                i7 = i3 & 8;
                if (i7 != 0) {
                    i4 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    i4 |= startRestartGroup.changed(z) ? 2048 : 1024;
                    if ((i2 & 24576) == 0) {
                        i4 |= startRestartGroup.changedInstance(set) ? 16384 : 8192;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                    } else if ((1572864 & i2) == 0) {
                        function02 = function0;
                        i4 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
                        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z2 = z;
                            i9 = i6;
                            function03 = function02;
                        } else {
                            Modifier modifier3 = i10 != 0 ? Modifier.INSTANCE : modifier2;
                            int i11 = i5 != 0 ? 4 : i6;
                            boolean z4 = i7 != 0 ? true : z;
                            if (i8 != 0) {
                                function04 = null;
                                z3 = true;
                            } else {
                                z3 = true;
                                function04 = function02;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1838696288, i4, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayCouponFrequencyAtom (AdvancedFilterAtoms.kt:684)");
                            }
                            int i12 = i4 << 9;
                            composer2 = startRestartGroup;
                            m19364DisplayFilterWithSeeAll2UXyd7w(couponFrequency2.getTitle(), couponFrequency2.getFilters(), modifier3, i11, z4, set, MfSSmithersKey.INSTANCE.m13559xab47cb45(), couponFrequency2.getInfoMessage() != null ? z3 : false, function2, function04, composer2, ((i4 << 3) & 524160) | (234881024 & i12) | (i12 & 1879048192), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier3;
                            i9 = i11;
                            z2 = z4;
                            function03 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            final AdvancedFilterGroup.CouponFrequency couponFrequency3 = couponFrequency2;
                            final Modifier modifier4 = modifier2;
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit DisplayCouponFrequencyAtom$lambda$58;
                                    DisplayCouponFrequencyAtom$lambda$58 = AdvancedFilterAtomsKt.DisplayCouponFrequencyAtom$lambda$58(AdvancedFilterGroup.CouponFrequency.this, modifier4, i9, z2, set, function2, function03, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return DisplayCouponFrequencyAtom$lambda$58;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function02 = function0;
                    if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                if ((i2 & 24576) == 0) {
                }
                if ((196608 & i2) == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                function02 = function0;
                if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i6 = i;
            i7 = i3 & 8;
            if (i7 != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            if ((196608 & i2) == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 8;
        if (i7 != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void DisplayBondIssuerAtom(AdvancedFilterGroup.BondIssuer bondIssuer, Modifier modifier, int i, boolean z, final Set<String> set, final Function2<? super AdvancedFilter<? extends AdvancedFilterGroup.BondIssuer.Issuer>, ? super Boolean, Unit> function2, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        AdvancedFilterGroup.BondIssuer bondIssuer2;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        int i8;
        Function0<Unit> function02;
        Composer composer2;
        final boolean z2;
        final int i9;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        boolean z3;
        Function0<Unit> function04;
        Composer startRestartGroup = composer.startRestartGroup(1437275266);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisplayBondIssuerAtom)N(atom,modifier,maxItems,clipContent,selectedOptions,onSelectionChanged,onSeeAllBondIssuerClick)709@25476L448:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i2 & 6) == 0) {
            bondIssuer2 = bondIssuer;
            i4 = (startRestartGroup.changed(bondIssuer2) ? 4 : 2) | i2;
        } else {
            bondIssuer2 = bondIssuer;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 256 : 128;
                i7 = i3 & 8;
                if (i7 != 0) {
                    i4 |= 3072;
                } else if ((i2 & 3072) == 0) {
                    i4 |= startRestartGroup.changed(z) ? 2048 : 1024;
                    if ((i2 & 24576) == 0) {
                        i4 |= startRestartGroup.changedInstance(set) ? 16384 : 8192;
                    }
                    if ((196608 & i2) == 0) {
                        i4 |= startRestartGroup.changedInstance(function2) ? 131072 : 65536;
                    }
                    i8 = i3 & 64;
                    if (i8 == 0) {
                        i4 |= 1572864;
                    } else if ((1572864 & i2) == 0) {
                        function02 = function0;
                        i4 |= startRestartGroup.changedInstance(function02) ? 1048576 : 524288;
                        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                            composer2 = startRestartGroup;
                            composer2.skipToGroupEnd();
                            z2 = z;
                            i9 = i6;
                            function03 = function02;
                        } else {
                            Modifier modifier3 = i10 != 0 ? Modifier.INSTANCE : modifier2;
                            int i11 = i5 != 0 ? 4 : i6;
                            boolean z4 = i7 != 0 ? true : z;
                            if (i8 != 0) {
                                function04 = null;
                                z3 = true;
                            } else {
                                z3 = true;
                                function04 = function02;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1437275266, i4, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.DisplayBondIssuerAtom (AdvancedFilterAtoms.kt:708)");
                            }
                            int i12 = i4 << 9;
                            composer2 = startRestartGroup;
                            m19364DisplayFilterWithSeeAll2UXyd7w(bondIssuer2.getTitle(), bondIssuer2.getFilters(), modifier3, i11, z4, set, MfSSmithersKey.INSTANCE.m13572getDiscoverExecutionOnlySearchFilterIssuerSeeAllJxLJQgU(), bondIssuer2.getInfoMessage() != null ? z3 : false, function2, function04, composer2, ((i4 << 3) & 524160) | (234881024 & i12) | (i12 & 1879048192), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier3;
                            i9 = i11;
                            z2 = z4;
                            function03 = function04;
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                            final AdvancedFilterGroup.BondIssuer bondIssuer3 = bondIssuer2;
                            final Modifier modifier4 = modifier2;
                            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda25
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    Unit DisplayBondIssuerAtom$lambda$59;
                                    DisplayBondIssuerAtom$lambda$59 = AdvancedFilterAtomsKt.DisplayBondIssuerAtom$lambda$59(AdvancedFilterGroup.BondIssuer.this, modifier4, i9, z2, set, function2, function03, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    return DisplayBondIssuerAtom$lambda$59;
                                }
                            });
                            return;
                        }
                        return;
                    }
                    function02 = function0;
                    if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                if ((i2 & 24576) == 0) {
                }
                if ((196608 & i2) == 0) {
                }
                i8 = i3 & 64;
                if (i8 == 0) {
                }
                function02 = function0;
                if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i6 = i;
            i7 = i3 & 8;
            if (i7 != 0) {
            }
            if ((i2 & 24576) == 0) {
            }
            if ((196608 & i2) == 0) {
            }
            i8 = i3 & 64;
            if (i8 == 0) {
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 8;
        if (i7 != 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((196608 & i2) == 0) {
        }
        i8 = i3 & 64;
        if (i8 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final <T> void FiltersByType(final List<? extends AdvancedFilter<? extends T>> filters, Set<String> set, Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> function2, Composer composer, final int i) {
        final Set<String> selectedOptions = set;
        final Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> onSelectionChanged = function2;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Composer startRestartGroup = composer.startRestartGroup(-1108224987);
        ComposerKt.sourceInformation(startRestartGroup, "C(FiltersByType)N(filters,selectedOptions,onSelectionChanged)727@26173L76,728@26266L72,729@26360L77:AdvancedFilterAtoms.kt#yoj6jn");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changedInstance(filters) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(selectedOptions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onSelectionChanged) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1108224987, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FiltersByType (AdvancedFilterAtoms.kt:726)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 147683569, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changed = startRestartGroup.changed(filters);
            ArrayList rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (T t : filters) {
                    if (t instanceof AdvancedFilter.CheckBox) {
                        arrayList.add(t);
                    }
                }
                rememberedValue = arrayList;
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            List list = (List) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 147686541, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(filters);
            ArrayList rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (T t2 : filters) {
                    if (t2 instanceof AdvancedFilter.Chip) {
                        arrayList2.add(t2);
                    }
                }
                rememberedValue2 = arrayList2;
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            List list2 = (List) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 147689554, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(filters);
            ArrayList rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (T t3 : filters) {
                    if (t3 instanceof AdvancedFilter.MultiChip) {
                        arrayList3.add(t3);
                    }
                }
                rememberedValue3 = arrayList3;
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            List list3 = (List) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (list.isEmpty()) {
                startRestartGroup.startReplaceGroup(257256381);
            } else {
                startRestartGroup.startReplaceGroup(283525099);
                ComposerKt.sourceInformation(startRestartGroup, "732@26482L226");
                CheckBoxAtom(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), list, selectedOptions, onSelectionChanged, startRestartGroup, (i3 << 3) & 8064, 0);
            }
            startRestartGroup.endReplaceGroup();
            if (list2.isEmpty()) {
                startRestartGroup.startReplaceGroup(257256381);
            } else {
                startRestartGroup.startReplaceGroup(283792412);
                ComposerKt.sourceInformation(startRestartGroup, "741@26754L145");
                ChipAtom(list2, selectedOptions, onSelectionChanged, startRestartGroup, i3 & PointerIconCompat.TYPE_TEXT);
            }
            startRestartGroup.endReplaceGroup();
            if (list3.isEmpty()) {
                startRestartGroup.startReplaceGroup(257256381);
            } else {
                startRestartGroup.startReplaceGroup(283989386);
                ComposerKt.sourceInformation(startRestartGroup, "749@26950L227");
                MultiChipAtom(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), null, list3, selectedOptions, onSelectionChanged, startRestartGroup, (i3 << 6) & 64512, 2);
                selectedOptions = selectedOptions;
                onSelectionChanged = onSelectionChanged;
                startRestartGroup = startRestartGroup;
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FiltersByType$lambda$63;
                    FiltersByType$lambda$63 = AdvancedFilterAtomsKt.FiltersByType$lambda$63(filters, selectedOptions, onSelectionChanged, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FiltersByType$lambda$63;
                }
            });
        }
    }

    private static final <T> void FiltersByTypeWithRange(final List<AdvancedFilter.Range<T>> list, final Pair<Float, Float> pair, final Function1<? super Float, String> function1, final Function1<? super Float, String> function12, final Function2<? super Float, ? super Float, Unit> function2, Composer composer, final int i) {
        int i2;
        Function1<? super Float, String> function13;
        Composer startRestartGroup = composer.startRestartGroup(-448407504);
        ComposerKt.sourceInformation(startRestartGroup, "C(FiltersByTypeWithRange)N(ranges,selectedRange,leftValueFormatter,rightValueFormatter,onRangeChanged):AdvancedFilterAtoms.kt#yoj6jn");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(pair) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function13 = function12;
            i2 |= startRestartGroup.changedInstance(function13) ? 2048 : 1024;
        } else {
            function13 = function12;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-448407504, i2, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FiltersByTypeWithRange (AdvancedFilterAtoms.kt:765)");
            }
            if (list.isEmpty()) {
                startRestartGroup.startReplaceGroup(-1186631598);
            } else {
                startRestartGroup.startReplaceGroup(-1159330983);
                ComposerKt.sourceInformation(startRestartGroup, "767@27519L329");
                RangeAtomWithSelection(PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), list, pair, function1, function13, function2, startRestartGroup, (i2 << 3) & 524272, 0);
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FiltersByTypeWithRange$lambda$64;
                    FiltersByTypeWithRange$lambda$64 = AdvancedFilterAtomsKt.FiltersByTypeWithRange$lambda$64(list, pair, function1, function12, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FiltersByTypeWithRange$lambda$64;
                }
            });
        }
    }

    private static final <T> void CheckBoxAtom(Modifier modifier, final List<AdvancedFilter.CheckBox<T>> list, final Set<String> set, final Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier.Companion companion;
        Composer startRestartGroup = composer.startRestartGroup(-1502673952);
        ComposerKt.sourceInformation(startRestartGroup, "C(CheckBoxAtom)N(modifier,items,selectedOptions,onSelectionChanged)785@28107L495:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(set) ? 256 : 128;
        }
        int i5 = 2048;
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        boolean z = false;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1502673952, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.CheckBoxAtom (AdvancedFilterAtoms.kt:784)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1616193249, "C:AdvancedFilterAtoms.kt#yoj6jn");
            startRestartGroup.startReplaceGroup(-1991797730);
            ComposerKt.sourceInformation(startRestartGroup, "*787@28201L65,794@28510L76,788@28279L307");
            int i6 = 0;
            for (T t : list) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final AdvancedFilter.CheckBox checkBox = (AdvancedFilter.CheckBox) t;
                String id = checkBox.getId();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -31260053, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed = startRestartGroup.changed(id) | startRestartGroup.changed(set);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = Boolean.valueOf(set.contains(checkBox.getId()));
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                boolean z2 = i6 == 0 ? true : z;
                boolean z3 = i6 == CollectionsKt.getLastIndex(list) ? true : z;
                String label = checkBox.getLabel();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -31250154, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changedInstance = ((i3 & 7168) == i5) | startRestartGroup.changedInstance(checkBox) | startRestartGroup.changed(booleanValue);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit CheckBoxAtom$lambda$69$lambda$68$lambda$67$lambda$66;
                            CheckBoxAtom$lambda$69$lambda$68$lambda$67$lambda$66 = AdvancedFilterAtomsKt.CheckBoxAtom$lambda$69$lambda$68$lambda$67$lambda$66(Function2.this, checkBox, booleanValue, ((Boolean) obj).booleanValue());
                            return CheckBoxAtom$lambda$69$lambda$68$lambda$67$lambda$66;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ListContentItemKt.ListContentItem(null, z2, z3, true, booleanValue, label, (Function1) rememberedValue2, startRestartGroup, 3072, 1);
                i6 = i7;
                i3 = i3;
                i5 = i5;
                z = false;
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CheckBoxAtom$lambda$70;
                    CheckBoxAtom$lambda$70 = AdvancedFilterAtomsKt.CheckBoxAtom$lambda$70(Modifier.this, list, set, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return CheckBoxAtom$lambda$70;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckBoxAtom$lambda$69$lambda$68$lambda$67$lambda$66(Function2 function2, AdvancedFilter.CheckBox checkBox, boolean z, boolean z2) {
        function2.invoke(checkBox, Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    private static final <T> void RangeAtomWithSelection(Modifier modifier, final List<AdvancedFilter.Range<T>> list, final Pair<Float, Float> pair, final Function1<? super Float, String> function1, final Function1<? super Float, String> function12, final Function2<? super Float, ? super Float, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super Float, String> function13;
        Function1<? super Float, String> function14;
        Function2<? super Float, ? super Float, Unit> function22;
        final Modifier.Companion companion;
        Object rangeTo;
        Composer startRestartGroup = composer.startRestartGroup(-1565213964);
        ComposerKt.sourceInformation(startRestartGroup, "C(RangeAtomWithSelection)N(modifier,ranges,selectedRange,leftValueFormatter,rightValueFormatter,onRangeChanged)810@28938L1356:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(pair) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function13 = function1;
            i3 |= startRestartGroup.changedInstance(function13) ? 2048 : 1024;
        } else {
            function13 = function1;
        }
        if ((i & 24576) == 0) {
            function14 = function12;
            i3 |= startRestartGroup.changedInstance(function14) ? 16384 : 8192;
        } else {
            function14 = function12;
        }
        if ((196608 & i) == 0) {
            function22 = function2;
            i3 |= startRestartGroup.changedInstance(function22) ? 131072 : 65536;
        } else {
            function22 = function2;
        }
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            companion = modifier2;
        } else {
            companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1565213964, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.RangeAtomWithSelection (AdvancedFilterAtoms.kt:809)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1061988696, "C:AdvancedFilterAtoms.kt#yoj6jn");
            startRestartGroup.startReplaceGroup(-1142636140);
            ComposerKt.sourceInformation(startRestartGroup, "*815@29131L81,817@29245L292,825@29591L687,825@29551L727");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AdvancedFilter.Range range = (AdvancedFilter.Range) it.next();
                float minOuter = range.getMinOuter();
                float maxOuter = range.getMaxOuter();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -487896119, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed = startRestartGroup.changed(minOuter) | startRestartGroup.changed(maxOuter);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = RangesKt.rangeTo(range.getMinOuter(), range.getMaxOuter());
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final ClosedFloatingPointRange closedFloatingPointRange = (ClosedFloatingPointRange) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -487892260, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed2 = startRestartGroup.changed(range) | ((i3 & 896) == 256);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    if (pair != null) {
                        rangeTo = RangesKt.rangeTo(pair.getFirst().floatValue(), pair.getSecond().floatValue());
                    } else {
                        Float minInner = range.getMinInner();
                        float floatValue = minInner != null ? minInner.floatValue() : range.getMinOuter();
                        Float maxInner = range.getMaxInner();
                        rangeTo = RangesKt.rangeTo(floatValue, maxInner != null ? maxInner.floatValue() : range.getMaxOuter());
                    }
                    rememberedValue2 = rangeTo;
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final ClosedFloatingPointRange closedFloatingPointRange2 = (ClosedFloatingPointRange) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Function1<? super Float, String> function15 = function13;
                final Function1<? super Float, String> function16 = function14;
                final Function2<? super Float, ? super Float, Unit> function23 = function22;
                CardSimpleKt.CardSimple(null, CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(455838758, true, new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit RangeAtomWithSelection$lambda$77$lambda$76$lambda$75;
                        RangeAtomWithSelection$lambda$77$lambda$76$lambda$75 = AdvancedFilterAtomsKt.RangeAtomWithSelection$lambda$77$lambda$76$lambda$75(ClosedFloatingPointRange.this, closedFloatingPointRange2, function15, function16, function23, (Composer) obj, ((Integer) obj2).intValue());
                        return RangeAtomWithSelection$lambda$77$lambda$76$lambda$75;
                    }
                }, startRestartGroup, 54), startRestartGroup, 3120, 5);
                function13 = function1;
                function14 = function12;
                function22 = function2;
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RangeAtomWithSelection$lambda$78;
                    RangeAtomWithSelection$lambda$78 = AdvancedFilterAtomsKt.RangeAtomWithSelection$lambda$78(Modifier.this, list, pair, function1, function12, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RangeAtomWithSelection$lambda$78;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeAtomWithSelection$lambda$77$lambda$76$lambda$75(ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, Function1 function1, Function1 function12, final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C837@30142L104,826@29609L655:AdvancedFilterAtoms.kt#yoj6jn");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(455838758, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.RangeAtomWithSelection.<anonymous>.<anonymous>.<anonymous> (AdvancedFilterAtoms.kt:826)");
            }
            Modifier m1224paddingqDBjuR0 = PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -25600018, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changed = composer.changed(function2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit RangeAtomWithSelection$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73;
                        RangeAtomWithSelection$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73 = AdvancedFilterAtomsKt.RangeAtomWithSelection$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73(Function2.this, (ClosedFloatingPointRange) obj);
                        return RangeAtomWithSelection$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfRangeSliderKt.MfRangeSlider(m1224paddingqDBjuR0, closedFloatingPointRange, closedFloatingPointRange2, function1, function12, (Function1) rememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeAtomWithSelection$lambda$77$lambda$76$lambda$75$lambda$74$lambda$73(Function2 function2, ClosedFloatingPointRange range) {
        Intrinsics.checkNotNullParameter(range, "range");
        function2.invoke(range.getStart(), range.getEndInclusive());
        return Unit.INSTANCE;
    }

    private static final <T> void ChipAtom(final List<AdvancedFilter.Chip<T>> list, final Set<String> set, final Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1086053938);
        ComposerKt.sourceInformation(startRestartGroup, "C(ChipAtom)N(items,selectedOptions,onSelectionChanged)855@30677L390,848@30484L583:AdvancedFilterAtoms.kt#yoj6jn");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(set) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1086053938, i2, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.ChipAtom (AdvancedFilterAtoms.kt:847)");
            }
            float f = 0;
            PaddingValues m1217PaddingValuesa9UjIt4 = PaddingKt.m1217PaddingValuesa9UjIt4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Dp.m8848constructorimpl(f), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Dp.m8848constructorimpl(f));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 20794008, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(list) | startRestartGroup.changedInstance(set) | ((i2 & 896) == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda69
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit ChipAtom$lambda$83$lambda$82;
                        ChipAtom$lambda$83$lambda$82 = AdvancedFilterAtomsKt.ChipAtom$lambda$83$lambda$82(list, set, function2, (LazyListScope) obj);
                        return ChipAtom$lambda$83$lambda$82;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MfChipGroupKt.MfChipGroup(null, m1217PaddingValuesa9UjIt4, (Function1) rememberedValue, startRestartGroup, 0, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ChipAtom$lambda$84;
                    ChipAtom$lambda$84 = AdvancedFilterAtomsKt.ChipAtom$lambda$84(list, set, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    return ChipAtom$lambda$84;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final <T> void MultiChipAtom(Modifier modifier, List<HugeIcons> list, final List<AdvancedFilter.MultiChip<T>> list2, final Set<String> set, final Function2<? super AdvancedFilter<? extends T>, ? super Boolean, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        List<HugeIcons> list3;
        final Modifier.Companion companion;
        final List<HugeIcons> list4;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(1707231638);
        ComposerKt.sourceInformation(startRestartGroup, "C(MultiChipAtom)N(modifier,icons,items,selectedOptions,onSelectionChanged)883@31614L743,877@31352L1005:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            list3 = list;
            i3 |= startRestartGroup.changedInstance(list3) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(list2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(set) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
            }
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
                list4 = list3;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                final List<HugeIcons> list5 = i5 != 0 ? null : list3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1707231638, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.MultiChipAtom (AdvancedFilterAtoms.kt:876)");
                }
                list4 = list5;
                FlowLayoutKt.FlowRow(PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 0.0f, 13, null), Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM()), Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM()), null, 0, 0, ComposableLambdaKt.rememberComposableLambda(1289216891, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit MultiChipAtom$lambda$91;
                        MultiChipAtom$lambda$91 = AdvancedFilterAtomsKt.MultiChipAtom$lambda$91(list2, set, list5, function2, (FlowRowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return MultiChipAtom$lambda$91;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572864, 56);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda66
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit MultiChipAtom$lambda$92;
                        MultiChipAtom$lambda$92 = AdvancedFilterAtomsKt.MultiChipAtom$lambda$92(Modifier.this, list4, list2, set, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return MultiChipAtom$lambda$92;
                    }
                });
                return;
            }
            return;
        }
        list3 = list;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiChipAtom$lambda$91(List list, Set set, List list2, final Function2 function2, FlowRowScope FlowRow, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        ComposerKt.sourceInformation(composer2, "C*885@31691L65,899@32265L76,886@31769L572:AdvancedFilterAtoms.kt#yoj6jn");
        int i2 = 0;
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1289216891, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.MultiChipAtom.<anonymous> (AdvancedFilterAtoms.kt:884)");
            }
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final AdvancedFilter.MultiChip multiChip = (AdvancedFilter.MultiChip) obj;
                String id = multiChip.getId();
                ComposerKt.sourceInformationMarkerStart(composer2, 1368841086, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed = composer2.changed(id) | composer2.changed(set);
                Object rememberedValue = composer2.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = Boolean.valueOf(set.contains(multiChip.getId()));
                    composer2.updateRememberedValue(rememberedValue);
                }
                final boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                String label = multiChip.getLabel();
                boolean enabled = multiChip.getEnabled();
                ComposableLambda composableLambda = null;
                final HugeIcons hugeIcons = list2 != null ? (HugeIcons) CollectionsKt.getOrNull(list2, i2) : null;
                if (hugeIcons == null) {
                    composer2.startReplaceGroup(-515337963);
                } else {
                    composer2.startReplaceGroup(-515337962);
                    ComposerKt.sourceInformation(composer2, "*891@31973L259");
                    composableLambda = ComposableLambdaKt.rememberComposableLambda(-1129231383, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            Unit MultiChipAtom$lambda$91$lambda$90$lambda$87$lambda$86;
                            MultiChipAtom$lambda$91$lambda$90$lambda$87$lambda$86 = AdvancedFilterAtomsKt.MultiChipAtom$lambda$91$lambda$90$lambda$87$lambda$86(HugeIcons.this, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return MultiChipAtom$lambda$91$lambda$90$lambda$87$lambda$86;
                        }
                    }, composer2, 54);
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composer2, 1368859465, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed2 = composer2.changed(function2) | composer2.changedInstance(multiChip) | composer2.changed(booleanValue);
                Object rememberedValue2 = composer2.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit MultiChipAtom$lambda$91$lambda$90$lambda$89$lambda$88;
                            MultiChipAtom$lambda$91$lambda$90$lambda$89$lambda$88 = AdvancedFilterAtomsKt.MultiChipAtom$lambda$91$lambda$90$lambda$89$lambda$88(Function2.this, multiChip, booleanValue);
                            return MultiChipAtom$lambda$91$lambda$90$lambda$89$lambda$88;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                MfChipGroupKt.MfChip(booleanValue, label, null, enabled, composableLambda, (Function0) rememberedValue2, composer2, 0, 4);
                composer2 = composer;
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiChipAtom$lambda$91$lambda$90$lambda$87$lambda$86(HugeIcons hugeIcons, RowScope let, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(let, "$this$let");
        ComposerKt.sourceInformation(composer, "C892@31999L211:AdvancedFilterAtoms.kt#yoj6jn");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1129231383, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.MultiChipAtom.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdvancedFilterAtoms.kt:892)");
            }
            UniconKt.m12227UniconfWhpE4E(hugeIcons, null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12335getUniconDefaultD9Ej5fM()), 0L, false, 0, composer, HugeIcons.$stable | 48, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MultiChipAtom$lambda$91$lambda$90$lambda$89$lambda$88(Function2 function2, AdvancedFilter.MultiChip multiChip, boolean z) {
        function2.invoke(multiChip, Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void FilterTitle(Modifier modifier, final String str, final boolean z, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        Function0<Unit> function02;
        Composer composer2;
        final Modifier.Companion companion;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-907264967);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterTitle)N(modifier,title,hasCta,onOpenCta)908@32499L535:AdvancedFilterAtoms.kt#yoj6jn");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                companion = modifier2;
                function03 = function02;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (i5 != 0) {
                    function02 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-907264967, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterTitle (AdvancedFilterAtoms.kt:907)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 671802538, "C909@32526L502:AdvancedFilterAtoms.kt#yoj6jn");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1225paddingqDBjuR0$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -249358616, "C916@32745L10,917@32803L6,914@32670L172,919@32903L115,919@32855L163:AdvancedFilterAtoms.kt#yoj6jn");
                final Function0<Unit> function04 = function02;
                TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), startRestartGroup, (i3 >> 3) & 14, 0, 65530);
                AnimatedVisibilityKt.AnimatedVisibility(rowScopeInstance, z && function04 != null, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1968087225, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit FilterTitle$lambda$95$lambda$94$lambda$93;
                        FilterTitle$lambda$95$lambda$94$lambda$93 = AdvancedFilterAtomsKt.FilterTitle$lambda$95$lambda$94$lambda$93(Function0.this, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return FilterTitle$lambda$95$lambda$94$lambda$93;
                    }
                }, startRestartGroup, 54), startRestartGroup, 1572870, 30);
                composer2 = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function03 = function04;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda63
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FilterTitle$lambda$96;
                        FilterTitle$lambda$96 = AdvancedFilterAtomsKt.FilterTitle$lambda$96(Modifier.this, str, z, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FilterTitle$lambda$96;
                    }
                });
                return;
            }
            return;
        }
        function02 = function0;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterTitle$lambda$95$lambda$94$lambda$93(Function0 function0, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C920@32921L83:AdvancedFilterAtoms.kt#yoj6jn");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1968087225, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterTitle.<anonymous>.<anonymous>.<anonymous> (AdvancedFilterAtoms.kt:920)");
        }
        Intrinsics.checkNotNull(function0);
        SimpleCardWithHeaderKt.InfoIcon(function0, PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), 0.0f, 2, null), composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void FilterCard(Modifier modifier, final String str, boolean z, Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        Function0<Unit> function02;
        final Modifier.Companion companion;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-475070634);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterCard)N(modifier,title,hasCta,onOpenCta,content)928@33216L247:AdvancedFilterAtoms.kt#yoj6jn");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
                }
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    z3 = z2;
                } else {
                    companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    boolean z4 = i6 != 0 ? false : z2;
                    if (i4 != 0) {
                        function02 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-475070634, i3, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterCard (AdvancedFilterAtoms.kt:927)");
                    }
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1439876112, "C929@33258L181,935@33448L9:AdvancedFilterAtoms.kt#yoj6jn");
                    FilterTitle(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null), str, z4, function02, startRestartGroup, i3 & 8176, 0);
                    function2.invoke(startRestartGroup, Integer.valueOf((i3 >> 12) & 14));
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    z3 = z4;
                }
                final Function0<Unit> function03 = function02;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit FilterCard$lambda$98;
                            FilterCard$lambda$98 = AdvancedFilterAtomsKt.FilterCard$lambda$98(Modifier.this, str, z3, function03, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return FilterCard$lambda$98;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if ((i & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            final Function0 function032 = function02;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z2 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        function02 = function0;
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        final Function0 function0322 = function02;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final void PreviewMarketCap(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-93999771);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewMarketCap)942@33593L459:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-93999771, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewMarketCap (AdvancedFilterAtoms.kt:942)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$1267111906$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda61
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewMarketCap$lambda$99;
                    PreviewMarketCap$lambda$99 = AdvancedFilterAtomsKt.PreviewMarketCap$lambda$99(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewMarketCap$lambda$99;
                }
            });
        }
    }

    private static final void PreviewAssetClass(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-762694901);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewAssetClass)960@34154L460:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-762694901, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewAssetClass (AdvancedFilterAtoms.kt:960)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19416getLambda$1517905874$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda67
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewAssetClass$lambda$100;
                    PreviewAssetClass$lambda$100 = AdvancedFilterAtomsKt.PreviewAssetClass$lambda$100(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewAssetClass$lambda$100;
                }
            });
        }
    }

    private static final void PreviewBeta(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1227882477);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewBeta)978@34709L454:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1227882477, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewBeta (AdvancedFilterAtoms.kt:978)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19419getLambda$2084848778$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewBeta$lambda$101;
                    PreviewBeta$lambda$101 = AdvancedFilterAtomsKt.PreviewBeta$lambda$101(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewBeta$lambda$101;
                }
            });
        }
    }

    private static final void PreviewEtfTypes(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-862767035);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewEtfTypes)996@35261L458:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-862767035, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewEtfTypes (AdvancedFilterAtoms.kt:996)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$2090633768$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewEtfTypes$lambda$102;
                    PreviewEtfTypes$lambda$102 = AdvancedFilterAtomsKt.PreviewEtfTypes$lambda$102(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewEtfTypes$lambda$102;
                }
            });
        }
    }

    private static final void PreviewBondType(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-267360064);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewBondType)1014@35817L458:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-267360064, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewBondType (AdvancedFilterAtoms.kt:1014)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19418getLambda$1608926557$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewBondType$lambda$103;
                    PreviewBondType$lambda$103 = AdvancedFilterAtomsKt.PreviewBondType$lambda$103(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewBondType$lambda$103;
                }
            });
        }
    }

    private static final void PreviewSector(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2027334921);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewSector)1032@36368L456:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2027334921, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewSector (AdvancedFilterAtoms.kt:1032)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19415getLambda$1178526804$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewSector$lambda$104;
                    PreviewSector$lambda$104 = AdvancedFilterAtomsKt.PreviewSector$lambda$104(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewSector$lambda$104;
                }
            });
        }
    }

    private static final void PreviewRegion(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2100094615);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewRegion)1050@36917L456:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2100094615, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewRegion (AdvancedFilterAtoms.kt:1050)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19414getLambda$1105767110$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda71
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewRegion$lambda$105;
                    PreviewRegion$lambda$105 = AdvancedFilterAtomsKt.PreviewRegion$lambda$105(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewRegion$lambda$105;
                }
            });
        }
    }

    private static final void PreviewDividendYield(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1476564301);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewDividendYield)1068@37481L462:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1476564301, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewDividendYield (AdvancedFilterAtoms.kt:1068)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$25164106$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewDividendYield$lambda$106;
                    PreviewDividendYield$lambda$106 = AdvancedFilterAtomsKt.PreviewDividendYield$lambda$106(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewDividendYield$lambda$106;
                }
            });
        }
    }

    private static final void PreviewPeRatio(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-494252027);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewPeRatio)1086@38040L457:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-494252027, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewPeRatio (AdvancedFilterAtoms.kt:1086)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19413getLambda$1091717694$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewPeRatio$lambda$107;
                    PreviewPeRatio$lambda$107 = AdvancedFilterAtomsKt.PreviewPeRatio$lambda$107(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewPeRatio$lambda$107;
                }
            });
        }
    }

    private static final void PreviewFees(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1581111600);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewFees)1104@38586L454:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1581111600, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewFees (AdvancedFilterAtoms.kt:1104)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$1856889395$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFees$lambda$108;
                    PreviewFees$lambda$108 = AdvancedFilterAtomsKt.PreviewFees$lambda$108(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFees$lambda$108;
                }
            });
        }
    }

    private static final void PreviewTer(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1237655280);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewTer)1122@39127L453:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1237655280, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewTer (AdvancedFilterAtoms.kt:1122)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19420getLambda$2096583347$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewTer$lambda$109;
                    PreviewTer$lambda$109 = AdvancedFilterAtomsKt.PreviewTer$lambda$109(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewTer$lambda$109;
                }
            });
        }
    }

    private static final void PreviewIssuer(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1883397796);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewIssuer)1140@39673L456:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1883397796, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewIssuer (AdvancedFilterAtoms.kt:1140)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19423getLambda$794292225$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewIssuer$lambda$110;
                    PreviewIssuer$lambda$110 = AdvancedFilterAtomsKt.PreviewIssuer$lambda$110(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewIssuer$lambda$110;
                }
            });
        }
    }

    private static final void PreviewAnnualInterest(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-265973044);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewAnnualInterest)1158@40239L464:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-265973044, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewAnnualInterest (AdvancedFilterAtoms.kt:1158)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$1985261167$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewAnnualInterest$lambda$111;
                    PreviewAnnualInterest$lambda$111 = AdvancedFilterAtomsKt.PreviewAnnualInterest$lambda$111(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewAnnualInterest$lambda$111;
                }
            });
        }
    }

    private static final void PreviewBondMaturity(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1999628183);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewBondMaturity)1176@40809L462:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1999628183, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewBondMaturity (AdvancedFilterAtoms.kt:1176)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$2091356154$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewBondMaturity$lambda$112;
                    PreviewBondMaturity$lambda$112 = AdvancedFilterAtomsKt.PreviewBondMaturity$lambda$112(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewBondMaturity$lambda$112;
                }
            });
        }
    }

    private static final void PreviewCouponType(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(340832035);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewCouponType)1194@41373L460:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(340832035, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewCouponType (AdvancedFilterAtoms.kt:1194)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19421getLambda$414378938$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewCouponType$lambda$113;
                    PreviewCouponType$lambda$113 = AdvancedFilterAtomsKt.PreviewCouponType$lambda$113(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewCouponType$lambda$113;
                }
            });
        }
    }

    private static final void PreviewYieldMaturity(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-82461011);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewYieldMaturity)1212@41941L462:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-82461011, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewYieldMaturity (AdvancedFilterAtoms.kt:1212)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19417getLambda$1533861206$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewYieldMaturity$lambda$114;
                    PreviewYieldMaturity$lambda$114 = AdvancedFilterAtomsKt.PreviewYieldMaturity$lambda$114(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewYieldMaturity$lambda$114;
                }
            });
        }
    }

    private static final void PreviewBondIssuer(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1896261119);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewBondIssuer)1230@42505L460:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1896261119, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewBondIssuer (AdvancedFilterAtoms.kt:1230)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.getLambda$1141050146$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewBondIssuer$lambda$115;
                    PreviewBondIssuer$lambda$115 = AdvancedFilterAtomsKt.PreviewBondIssuer$lambda$115(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewBondIssuer$lambda$115;
                }
            });
        }
    }

    private static final void PreviewCouponFrequency(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1765032251);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewCouponFrequency)1248@43077L465:AdvancedFilterAtoms.kt#yoj6jn");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1765032251, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.PreviewCouponFrequency (AdvancedFilterAtoms.kt:1248)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$AdvancedFilterAtomsKt.INSTANCE.m19422getLambda$696248446$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewCouponFrequency$lambda$116;
                    PreviewCouponFrequency$lambda$116 = AdvancedFilterAtomsKt.PreviewCouponFrequency$lambda$116(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewCouponFrequency$lambda$116;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChipAtom$lambda$83$lambda$82(final List list, final Set set, final Function2 function2, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        MfChipGroup.items(list.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$ChipAtom$lambda$83$lambda$82$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                list.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$ChipAtom$lambda$83$lambda$82$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final AdvancedFilter.Chip chip = (AdvancedFilter.Chip) list.get(i);
                composer.startReplaceGroup(803817280);
                ComposerKt.sourceInformation(composer, "CN(index,item)*857@30761L65,862@30975L76,858@30839L212:AdvancedFilterAtoms.kt#yoj6jn");
                Object id = chip.getId();
                ComposerKt.sourceInformationMarkerStart(composer, 1549950545, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed = composer.changed(id) | composer.changed(set);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = Boolean.valueOf(set.contains(chip.getId()));
                    composer.updateRememberedValue(rememberedValue);
                }
                final boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composer);
                String label = chip.getLabel();
                boolean enabled = chip.getEnabled();
                ComposerKt.sourceInformationMarkerStart(composer, 1549957404, "CC(remember):AdvancedFilterAtoms.kt#9igjgp");
                boolean changed2 = composer.changed(function2) | composer.changedInstance(chip) | composer.changed(booleanValue);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final Function2 function22 = function2;
                    rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt$ChipAtom$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function22.invoke(chip, Boolean.valueOf(!booleanValue));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MfChipGroupKt.MfChip(booleanValue, label, null, enabled, null, (Function0) rememberedValue2, composer, 0, 20);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}

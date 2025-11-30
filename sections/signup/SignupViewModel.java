package com.moneyfarm.sections.signup;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavDirections;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.explore.ExploreViewModel;
import com.moneyfarm.sections.dashboard.shared.models.ExploreCustomHeaderRow;
import com.moneyfarm.sections.guidedjourney.GuidedJourneyType;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRootArgs;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.signup.PromoState;
import com.moneyfarm.sections.signup.uimodel.PreSignupAlertUiModel;
import com.moneyfarm.sections.signup.uimodel.PreSignupEntryUiModel;
import com.moneyfarm.sections.signup.uimodel.PreSignupScreenUiModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.moneyfarm.ui.models.UiModelCta;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.getReadableAddress;
import io.sentry.SentryEnvelopeItemHeader;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import io.sentry.protocol.Response;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SignupViewModel.kt */
@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 þ\u00012\u00020\u0001:\u0018ó\u0001ô\u0001õ\u0001ö\u0001÷\u0001ø\u0001ù\u0001ú\u0001û\u0001ü\u0001ý\u0001þ\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010¬\u0001\u001a\u00030¥\u00012\u0007\u0010\u00ad\u0001\u001a\u00020\u0013J\u0007\u0010®\u0001\u001a\u00020\u0013J\t\u0010¯\u0001\u001a\u00020LH\u0002J\u0011\u0010°\u0001\u001a\u00030¥\u00012\u0007\u0010±\u0001\u001a\u00020LJ\u0011\u0010²\u0001\u001a\u00030¥\u00012\u0007\u0010³\u0001\u001a\u00020\u0013J\u0007\u0010´\u0001\u001a\u00020\u0013J\t\u0010µ\u0001\u001a\u00020LH\u0002J\u0011\u0010¶\u0001\u001a\u00030¥\u00012\u0007\u0010±\u0001\u001a\u00020LJ\u0011\u0010·\u0001\u001a\u00030¥\u00012\u0007\u0010¸\u0001\u001a\u00020\u0013J\u0007\u0010¹\u0001\u001a\u00020\u0013J\t\u0010º\u0001\u001a\u00020LH\u0002J\u0012\u0010»\u0001\u001a\u00020L2\t\u0010¸\u0001\u001a\u0004\u0018\u00010\u0013J\u0011\u0010¼\u0001\u001a\u00030¥\u00012\u0007\u0010±\u0001\u001a\u00020LJ\t\u0010½\u0001\u001a\u00020LH\u0002J\b\u0010¾\u0001\u001a\u00030¥\u0001J\u0011\u0010¿\u0001\u001a\u00030¥\u00012\u0007\u0010À\u0001\u001a\u00020LJ\b\u0010Á\u0001\u001a\u00030¥\u0001J\u0014\u0010Â\u0001\u001a\u00030¥\u00012\b\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0002J\u0012\u0010Å\u0001\u001a\u00030¥\u00012\b\u0010Ã\u0001\u001a\u00030Ä\u0001J\u0012\u0010Æ\u0001\u001a\u00030¥\u00012\b\u0010Ã\u0001\u001a\u00030Ä\u0001J\b\u0010Ç\u0001\u001a\u00030¥\u0001J\u0012\u0010È\u0001\u001a\u00030¥\u00012\b\u0010É\u0001\u001a\u00030Ê\u0001J\b\u0010Ë\u0001\u001a\u00030¥\u0001J\u0012\u0010Ì\u0001\u001a\u00030¥\u00012\b\u0010Í\u0001\u001a\u00030Ê\u0001J\u0012\u0010Î\u0001\u001a\u00030¥\u00012\b\u0010Ï\u0001\u001a\u00030Ê\u0001J\b\u0010Ð\u0001\u001a\u00030¥\u0001J\u0013\u0010Ñ\u0001\u001a\u00030¥\u00012\u0007\u0010Ò\u0001\u001a\u00020\u0013H\u0002J\b\u0010Ó\u0001\u001a\u00030¥\u0001J\b\u0010Ô\u0001\u001a\u00030¥\u0001J\u001b\u0010Õ\u0001\u001a\u00030¥\u00012\u000f\u0010Ö\u0001\u001a\n\u0012\u0005\u0012\u00030×\u00010\u008a\u0001H\u0007J\b\u0010Ø\u0001\u001a\u00030¥\u0001J\"\u0010Ù\u0001\u001a\u00030¥\u00012\u000b\b\u0002\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00132\u000b\b\u0002\u0010Û\u0001\u001a\u0004\u0018\u00010\u0013J#\u0010Ü\u0001\u001a\u00030¥\u00012\u0017\u0010Ö\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u008b\u0001\u0018\u00010b0\u008a\u0001H\u0007J\u0007\u0010Ý\u0001\u001a\u00020LJ\u0007\u0010Þ\u0001\u001a\u00020LJ\u0007\u0010ß\u0001\u001a\u00020LJ.\u0010à\u0001\u001a\u0005\u0018\u00010«\u00012\t\u0010Û\u0001\u001a\u0004\u0018\u00010\u00132\t\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00132\f\b\u0002\u0010á\u0001\u001a\u0005\u0018\u00010«\u0001J\u0007\u0010â\u0001\u001a\u00020LJ\b\u0010ã\u0001\u001a\u00030ä\u0001J\b\u0010å\u0001\u001a\u00030ä\u0001J\b\u0010æ\u0001\u001a\u00030ä\u0001J\u0012\u0010ç\u0001\u001a\u00030¥\u00012\b\u0010è\u0001\u001a\u00030é\u0001J\u001c\u0010ê\u0001\u001a\u00030¥\u00012\b\u0010ë\u0001\u001a\u00030«\u00012\b\u0010ì\u0001\u001a\u00030í\u0001J\n\u0010î\u0001\u001a\u0005\u0018\u00010«\u0001J\b\u0010ï\u0001\u001a\u00030¥\u0001J\u0014\u0010ð\u0001\u001a\u00030ñ\u00012\b\u0010è\u0001\u001a\u00030ò\u0001H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u001e\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010 \u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015R\u0011\u0010\"\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b#\u0010\u0015R\u0011\u0010$\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b%\u0010\u0015R\u0011\u0010&\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b'\u0010\u0015R\u0011\u0010(\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b)\u0010\u0015R\u0011\u0010*\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b+\u0010\u0015R\u0011\u0010,\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b-\u0010\u0015R\u0011\u0010.\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b/\u0010\u0015R\u0011\u00100\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b1\u0010\u0015R\u0011\u00102\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b3\u0010\u0015R\u0011\u00104\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b5\u0010\u0015R\u0011\u00106\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b7\u0010\u0015R\u0011\u00108\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b9\u0010\u0015R\u0011\u0010:\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b;\u0010\u0015R\u0011\u0010<\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b=\u0010\u0015R\u0011\u0010>\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b?\u0010\u0015R\u0011\u0010@\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bA\u0010\u0015R\u0011\u0010B\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bC\u0010\u0015R&\u0010D\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bE\u0010F\u001a\u0004\bG\u0010\u0015\"\u0004\bH\u0010IR\u000e\u0010J\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010K\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010R\u0012\u0004\bM\u0010F\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u000e\u0010S\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010T\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010R\u0012\u0004\bU\u0010F\u001a\u0004\bV\u0010O\"\u0004\bW\u0010QR$\u0010X\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bY\u0010F\u001a\u0004\bZ\u0010\u0015\"\u0004\b[\u0010IR\u000e\u0010\\\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010]\u001a\u0004\u0018\u00010L8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0002\u0010R\u0012\u0004\b^\u0010F\u001a\u0004\b_\u0010O\"\u0004\b`\u0010QR\"\u0010a\u001a\b\u0012\u0004\u0012\u00020c0b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\bd\u0010F\u001a\u0004\be\u0010fR\u0016\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0k¢\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u001c\u0010n\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010\u00130\u00130hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00130k¢\u0006\b\n\u0000\u001a\u0004\bq\u0010mR\u001c\u0010r\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010\u00130\u00130hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00130k¢\u0006\b\n\u0000\u001a\u0004\bt\u0010mR\u001c\u0010u\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010v0v0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010w\u001a\b\u0012\u0004\u0012\u00020v0k¢\u0006\b\n\u0000\u001a\u0004\bx\u0010mR\u001c\u0010y\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010z0z0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010{\u001a\b\u0012\u0004\u0012\u00020z0k¢\u0006\b\n\u0000\u001a\u0004\b|\u0010mR\u001c\u0010}\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010L0L0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u00020L0k¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010mR\u001d\u0010\u0080\u0001\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010L0L0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020L0k¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010mR\u001d\u0010\u0083\u0001\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010L0L0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020L0k¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010mR\u001d\u0010\u0086\u0001\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010L0L0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020L0k¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010mR'\u0010\u0089\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u008b\u0001\u0018\u00010b\u0018\u00010\u008a\u00010hX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u008c\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u008b\u0001\u0018\u00010b\u0018\u00010\u008a\u00010k¢\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010mR\u001d\u0010\u008e\u0001\u001a\u0010\u0012\f\u0012\n o*\u0004\u0018\u00010L0L0hX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020L0k¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010mR\u001f\u0010\u0091\u0001\u001a\u0012\u0012\u000e\u0012\f o*\u0005\u0018\u00010\u0092\u00010\u0092\u00010hX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0092\u00010k¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010mR\u0017\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0099\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010\u0096\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u009e\u0001\u001a\n\u0012\u0005\u0012\u00030\u009d\u00010\u0099\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0001\u0010\u009b\u0001R\u0017\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030¡\u00010\u0096\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030¡\u00010\u0099\u0001¢\u0006\n\n\u0000\u001a\u0006\b£\u0001\u0010\u009b\u0001R\u0017\u0010¤\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010\u0096\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010¦\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010\u0099\u0001¢\u0006\n\n\u0000\u001a\u0006\b§\u0001\u0010\u009b\u0001R\u0010\u0010¨\u0001\u001a\u00030©\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ª\u0001\u001a\u0005\u0018\u00010«\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006ÿ\u0001"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel;", "Landroidx/lifecycle/ViewModel;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "authorizationViewModel", "Lcom/moneyfarm/sections/signup/AuthorizationViewModel;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "featureProviders", "Lcom/moneyfarm/core/facilities/featureproviding/FeatureProviders;", "<init>", "(Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/sections/signup/AuthorizationViewModel;Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/facilities/featureproviding/FeatureProviders;)V", "toolbarPlatformIcon", "", "getToolbarPlatformIcon", "()I", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "firstNameLabel", "getFirstNameLabel", "firstNameHint", "getFirstNameHint", "emailLabel", "getEmailLabel", "emailHint", "getEmailHint", "passwordLabel", "getPasswordLabel", "passwordHint", "getPasswordHint", "passwordMinLengthLabel", "getPasswordMinLengthLabel", "passwordLettersLabel", "getPasswordLettersLabel", "passwordNumbersLabel", "getPasswordNumbersLabel", "step1InfoBarText", "getStep1InfoBarText", "step1Title", "getStep1Title", "step1Subtitle", "getStep1Subtitle", "step1CTA", "getStep1CTA", "step2InfoBarText", "getStep2InfoBarText", "step2Title", "getStep2Title", "step2Subtitle", "getStep2Subtitle", "step2CTA", "getStep2CTA", "confirmationAlertTitle", "getConfirmationAlertTitle", "confirmationAlertMessage", "getConfirmationAlertMessage", "confirmationAlertCTAConfirm", "getConfirmationAlertCTAConfirm", "confirmationAlertCTACancel", "getConfirmationAlertCTACancel", "suspiciousSignupError", "getSuspiciousSignupError", "emailValidationFailedError", "getEmailValidationFailedError", "mReferralCode", "getMReferralCode$annotations", "()V", "getMReferralCode", "setMReferralCode", "(Ljava/lang/String;)V", "mFirstName", "mShowFirstNameErrors", "", "getMShowFirstNameErrors$annotations", "getMShowFirstNameErrors", "()Ljava/lang/Boolean;", "setMShowFirstNameErrors", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "mEmail", "mShowEmailErrors", "getMShowEmailErrors$annotations", "getMShowEmailErrors", "setMShowEmailErrors", "mLastAlreadyRegisteredEmail", "getMLastAlreadyRegisteredEmail$annotations", "getMLastAlreadyRegisteredEmail", "setMLastAlreadyRegisteredEmail", "mPassword", "mShowPasswordErrors", "getMShowPasswordErrors$annotations", "getMShowPasswordErrors", "setMShowPasswordErrors", "mMultiMarketing", "", "Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing;", "getMMultiMarketing$annotations", "getMMultiMarketing", "()Ljava/util/List;", "mReferralCodeLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/signup/SignupViewModel$ReferralCodeData;", "referralCodeLiveData", "Landroidx/lifecycle/LiveData;", "getReferralCodeLiveData", "()Landroidx/lifecycle/LiveData;", "mFirstNameValidationLiveData", "kotlin.jvm.PlatformType", "firstNameValidationLiveData", "getFirstNameValidationLiveData", "mEmailValidationLiveData", "emailValidationLiveData", "getEmailValidationLiveData", "mPasswordValidationLiveData", "Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationData;", "passwordValidationLiveData", "getPasswordValidationLiveData", "mMultiMarketingLiveData", "Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketingData;", "multiMarketingLiveData", "getMultiMarketingLiveData", "mStep1CTAEnabledLiveData", "step1CTAEnabledLiveData", "getStep1CTAEnabledLiveData", "mStep2CTAEnabledLiveData", "step2CTAEnabledLiveData", "getStep2CTAEnabledLiveData", "mStep1NavigateNextLiveData", "step1NavigateNextLiveData", "getStep1NavigateNextLiveData", "mStep2NavigateNextLiveData", "step2NavigateNextLiveData", "getStep2NavigateNextLiveData", "mSignUpLiveData", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "signUpLiveData", "getSignUpLiveData", "mLoginClickLiveData", "loginClickLiveData", "getLoginClickLiveData", "mLinkClickLiveData", "Lcom/moneyfarm/sections/signup/SignupViewModel$LinkClickData;", "linkClickLiveData", "getLinkClickLiveData", "preSignupNavigationChannel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/navigation/NavDirections;", "preSignupNavigationFlow", "Lkotlinx/coroutines/flow/Flow;", "getPreSignupNavigationFlow", "()Lkotlinx/coroutines/flow/Flow;", "preSignupDataChannel", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupData;", "preSignupDataFlow", "getPreSignupDataFlow", "preSignupGuidedJourneyChannel", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "preSignupGuidedJourneyFlow", "getPreSignupGuidedJourneyFlow", "restartSignupChannel", "", "restartSignupFlow", "getRestartSignupFlow", "signupDataPlatform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "preSignupRoute", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "setFirstName", "firstName", "getFirstName", "checkFirstName", "onFirstNameFocusChange", "hasFocus", "setEmail", "email", "getEmail", "checkEmail", "onEmailFocusChange", "setPassword", "password", "getPassword", "checkPassword", "isPasswordTooShort", "onPasswordFocusChange", "checkTermsAndConditions", "onTermsAndConditionsClick", "onTermsAndConditionsCheckedChange", "checked", "updateTermsAndConditions", "checkCTA", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/sections/signup/SignupViewModel$SignupStep;", "onCTAClick", "consumeCTAClick", "consumeSignUpClick", "setupLoginLink", "loginTextView", "Landroid/widget/TextView;", "consumeLoginClick", "setupTermsAndConditionsLink", "termAndConditionsTextView", "setupMultiMarketingLink", "multiMarketingTextView", "resetMultiMarketingLocalizedParams", "onLinkClick", "link", "consumeLinkClick", "refreshReferralCode", "onReferralCodeCheckResponse", Response.TYPE, "Lcom/moneyfarm/sections/signup/PromoState;", "clearReferralCode", "signUp", "journey", "intent", "onSignUpResponse", "shouldPromptForPasscodeSetup", "shouldPromptForNotificationsPermission", "isMFASignupEnabled", "getLandingRoute", "defaultRouteTo", "restartSignup", "getPreSignupStartData", "Lcom/moneyfarm/sections/signup/uimodel/PreSignupScreenUiModel;", "getPreSignupManagedData", "getPreSignupShareInvestingData", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "handleGuidedJourneyPreSignupRoute", "routeTo", "producer", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer;", "getGuidedJourneyPreSignupRoute", "resetGuidedJourneyPreSignupRoute", "getPreSignupGuidedJourneyEntryPoint", "Lcom/moneyfarm/sections/signup/uimodel/PreSignupAlertUiModel;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "MultiMarketing", "SignupStep", "ReferralCodeData", "PasswordValidationTypeData", "PasswordValidationData", "MultiMarketingData", "LinkClickData", "PreSignupData", "ActionWrapper", "PreSignupGuidedJourneyProducer", "SignUpAction", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SignupViewModel extends ViewModel {
    private static final int MIN_PWD_LENGTH = 8;
    private final AuthorizationViewModel authorizationViewModel;
    private final Datamanager datamanager;
    private final LiveData<String> emailValidationLiveData;
    private final FeatureProviders featureProviders;
    private final LiveData<String> firstNameValidationLiveData;
    private final LiveData<LinkClickData> linkClickLiveData;
    private final LiveData<Boolean> loginClickLiveData;
    private String mEmail;
    private final MutableLiveData<String> mEmailValidationLiveData;
    private String mFirstName;
    private final MutableLiveData<String> mFirstNameValidationLiveData;
    private String mLastAlreadyRegisteredEmail;
    private final MutableLiveData<LinkClickData> mLinkClickLiveData;
    private final MutableLiveData<Boolean> mLoginClickLiveData;
    private final List<MultiMarketing> mMultiMarketing;
    private final MutableLiveData<MultiMarketingData> mMultiMarketingLiveData;
    private String mPassword;
    private final MutableLiveData<PasswordValidationData> mPasswordValidationLiveData;
    private String mReferralCode;
    private final MutableLiveData<ReferralCodeData> mReferralCodeLiveData;
    private Boolean mShowEmailErrors;
    private Boolean mShowFirstNameErrors;
    private Boolean mShowPasswordErrors;
    private final MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> mSignUpLiveData;
    private final MutableLiveData<Boolean> mStep1CTAEnabledLiveData;
    private final MutableLiveData<Boolean> mStep1NavigateNextLiveData;
    private final MutableLiveData<Boolean> mStep2CTAEnabledLiveData;
    private final MutableLiveData<Boolean> mStep2NavigateNextLiveData;
    private final LiveData<MultiMarketingData> multiMarketingLiveData;
    private final LiveData<PasswordValidationData> passwordValidationLiveData;
    private final Channel<PreSignupData> preSignupDataChannel;
    private final Flow<PreSignupData> preSignupDataFlow;
    private final Channel<GuidedJourneyType> preSignupGuidedJourneyChannel;
    private final Flow<GuidedJourneyType> preSignupGuidedJourneyFlow;
    private final Channel<NavDirections> preSignupNavigationChannel;
    private final Flow<NavDirections> preSignupNavigationFlow;
    private AppRoute.RouteTo preSignupRoute;
    private final PreferencesManager preferencesManager;
    private final LiveData<ReferralCodeData> referralCodeLiveData;
    private final Channel<Unit> restartSignupChannel;
    private final Flow<Unit> restartSignupFlow;
    private final LiveData<LiveDataResult<List<Auth0Authenticator>>> signUpLiveData;
    private PlatformEntity signupDataPlatform;
    private final LiveData<Boolean> step1CTAEnabledLiveData;
    private final LiveData<Boolean> step1NavigateNextLiveData;
    private final LiveData<Boolean> step2CTAEnabledLiveData;
    private final LiveData<Boolean> step2NavigateNextLiveData;
    private final Trackers trackers;
    public static final int $stable = 8;

    /* compiled from: SignupViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[SignupStep.values().length];
            try {
                iArr[SignupStep.STEP_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignupStep.STEP_2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PromoState.Type.values().length];
            try {
                iArr2[PromoState.Type.MGM.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PromoState.Type.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[Feature.OnboardingJourneyLanding.Journey.values().length];
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.Dis.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.DisGia.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.DisIsa.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.DisIsaCash.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.DisJisa.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.DisPip.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.DisSipp.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.Xo.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.XoCt.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.XoCtAdv.ordinal()] = 10;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.XoGia.ordinal()] = 11;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.XoIsa.ordinal()] = 12;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.Fct.ordinal()] = 13;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.Esg.ordinal()] = 14;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.Liqui.ordinal()] = 15;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.Theme.ordinal()] = 16;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[Feature.OnboardingJourneyLanding.Journey.XoCtPac.ordinal()] = 17;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[Feature.OnboardingJourneyLanding.Landing.values().length];
            try {
                iArr4[Feature.OnboardingJourneyLanding.Landing.ApplicationStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[Feature.OnboardingJourneyLanding.Landing.Explore.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[Feature.OnboardingJourneyLanding.Landing.JourneyExplore.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr4[Feature.OnboardingJourneyLanding.Landing.ProductDetails.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr4[Feature.OnboardingJourneyLanding.Landing.Discover.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[PlatformEntity.values().length];
            try {
                iArr5[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr5[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    public static /* synthetic */ void getMLastAlreadyRegisteredEmail$annotations() {
    }

    public static /* synthetic */ void getMMultiMarketing$annotations() {
    }

    public static /* synthetic */ void getMReferralCode$annotations() {
    }

    public static /* synthetic */ void getMShowEmailErrors$annotations() {
    }

    public static /* synthetic */ void getMShowFirstNameErrors$annotations() {
    }

    public static /* synthetic */ void getMShowPasswordErrors$annotations() {
    }

    public SignupViewModel(Datamanager datamanager, AuthorizationViewModel authorizationViewModel, PreferencesManager preferencesManager, Trackers trackers, FeatureProviders featureProviders) {
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(authorizationViewModel, "authorizationViewModel");
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(featureProviders, "featureProviders");
        this.datamanager = datamanager;
        this.authorizationViewModel = authorizationViewModel;
        this.preferencesManager = preferencesManager;
        this.trackers = trackers;
        this.featureProviders = featureProviders;
        this.mFirstName = "";
        this.mEmail = "";
        this.mLastAlreadyRegisteredEmail = "";
        this.mPassword = "";
        EnumEntries<MultiMarketing.Type> entries = MultiMarketing.Type.getEntries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        Iterator<E> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(new MultiMarketing((MultiMarketing.Type) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        this.mMultiMarketing = arrayList2;
        MutableLiveData<ReferralCodeData> mutableLiveData = new MutableLiveData<>(null);
        this.mReferralCodeLiveData = mutableLiveData;
        this.referralCodeLiveData = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>("");
        this.mFirstNameValidationLiveData = mutableLiveData2;
        this.firstNameValidationLiveData = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>("");
        this.mEmailValidationLiveData = mutableLiveData3;
        this.emailValidationLiveData = mutableLiveData3;
        PasswordValidationTypeData passwordValidationTypeData = PasswordValidationTypeData.INSTANCE.get(false, false);
        MutableLiveData<PasswordValidationData> mutableLiveData4 = new MutableLiveData<>(new PasswordValidationData(false, passwordValidationTypeData, passwordValidationTypeData, passwordValidationTypeData));
        this.mPasswordValidationLiveData = mutableLiveData4;
        this.passwordValidationLiveData = mutableLiveData4;
        MutableLiveData<MultiMarketingData> mutableLiveData5 = new MutableLiveData<>(new MultiMarketingData(false, false));
        this.mMultiMarketingLiveData = mutableLiveData5;
        this.multiMarketingLiveData = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>(false);
        this.mStep1CTAEnabledLiveData = mutableLiveData6;
        this.step1CTAEnabledLiveData = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>(false);
        this.mStep2CTAEnabledLiveData = mutableLiveData7;
        this.step2CTAEnabledLiveData = mutableLiveData7;
        MutableLiveData<Boolean> mutableLiveData8 = new MutableLiveData<>(false);
        this.mStep1NavigateNextLiveData = mutableLiveData8;
        this.step1NavigateNextLiveData = mutableLiveData8;
        MutableLiveData<Boolean> mutableLiveData9 = new MutableLiveData<>(false);
        this.mStep2NavigateNextLiveData = mutableLiveData9;
        this.step2NavigateNextLiveData = mutableLiveData9;
        MutableLiveData<LiveDataResult<List<Auth0Authenticator>>> mutableLiveData10 = new MutableLiveData<>(null);
        this.mSignUpLiveData = mutableLiveData10;
        this.signUpLiveData = mutableLiveData10;
        MutableLiveData<Boolean> mutableLiveData11 = new MutableLiveData<>(false);
        this.mLoginClickLiveData = mutableLiveData11;
        this.loginClickLiveData = mutableLiveData11;
        MutableLiveData<LinkClickData> mutableLiveData12 = new MutableLiveData<>(new LinkClickData("", arrayList2));
        this.mLinkClickLiveData = mutableLiveData12;
        this.linkClickLiveData = mutableLiveData12;
        Channel<NavDirections> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.preSignupNavigationChannel = Channel$default;
        this.preSignupNavigationFlow = FlowKt.receiveAsFlow(Channel$default);
        Channel<PreSignupData> Channel$default2 = ChannelKt.Channel$default(0, null, null, 6, null);
        this.preSignupDataChannel = Channel$default2;
        this.preSignupDataFlow = FlowKt.receiveAsFlow(Channel$default2);
        Channel<GuidedJourneyType> Channel$default3 = ChannelKt.Channel$default(0, null, null, 6, null);
        this.preSignupGuidedJourneyChannel = Channel$default3;
        this.preSignupGuidedJourneyFlow = FlowKt.receiveAsFlow(Channel$default3);
        Channel<Unit> Channel$default4 = ChannelKt.Channel$default(0, null, null, 6, null);
        this.restartSignupChannel = Channel$default4;
        this.restartSignupFlow = FlowKt.receiveAsFlow(Channel$default4);
        this.signupDataPlatform = this.datamanager.getPlatformEntity();
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing;", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "type", "Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing$Type;", "<init>", "(Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing$Type;)V", "getType", "()Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing$Type;", "accepted", "", "getAccepted", "()Z", "setAccepted", "(Z)V", "getText", "", "getFooter", "showCheckbox", "checked", "Companion", "Type", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class MultiMarketing implements FormCellSelectionDetailed {
        private boolean accepted;
        private final Type type;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final String linkPHTerms = MfSParam.Key.TermsLink.INSTANCE.getKey();
        private static final String linkPHPrivacy = MfSParam.Key.PrivacyPolicyLink.INSTANCE.getKey();
        private static final String linkPHChevron = MfSParam.Key.Chevron.INSTANCE.getKey();

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public boolean showCheckbox() {
            return true;
        }

        public MultiMarketing(Type type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.type = type;
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public boolean enabled() {
            return super.enabled();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public CharSequence getBadge() {
            return super.getBadge();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public CharSequence getHeader() {
            return super.getHeader();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelection
        public int getIcon() {
            return super.getIcon();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public SelectionBaseView.Style getSelectionViewStyle() {
            return super.getSelectionViewStyle();
        }

        public final Type getType() {
            return this.type;
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
        /* renamed from: getType, reason: collision with other method in class */
        public CellSelectionType mo20870getType() {
            return super.mo20870getType();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public Function0<Unit> onClick() {
            return super.onClick();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelection
        public CharSequence[] searchIn() {
            return super.searchIn();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public boolean showChevronDown() {
            return super.showChevronDown();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public boolean showChevronRight() {
            return super.showChevronRight();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public boolean showRadioButton() {
            return super.showRadioButton();
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public IconInterface stateIcon() {
            return super.stateIcon();
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing$Companion;", "", "<init>", "()V", "linkPHTerms", "", "getLinkPHTerms$app_playStoreRelease", "()Ljava/lang/String;", "linkPHPrivacy", "getLinkPHPrivacy$app_playStoreRelease", "linkPHChevron", "getLinkPHChevron$app_playStoreRelease", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final String getLinkPHTerms$app_playStoreRelease() {
                return MultiMarketing.linkPHTerms;
            }

            public final String getLinkPHPrivacy$app_playStoreRelease() {
                return MultiMarketing.linkPHPrivacy;
            }

            public final String getLinkPHChevron$app_playStoreRelease() {
                return MultiMarketing.linkPHChevron;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR'\u0010\u0005\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing$Type;", "", "key", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "status", Message.JsonKeys.PARAMS, "", "Lkotlin/Pair;", "", "Lcom/moneyfarm/i18n/MfSParam;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Lkotlin/Pair;)V", "getKey-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getStatus-JxLJQgU", "getParams", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "Terms", "PrivacyPolicy", "Single", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            private final String key;
            private final Pair<String, MfSParam>[] params;
            private final String status;
            public static final Type Terms = new Type("Terms", 0, MfSSmithersKey.INSTANCE.m13054getAuthSignupFormMultimarketingTermsJxLJQgU(), MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new Pair[]{TuplesKt.to(MultiMarketing.INSTANCE.getLinkPHTerms$app_playStoreRelease(), new MfSParam(MfSParam.Key.TermsLink.INSTANCE, (String) null))});
            public static final Type PrivacyPolicy = new Type("PrivacyPolicy", 1, MfSSmithersKey.INSTANCE.m13052getAuthSignupFormMultimarketingPrivacyPolicyJxLJQgU(), MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new Pair[]{TuplesKt.to(MultiMarketing.INSTANCE.getLinkPHPrivacy$app_playStoreRelease(), new MfSParam(MfSParam.Key.PrivacyPolicyLink.INSTANCE, (String) null))});
            public static final Type Single = new Type("Single", 2, MfSSmithersKey.INSTANCE.m13053getAuthSignupFormMultimarketingSingleJxLJQgU(), MfSSmithersKey.INSTANCE.m13924getGenericWarningOptionalJxLJQgU(), null, 4, null);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{Terms, PrivacyPolicy, Single};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            private Type(String str, int i, String str2, String str3, Pair[] pairArr) {
                this.key = str2;
                this.status = str3;
                this.params = pairArr;
            }

            /* synthetic */ Type(String str, int i, String str2, String str3, Pair[] pairArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i, str2, str3, (i2 & 4) != 0 ? new Pair[0] : pairArr);
            }

            /* renamed from: getKey-JxLJQgU, reason: not valid java name and from getter */
            public final String getKey() {
                return this.key;
            }

            public final Pair<String, MfSParam>[] getParams() {
                return this.params;
            }

            /* renamed from: getStatus-JxLJQgU, reason: not valid java name and from getter */
            public final String getStatus() {
                return this.status;
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        public final void setAccepted(boolean z) {
            this.accepted = z;
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public String getText() {
            return MfS.INSTANCE.m12701smithersHtmlCeaDx_A(this.type.getKey(), this.type.getParams());
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        public String getFooter() {
            return MfS.INSTANCE.m12700smithersCeaDx_A(this.type.getStatus(), new MfSParam[0]);
        }

        @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
        /* renamed from: checked, reason: from getter */
        public boolean getAccepted() {
            return this.accepted;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignupStep;", "", "<init>", "(Ljava/lang/String;I)V", "STEP_1", "STEP_2", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SignupStep {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SignupStep[] $VALUES;
        public static final SignupStep STEP_1 = new SignupStep("STEP_1", 0);
        public static final SignupStep STEP_2 = new SignupStep("STEP_2", 1);

        private static final /* synthetic */ SignupStep[] $values() {
            return new SignupStep[]{STEP_1, STEP_2};
        }

        public static EnumEntries<SignupStep> getEntries() {
            return $ENTRIES;
        }

        public static SignupStep valueOf(String str) {
            return (SignupStep) Enum.valueOf(SignupStep.class, str);
        }

        public static SignupStep[] values() {
            return (SignupStep[]) $VALUES.clone();
        }

        static {
            SignupStep[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SignupStep(String str, int i) {
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$ReferralCodeData;", "", "type", "Lcom/moneyfarm/ds/components/models/NotificationType;", "title", "", "text", "<init>", "(Lcom/moneyfarm/ds/components/models/NotificationType;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/moneyfarm/ds/components/models/NotificationType;", "getTitle", "()Ljava/lang/String;", "getText", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ReferralCodeData {
        public static final int $stable = NotificationType.$stable;
        private final String text;
        private final String title;
        private final NotificationType type;

        public static /* synthetic */ ReferralCodeData copy$default(ReferralCodeData referralCodeData, NotificationType notificationType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                notificationType = referralCodeData.type;
            }
            if ((i & 2) != 0) {
                str = referralCodeData.title;
            }
            if ((i & 4) != 0) {
                str2 = referralCodeData.text;
            }
            return referralCodeData.copy(notificationType, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final NotificationType getType() {
            return this.type;
        }

        /* renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final ReferralCodeData copy(NotificationType type, String title, String text) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            return new ReferralCodeData(type, title, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReferralCodeData)) {
                return false;
            }
            ReferralCodeData referralCodeData = (ReferralCodeData) other;
            return Intrinsics.areEqual(this.type, referralCodeData.type) && Intrinsics.areEqual(this.title, referralCodeData.title) && Intrinsics.areEqual(this.text, referralCodeData.text);
        }

        public int hashCode() {
            return (((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "ReferralCodeData(type=" + this.type + ", title=" + this.title + ", text=" + this.text + ")";
        }

        public ReferralCodeData(NotificationType type, String title, String text) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(text, "text");
            this.type = type;
            this.title = title;
            this.text = text;
        }

        public final String getText() {
            return this.text;
        }

        public final String getTitle() {
            return this.title;
        }

        public final NotificationType getType() {
            return this.type;
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001d\u001eB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;", "", "state", "Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData$State;", "icon", "Lcom/moneyfarm/ds/components/models/Illustration;", "iconTint", "", "labelColor", "<init>", "(Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData$State;Lcom/moneyfarm/ds/components/models/Illustration;II)V", "getState", "()Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData$State;", "getIcon", "()Lcom/moneyfarm/ds/components/models/Illustration;", "getIconTint", "()I", "getLabelColor", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "State", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PasswordValidationTypeData {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Illustration icon;
        private final int iconTint;
        private final int labelColor;
        private final State state;

        public static /* synthetic */ PasswordValidationTypeData copy$default(PasswordValidationTypeData passwordValidationTypeData, State state, Illustration illustration, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                state = passwordValidationTypeData.state;
            }
            if ((i3 & 2) != 0) {
                illustration = passwordValidationTypeData.icon;
            }
            if ((i3 & 4) != 0) {
                i = passwordValidationTypeData.iconTint;
            }
            if ((i3 & 8) != 0) {
                i2 = passwordValidationTypeData.labelColor;
            }
            return passwordValidationTypeData.copy(state, illustration, i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final State getState() {
            return this.state;
        }

        /* renamed from: component2, reason: from getter */
        public final Illustration getIcon() {
            return this.icon;
        }

        /* renamed from: component3, reason: from getter */
        public final int getIconTint() {
            return this.iconTint;
        }

        /* renamed from: component4, reason: from getter */
        public final int getLabelColor() {
            return this.labelColor;
        }

        public final PasswordValidationTypeData copy(State state, Illustration icon, int iconTint, int labelColor) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new PasswordValidationTypeData(state, icon, iconTint, labelColor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PasswordValidationTypeData)) {
                return false;
            }
            PasswordValidationTypeData passwordValidationTypeData = (PasswordValidationTypeData) other;
            return this.state == passwordValidationTypeData.state && Intrinsics.areEqual(this.icon, passwordValidationTypeData.icon) && this.iconTint == passwordValidationTypeData.iconTint && this.labelColor == passwordValidationTypeData.labelColor;
        }

        public int hashCode() {
            return (((((this.state.hashCode() * 31) + this.icon.hashCode()) * 31) + Integer.hashCode(this.iconTint)) * 31) + Integer.hashCode(this.labelColor);
        }

        public String toString() {
            return "PasswordValidationTypeData(state=" + this.state + ", icon=" + this.icon + ", iconTint=" + this.iconTint + ", labelColor=" + this.labelColor + ")";
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData$State;", "", "<init>", "(Ljava/lang/String;I)V", "EMPTY", "VALID", "NOT_VALID", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class State {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ State[] $VALUES;
            public static final State EMPTY = new State("EMPTY", 0);
            public static final State VALID = new State("VALID", 1);
            public static final State NOT_VALID = new State("NOT_VALID", 2);

            private static final /* synthetic */ State[] $values() {
                return new State[]{EMPTY, VALID, NOT_VALID};
            }

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            static {
                State[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private State(String str, int i) {
            }
        }

        public PasswordValidationTypeData(State state, Illustration icon, int i, int i2) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.state = state;
            this.icon = icon;
            this.iconTint = i;
            this.labelColor = i2;
        }

        public final Illustration getIcon() {
            return this.icon;
        }

        public final int getIconTint() {
            return this.iconTint;
        }

        public final int getLabelColor() {
            return this.labelColor;
        }

        public final State getState() {
            return this.state;
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;", "isValid", "", "showErrors", "(ZLjava/lang/Boolean;)Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final PasswordValidationTypeData get(boolean isValid, Boolean showErrors) {
                if (isValid) {
                    return new PasswordValidationTypeData(State.VALID, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("tick-02"))), R.color.InterfaceFeedbackPositiveStrong, R.color.TextLabelRegular);
                }
                if (Intrinsics.areEqual((Object) showErrors, (Object) true)) {
                    return new PasswordValidationTypeData(State.NOT_VALID, Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("cancel-01"))), R.color.InterfaceFeedbackNegativeStrong, R.color.TextLabelNegative);
                }
                return new PasswordValidationTypeData(State.EMPTY, Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.ic_signup_field_empty)), R.color.InterfaceNeutralStrong, R.color.TextLabelLight);
            }
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationData;", "", "fieldError", "", SentryEnvelopeItemHeader.JsonKeys.LENGTH, "Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;", "letters", "otherChars", "<init>", "(ZLcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;)V", "getFieldError", "()Z", "getLength", "()Lcom/moneyfarm/sections/signup/SignupViewModel$PasswordValidationTypeData;", "getLetters", "getOtherChars", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PasswordValidationData {
        public static final int $stable = 0;
        private final boolean fieldError;
        private final PasswordValidationTypeData length;
        private final PasswordValidationTypeData letters;
        private final PasswordValidationTypeData otherChars;

        public static /* synthetic */ PasswordValidationData copy$default(PasswordValidationData passwordValidationData, boolean z, PasswordValidationTypeData passwordValidationTypeData, PasswordValidationTypeData passwordValidationTypeData2, PasswordValidationTypeData passwordValidationTypeData3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = passwordValidationData.fieldError;
            }
            if ((i & 2) != 0) {
                passwordValidationTypeData = passwordValidationData.length;
            }
            if ((i & 4) != 0) {
                passwordValidationTypeData2 = passwordValidationData.letters;
            }
            if ((i & 8) != 0) {
                passwordValidationTypeData3 = passwordValidationData.otherChars;
            }
            return passwordValidationData.copy(z, passwordValidationTypeData, passwordValidationTypeData2, passwordValidationTypeData3);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getFieldError() {
            return this.fieldError;
        }

        /* renamed from: component2, reason: from getter */
        public final PasswordValidationTypeData getLength() {
            return this.length;
        }

        /* renamed from: component3, reason: from getter */
        public final PasswordValidationTypeData getLetters() {
            return this.letters;
        }

        /* renamed from: component4, reason: from getter */
        public final PasswordValidationTypeData getOtherChars() {
            return this.otherChars;
        }

        public final PasswordValidationData copy(boolean fieldError, PasswordValidationTypeData length, PasswordValidationTypeData letters, PasswordValidationTypeData otherChars) {
            Intrinsics.checkNotNullParameter(length, "length");
            Intrinsics.checkNotNullParameter(letters, "letters");
            Intrinsics.checkNotNullParameter(otherChars, "otherChars");
            return new PasswordValidationData(fieldError, length, letters, otherChars);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PasswordValidationData)) {
                return false;
            }
            PasswordValidationData passwordValidationData = (PasswordValidationData) other;
            return this.fieldError == passwordValidationData.fieldError && Intrinsics.areEqual(this.length, passwordValidationData.length) && Intrinsics.areEqual(this.letters, passwordValidationData.letters) && Intrinsics.areEqual(this.otherChars, passwordValidationData.otherChars);
        }

        public int hashCode() {
            return (((((Boolean.hashCode(this.fieldError) * 31) + this.length.hashCode()) * 31) + this.letters.hashCode()) * 31) + this.otherChars.hashCode();
        }

        public String toString() {
            return "PasswordValidationData(fieldError=" + this.fieldError + ", length=" + this.length + ", letters=" + this.letters + ", otherChars=" + this.otherChars + ")";
        }

        public PasswordValidationData(boolean z, PasswordValidationTypeData length, PasswordValidationTypeData letters, PasswordValidationTypeData otherChars) {
            Intrinsics.checkNotNullParameter(length, "length");
            Intrinsics.checkNotNullParameter(letters, "letters");
            Intrinsics.checkNotNullParameter(otherChars, "otherChars");
            this.fieldError = z;
            this.length = length;
            this.letters = letters;
            this.otherChars = otherChars;
        }

        public final boolean getFieldError() {
            return this.fieldError;
        }

        public final PasswordValidationTypeData getLength() {
            return this.length;
        }

        public final PasswordValidationTypeData getLetters() {
            return this.letters;
        }

        public final PasswordValidationTypeData getOtherChars() {
            return this.otherChars;
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketingData;", "", "accepted", "", "partial", "<init>", "(ZZ)V", "getAccepted", "()Z", "getPartial", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class MultiMarketingData {
        public static final int $stable = 0;
        private final boolean accepted;
        private final boolean partial;

        public static /* synthetic */ MultiMarketingData copy$default(MultiMarketingData multiMarketingData, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = multiMarketingData.accepted;
            }
            if ((i & 2) != 0) {
                z2 = multiMarketingData.partial;
            }
            return multiMarketingData.copy(z, z2);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getPartial() {
            return this.partial;
        }

        public final MultiMarketingData copy(boolean accepted, boolean partial) {
            return new MultiMarketingData(accepted, partial);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiMarketingData)) {
                return false;
            }
            MultiMarketingData multiMarketingData = (MultiMarketingData) other;
            return this.accepted == multiMarketingData.accepted && this.partial == multiMarketingData.partial;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.accepted) * 31) + Boolean.hashCode(this.partial);
        }

        public String toString() {
            return "MultiMarketingData(accepted=" + this.accepted + ", partial=" + this.partial + ")";
        }

        public MultiMarketingData(boolean z, boolean z2) {
            this.accepted = z;
            this.partial = z2;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        public final boolean getPartial() {
            return this.partial;
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$LinkClickData;", "", "link", "", "multiMarketing", "", "Lcom/moneyfarm/sections/signup/SignupViewModel$MultiMarketing;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getLink", "()Ljava/lang/String;", "getMultiMarketing", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class LinkClickData {
        public static final int $stable = 8;
        private final String link;
        private final List<MultiMarketing> multiMarketing;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LinkClickData copy$default(LinkClickData linkClickData, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = linkClickData.link;
            }
            if ((i & 2) != 0) {
                list = linkClickData.multiMarketing;
            }
            return linkClickData.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        public final List<MultiMarketing> component2() {
            return this.multiMarketing;
        }

        public final LinkClickData copy(String link, List<MultiMarketing> multiMarketing) {
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(multiMarketing, "multiMarketing");
            return new LinkClickData(link, multiMarketing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkClickData)) {
                return false;
            }
            LinkClickData linkClickData = (LinkClickData) other;
            return Intrinsics.areEqual(this.link, linkClickData.link) && Intrinsics.areEqual(this.multiMarketing, linkClickData.multiMarketing);
        }

        public int hashCode() {
            return (this.link.hashCode() * 31) + this.multiMarketing.hashCode();
        }

        public String toString() {
            return "LinkClickData(link=" + this.link + ", multiMarketing=" + this.multiMarketing + ")";
        }

        public LinkClickData(String link, List<MultiMarketing> multiMarketing) {
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(multiMarketing, "multiMarketing");
            this.link = link;
            this.multiMarketing = multiMarketing;
        }

        public final String getLink() {
            return this.link;
        }

        public final List<MultiMarketing> getMultiMarketing() {
            return this.multiMarketing;
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupData;", "", "journey", "", "intent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getJourney", "()Ljava/lang/String;", "getIntent", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class PreSignupData {
        public static final int $stable = 0;
        private final String intent;
        private final String journey;

        public static /* synthetic */ PreSignupData copy$default(PreSignupData preSignupData, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = preSignupData.journey;
            }
            if ((i & 2) != 0) {
                str2 = preSignupData.intent;
            }
            return preSignupData.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getJourney() {
            return this.journey;
        }

        /* renamed from: component2, reason: from getter */
        public final String getIntent() {
            return this.intent;
        }

        public final PreSignupData copy(String journey, String intent) {
            Intrinsics.checkNotNullParameter(journey, "journey");
            Intrinsics.checkNotNullParameter(intent, "intent");
            return new PreSignupData(journey, intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PreSignupData)) {
                return false;
            }
            PreSignupData preSignupData = (PreSignupData) other;
            return Intrinsics.areEqual(this.journey, preSignupData.journey) && Intrinsics.areEqual(this.intent, preSignupData.intent);
        }

        public int hashCode() {
            return (this.journey.hashCode() * 31) + this.intent.hashCode();
        }

        public String toString() {
            return "PreSignupData(journey=" + this.journey + ", intent=" + this.intent + ")";
        }

        public PreSignupData(String journey, String intent) {
            Intrinsics.checkNotNullParameter(journey, "journey");
            Intrinsics.checkNotNullParameter(intent, "intent");
            this.journey = journey;
            this.intent = intent;
        }

        public final String getIntent() {
            return this.intent;
        }

        public final String getJourney() {
            return this.journey;
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$ActionWrapper;", "", "navigation", "Landroidx/navigation/NavDirections;", "data", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupData;", "guidedJourney", "Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "<init>", "(Landroidx/navigation/NavDirections;Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupData;Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;)V", "getNavigation", "()Landroidx/navigation/NavDirections;", "getData", "()Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupData;", "getGuidedJourney", "()Lcom/moneyfarm/sections/guidedjourney/GuidedJourneyType;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private static final /* data */ class ActionWrapper {
        private final PreSignupData data;
        private final GuidedJourneyType guidedJourney;
        private final NavDirections navigation;

        public ActionWrapper() {
            this(null, null, null, 7, null);
        }

        public static /* synthetic */ ActionWrapper copy$default(ActionWrapper actionWrapper, NavDirections navDirections, PreSignupData preSignupData, GuidedJourneyType guidedJourneyType, int i, Object obj) {
            if ((i & 1) != 0) {
                navDirections = actionWrapper.navigation;
            }
            if ((i & 2) != 0) {
                preSignupData = actionWrapper.data;
            }
            if ((i & 4) != 0) {
                guidedJourneyType = actionWrapper.guidedJourney;
            }
            return actionWrapper.copy(navDirections, preSignupData, guidedJourneyType);
        }

        /* renamed from: component1, reason: from getter */
        public final NavDirections getNavigation() {
            return this.navigation;
        }

        /* renamed from: component2, reason: from getter */
        public final PreSignupData getData() {
            return this.data;
        }

        /* renamed from: component3, reason: from getter */
        public final GuidedJourneyType getGuidedJourney() {
            return this.guidedJourney;
        }

        public final ActionWrapper copy(NavDirections navigation, PreSignupData data, GuidedJourneyType guidedJourney) {
            return new ActionWrapper(navigation, data, guidedJourney);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionWrapper)) {
                return false;
            }
            ActionWrapper actionWrapper = (ActionWrapper) other;
            return Intrinsics.areEqual(this.navigation, actionWrapper.navigation) && Intrinsics.areEqual(this.data, actionWrapper.data) && Intrinsics.areEqual(this.guidedJourney, actionWrapper.guidedJourney);
        }

        public int hashCode() {
            NavDirections navDirections = this.navigation;
            int hashCode = (navDirections == null ? 0 : navDirections.hashCode()) * 31;
            PreSignupData preSignupData = this.data;
            int hashCode2 = (hashCode + (preSignupData == null ? 0 : preSignupData.hashCode())) * 31;
            GuidedJourneyType guidedJourneyType = this.guidedJourney;
            return hashCode2 + (guidedJourneyType != null ? guidedJourneyType.hashCode() : 0);
        }

        public String toString() {
            return "ActionWrapper(navigation=" + this.navigation + ", data=" + this.data + ", guidedJourney=" + this.guidedJourney + ")";
        }

        public ActionWrapper(NavDirections navDirections, PreSignupData preSignupData, GuidedJourneyType guidedJourneyType) {
            this.navigation = navDirections;
            this.data = preSignupData;
            this.guidedJourney = guidedJourneyType;
        }

        public /* synthetic */ ActionWrapper(NavDirections navDirections, PreSignupData preSignupData, GuidedJourneyType guidedJourneyType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : navDirections, (i & 2) != 0 ? null : preSignupData, (i & 4) != 0 ? null : guidedJourneyType);
        }

        public final PreSignupData getData() {
            return this.data;
        }

        public final GuidedJourneyType getGuidedJourney() {
            return this.guidedJourney;
        }

        public final NavDirections getNavigation() {
            return this.navigation;
        }
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer;", "", "PreSignupStart", "PreSignupManaged", "PreSignupShareInvesting", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer$PreSignupManaged;", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer$PreSignupShareInvesting;", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer$PreSignupStart;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface PreSignupGuidedJourneyProducer {

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer$PreSignupStart;", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStart implements PreSignupGuidedJourneyProducer {
            public static final int $stable = 0;
            public static final PreSignupStart INSTANCE = new PreSignupStart();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStart)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1625260919;
            }

            public String toString() {
                return "PreSignupStart";
            }

            private PreSignupStart() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer$PreSignupManaged;", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupManaged implements PreSignupGuidedJourneyProducer {
            public static final int $stable = 0;
            public static final PreSignupManaged INSTANCE = new PreSignupManaged();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupManaged)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -70166010;
            }

            public String toString() {
                return "PreSignupManaged";
            }

            private PreSignupManaged() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer$PreSignupShareInvesting;", "Lcom/moneyfarm/sections/signup/SignupViewModel$PreSignupGuidedJourneyProducer;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupShareInvesting implements PreSignupGuidedJourneyProducer {
            public static final int $stable = 0;
            public static final PreSignupShareInvesting INSTANCE = new PreSignupShareInvesting();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupShareInvesting)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 869217895;
            }

            public String toString() {
                return "PreSignupShareInvesting";
            }

            private PreSignupShareInvesting() {
            }
        }
    }

    public final int getToolbarPlatformIcon() {
        return getReadableAddress.getFlag(this.datamanager.getPlatform());
    }

    public final String getToolbarTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17021getSignUpCredentialsTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getFirstNameLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13049getAuthSignupFormFirstnameLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getFirstNameHint() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13048getAuthSignupFormFirstnameAssistiveTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getEmailLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13047getAuthSignupFormEmailLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getEmailHint() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13046getAuthSignupFormEmailAssistiveTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getPasswordLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13056getAuthSignupFormPasswordLabelJxLJQgU(), new MfSParam[0]);
    }

    public final String getPasswordHint() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13055getAuthSignupFormPasswordAssistiveTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getPasswordMinLengthLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13058getAuthSignupFormPasswordMinLengthJxLJQgU(), new MfSParam[0]);
    }

    public final String getPasswordLettersLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13057getAuthSignupFormPasswordLettersJxLJQgU(), new MfSParam[0]);
    }

    public final String getPasswordNumbersLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13059getAuthSignupFormPasswordNumbersJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep1InfoBarText() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13060getAuthSignupFormStep1InfoBarTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep1Title() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13062getAuthSignupFormStep1TitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep1Subtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13061getAuthSignupFormStep1SubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep1CTA() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep2InfoBarText() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13063getAuthSignupFormStep2InfoBarTextJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep2Title() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13065getAuthSignupFormStep2TitleJxLJQgU(), new MfSParam(MfSParam.Key.FirstName.INSTANCE, this.mFirstName));
    }

    public final String getStep2Subtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13064getAuthSignupFormStep2SubtitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getStep2CTA() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17015getSignUpCredentialsCtaCreateAccountJxLJQgU(), new MfSParam[0]);
    }

    public final String getConfirmationAlertTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17014getSignUpCredentialsConfirmAlertTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getConfirmationAlertMessage() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17013getSignUpCredentialsConfirmAlertMessageJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(getReadableAddress.getLabel(this.datamanager.getPlatform()), new MfSParam[0])));
    }

    public final String getConfirmationAlertCTAConfirm() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13899getGenericCtaConfirmJxLJQgU(), new MfSParam[0]);
    }

    public final String getConfirmationAlertCTACancel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]);
    }

    public final String getSuspiciousSignupError() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13658getErrorsRecaptchaSuspiciousSignupJxLJQgU(), new MfSParam[0]);
    }

    public final String getEmailValidationFailedError() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13657getErrorsEmailValidationFailedJxLJQgU(), new MfSParam[0]);
    }

    public final String getMReferralCode() {
        return this.mReferralCode;
    }

    public final void setMReferralCode(String str) {
        this.mReferralCode = str;
    }

    public final Boolean getMShowFirstNameErrors() {
        return this.mShowFirstNameErrors;
    }

    public final void setMShowFirstNameErrors(Boolean bool) {
        this.mShowFirstNameErrors = bool;
    }

    public final Boolean getMShowEmailErrors() {
        return this.mShowEmailErrors;
    }

    public final void setMShowEmailErrors(Boolean bool) {
        this.mShowEmailErrors = bool;
    }

    public final String getMLastAlreadyRegisteredEmail() {
        return this.mLastAlreadyRegisteredEmail;
    }

    public final void setMLastAlreadyRegisteredEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mLastAlreadyRegisteredEmail = str;
    }

    public final Boolean getMShowPasswordErrors() {
        return this.mShowPasswordErrors;
    }

    public final void setMShowPasswordErrors(Boolean bool) {
        this.mShowPasswordErrors = bool;
    }

    public final List<MultiMarketing> getMMultiMarketing() {
        return this.mMultiMarketing;
    }

    public final LiveData<ReferralCodeData> getReferralCodeLiveData() {
        return this.referralCodeLiveData;
    }

    public final LiveData<String> getFirstNameValidationLiveData() {
        return this.firstNameValidationLiveData;
    }

    public final LiveData<String> getEmailValidationLiveData() {
        return this.emailValidationLiveData;
    }

    public final LiveData<PasswordValidationData> getPasswordValidationLiveData() {
        return this.passwordValidationLiveData;
    }

    public final LiveData<MultiMarketingData> getMultiMarketingLiveData() {
        return this.multiMarketingLiveData;
    }

    public final LiveData<Boolean> getStep1CTAEnabledLiveData() {
        return this.step1CTAEnabledLiveData;
    }

    public final LiveData<Boolean> getStep2CTAEnabledLiveData() {
        return this.step2CTAEnabledLiveData;
    }

    public final LiveData<Boolean> getStep1NavigateNextLiveData() {
        return this.step1NavigateNextLiveData;
    }

    public final LiveData<Boolean> getStep2NavigateNextLiveData() {
        return this.step2NavigateNextLiveData;
    }

    public final LiveData<LiveDataResult<List<Auth0Authenticator>>> getSignUpLiveData() {
        return this.signUpLiveData;
    }

    public final LiveData<Boolean> getLoginClickLiveData() {
        return this.loginClickLiveData;
    }

    public final LiveData<LinkClickData> getLinkClickLiveData() {
        return this.linkClickLiveData;
    }

    public final Flow<NavDirections> getPreSignupNavigationFlow() {
        return this.preSignupNavigationFlow;
    }

    public final Flow<PreSignupData> getPreSignupDataFlow() {
        return this.preSignupDataFlow;
    }

    public final Flow<GuidedJourneyType> getPreSignupGuidedJourneyFlow() {
        return this.preSignupGuidedJourneyFlow;
    }

    public final Flow<Unit> getRestartSignupFlow() {
        return this.restartSignupFlow;
    }

    public final void setFirstName(String firstName) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        this.mFirstName = firstName;
        if (firstName.length() > 0 && this.mShowFirstNameErrors == null) {
            this.mShowFirstNameErrors = false;
        }
        checkFirstName();
        checkCTA(SignupStep.STEP_1);
    }

    /* renamed from: getFirstName, reason: from getter */
    public final String getMFirstName() {
        return this.mFirstName;
    }

    private final boolean checkFirstName() {
        boolean isBlank = StringsKt.isBlank(this.mFirstName);
        boolean z = !isBlank;
        this.mFirstNameValidationLiveData.setValue((isBlank && Intrinsics.areEqual((Object) this.mShowFirstNameErrors, (Object) true)) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new MfSParam[0]) : "");
        return z;
    }

    public final void onFirstNameFocusChange(boolean hasFocus) {
        Boolean bool = this.mShowFirstNameErrors;
        if (bool == null || bool.booleanValue() || hasFocus) {
            return;
        }
        this.mShowFirstNameErrors = true;
        checkFirstName();
    }

    public final void setEmail(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.mEmail = email;
        if (email.length() > 0 && this.mShowEmailErrors == null) {
            this.mShowEmailErrors = false;
        }
        checkEmail();
        checkCTA(SignupStep.STEP_1);
    }

    /* renamed from: getEmail, reason: from getter */
    public final String getMEmail() {
        return this.mEmail;
    }

    private final boolean checkEmail() {
        String m12700smithersCeaDx_A;
        boolean isValidEmail = MfStringUtils.INSTANCE.isValidEmail(this.mEmail);
        MutableLiveData<String> mutableLiveData = this.mEmailValidationLiveData;
        if (!isValidEmail && Intrinsics.areEqual((Object) this.mShowEmailErrors, (Object) true)) {
            if (this.mEmail.length() == 0) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13925getGenericWarningRequiredJxLJQgU(), new MfSParam[0]);
            } else {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17022getSignUpCredentialsValidationEmailNotValidJxLJQgU(), new MfSParam[0]);
            }
        } else {
            m12700smithersCeaDx_A = (isValidEmail && Intrinsics.areEqual(this.mLastAlreadyRegisteredEmail, this.mEmail) && Intrinsics.areEqual((Object) this.mShowEmailErrors, (Object) true)) ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17017getSignUpCredentialsErrorExistingAccountJxLJQgU(), new MfSParam[0]) : "";
        }
        mutableLiveData.setValue(m12700smithersCeaDx_A);
        return isValidEmail;
    }

    public final void onEmailFocusChange(boolean hasFocus) {
        Boolean bool = this.mShowEmailErrors;
        if (bool == null || bool.booleanValue() || hasFocus) {
            return;
        }
        this.mShowEmailErrors = true;
        checkEmail();
    }

    public final void setPassword(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.mPassword = password;
        if (password.length() > 0 && this.mShowPasswordErrors == null) {
            this.mShowPasswordErrors = false;
        }
        checkPassword();
        checkCTA(SignupStep.STEP_2);
    }

    /* renamed from: getPassword, reason: from getter */
    public final String getMPassword() {
        return this.mPassword;
    }

    private final boolean checkPassword() {
        boolean z;
        PasswordValidationTypeData passwordValidationTypeData = PasswordValidationTypeData.INSTANCE.get(!isPasswordTooShort(this.mPassword), this.mShowPasswordErrors);
        PasswordValidationTypeData passwordValidationTypeData2 = PasswordValidationTypeData.INSTANCE.get(MfStringUtils.INSTANCE.containsLettersLowercase(this.mPassword) && MfStringUtils.INSTANCE.containsLettersUppercase(this.mPassword), this.mShowPasswordErrors);
        PasswordValidationTypeData passwordValidationTypeData3 = PasswordValidationTypeData.INSTANCE.get(MfStringUtils.INSTANCE.containsDigits(this.mPassword) && MfStringUtils.INSTANCE.containsSymbols(this.mPassword), this.mShowPasswordErrors);
        List listOf = CollectionsKt.listOf((Object[]) new PasswordValidationTypeData[]{passwordValidationTypeData, passwordValidationTypeData2, passwordValidationTypeData3});
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            Iterator it = listOf.iterator();
            while (it.hasNext()) {
                if (((PasswordValidationTypeData) it.next()).getState() != PasswordValidationTypeData.State.VALID) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        this.mPasswordValidationLiveData.setValue(new PasswordValidationData(!z && Intrinsics.areEqual((Object) this.mShowPasswordErrors, (Object) true), passwordValidationTypeData, passwordValidationTypeData2, passwordValidationTypeData3));
        return z;
    }

    public final boolean isPasswordTooShort(String password) {
        return (password != null ? password.length() : 0) < 8;
    }

    public final void onPasswordFocusChange(boolean hasFocus) {
        Boolean bool = this.mShowPasswordErrors;
        if (bool == null || bool.booleanValue() || hasFocus) {
            return;
        }
        this.mShowPasswordErrors = true;
        checkPassword();
    }

    private final boolean checkTermsAndConditions() {
        for (MultiMarketing multiMarketing : this.mMultiMarketing) {
            if (multiMarketing.getType() == MultiMarketing.Type.Terms) {
                if (!multiMarketing.getAccepted()) {
                    return false;
                }
                for (MultiMarketing multiMarketing2 : this.mMultiMarketing) {
                    if (multiMarketing2.getType() == MultiMarketing.Type.PrivacyPolicy) {
                        return multiMarketing2.getAccepted();
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final void onTermsAndConditionsClick() {
        boolean z;
        List<MultiMarketing> list = this.mMultiMarketing;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((MultiMarketing) it.next()).getAccepted()) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        boolean z2 = !z;
        Iterator<T> it2 = this.mMultiMarketing.iterator();
        while (it2.hasNext()) {
            ((MultiMarketing) it2.next()).setAccepted(z2);
        }
        updateTermsAndConditions();
    }

    public final void onTermsAndConditionsCheckedChange(boolean checked) {
        Iterator<T> it = this.mMultiMarketing.iterator();
        while (it.hasNext()) {
            ((MultiMarketing) it.next()).setAccepted(checked);
        }
        updateTermsAndConditions();
    }

    public final void updateTermsAndConditions() {
        MultiMarketingData multiMarketingData;
        MutableLiveData<MultiMarketingData> mutableLiveData = this.mMultiMarketingLiveData;
        List<MultiMarketing> list = this.mMultiMarketing;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!((MultiMarketing) it.next()).getAccepted()) {
                    List<MultiMarketing> list2 = this.mMultiMarketing;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (((MultiMarketing) it2.next()).getAccepted()) {
                                multiMarketingData = new MultiMarketingData(true, true);
                                break;
                            }
                        }
                    }
                    multiMarketingData = new MultiMarketingData(false, false);
                    mutableLiveData.setValue(multiMarketingData);
                    checkCTA(SignupStep.STEP_2);
                }
            }
        }
        multiMarketingData = new MultiMarketingData(true, false);
        mutableLiveData.setValue(multiMarketingData);
        checkCTA(SignupStep.STEP_2);
    }

    private final void checkCTA(SignupStep step) {
        int i = WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        boolean z = false;
        if (i == 1) {
            MutableLiveData<Boolean> mutableLiveData = this.mStep1CTAEnabledLiveData;
            if (!StringsKt.isBlank(this.mFirstName) && !StringsKt.isBlank(this.mEmail) && !Intrinsics.areEqual(this.mEmail, this.mLastAlreadyRegisteredEmail)) {
                z = true;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        MutableLiveData<Boolean> mutableLiveData2 = this.mStep2CTAEnabledLiveData;
        if (!StringsKt.isBlank(this.mPassword) && checkTermsAndConditions()) {
            z = true;
        }
        mutableLiveData2.setValue(Boolean.valueOf(z));
    }

    public final void onCTAClick(SignupStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        boolean z = false;
        if (i == 1) {
            this.mShowFirstNameErrors = true;
            this.mShowEmailErrors = true;
            boolean checkFirstName = checkFirstName();
            boolean checkEmail = checkEmail();
            MutableLiveData<Boolean> mutableLiveData = this.mStep1NavigateNextLiveData;
            if (checkFirstName && checkEmail) {
                z = true;
            }
            mutableLiveData.setValue(Boolean.valueOf(z));
            return;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        this.mShowPasswordErrors = true;
        boolean checkPassword = checkPassword();
        boolean checkTermsAndConditions = checkTermsAndConditions();
        MutableLiveData<Boolean> mutableLiveData2 = this.mStep2NavigateNextLiveData;
        if (checkPassword && checkTermsAndConditions) {
            z = true;
        }
        mutableLiveData2.setValue(Boolean.valueOf(z));
    }

    public final void consumeCTAClick(SignupStep step) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(step, "step");
        int i = WhenMappings.$EnumSwitchMapping$0[step.ordinal()];
        if (i == 1) {
            mutableLiveData = this.mStep1NavigateNextLiveData;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mutableLiveData = this.mStep2NavigateNextLiveData;
        }
        mutableLiveData.setValue(false);
    }

    public final void consumeSignUpClick() {
        this.mSignUpLiveData.setValue(null);
    }

    public final void setupLoginLink(TextView loginTextView) {
        Intrinsics.checkNotNullParameter(loginTextView, "loginTextView");
        final String string = loginTextView.getContext().getString(com.moneyfarm.R.string.string_replace_sign_in);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LinkSimple.INSTANCE.setupLinks(loginTextView, LinkStyle.Normal, MfS.INSTANCE.m12701smithersHtmlCeaDx_A(MfSSmithersKey.INSTANCE.m17019getSignUpCredentialsSignInJxLJQgU(), new Pair[]{TuplesKt.to(string, new MfSParam(MfSParam.Key.SignInLink.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17020getSignUpCredentialsSignInCtaJxLJQgU(), new MfSParam[0])))}), new Function1() { // from class: com.moneyfarm.sections.signup.SignupViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupViewModel.setupLoginLink$lambda$14(string, this, (String) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupLoginLink$lambda$14(String str, SignupViewModel signupViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(str, it)) {
            signupViewModel.mLoginClickLiveData.setValue(true);
        }
        return Unit.INSTANCE;
    }

    public final void consumeLoginClick() {
        this.mLoginClickLiveData.setValue(false);
    }

    public final void setupTermsAndConditionsLink(TextView termAndConditionsTextView) {
        Intrinsics.checkNotNullParameter(termAndConditionsTextView, "termAndConditionsTextView");
        termAndConditionsTextView.setVisibility(0);
        LinkSimple.INSTANCE.setupLinks(termAndConditionsTextView, LinkStyle.Small, MfS.INSTANCE.m12701smithersHtmlCeaDx_A(MfSSmithersKey.INSTANCE.m13050getAuthSignupFormMultimarketingJxLJQgU(), new Pair[]{TuplesKt.to(MultiMarketing.INSTANCE.getLinkPHTerms$app_playStoreRelease(), new MfSParam(MfSParam.Key.TermsLink.INSTANCE, (String) null)), TuplesKt.to(MultiMarketing.INSTANCE.getLinkPHPrivacy$app_playStoreRelease(), new MfSParam(MfSParam.Key.PrivacyPolicyLink.INSTANCE, (String) null))}), new Function1() { // from class: com.moneyfarm.sections.signup.SignupViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupViewModel.setupTermsAndConditionsLink$lambda$15(SignupViewModel.this, (String) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupTermsAndConditionsLink$lambda$15(SignupViewModel signupViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        signupViewModel.onLinkClick(it);
        return Unit.INSTANCE;
    }

    public final void setupMultiMarketingLink(TextView multiMarketingTextView) {
        Intrinsics.checkNotNullParameter(multiMarketingTextView, "multiMarketingTextView");
        LinkSimple.INSTANCE.setupLinks(multiMarketingTextView, LinkStyle.Small, MfS.INSTANCE.m12701smithersHtmlCeaDx_A(MfSSmithersKey.INSTANCE.m13051getAuthSignupFormMultimarketingFooterJxLJQgU(), new Pair[]{TuplesKt.to(MultiMarketing.INSTANCE.getLinkPHChevron$app_playStoreRelease(), new MfSParam(MfSParam.Key.Chevron.INSTANCE, (String) null))}), new Function1() { // from class: com.moneyfarm.sections.signup.SignupViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = SignupViewModel.setupMultiMarketingLink$lambda$16(SignupViewModel.this, (String) obj);
                return unit;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupMultiMarketingLink$lambda$16(SignupViewModel signupViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        signupViewModel.onLinkClick(it);
        return Unit.INSTANCE;
    }

    public final void resetMultiMarketingLocalizedParams() {
        Iterator<T> it = this.mMultiMarketing.iterator();
        while (it.hasNext()) {
            for (Pair<String, MfSParam> pair : ((MultiMarketing) it.next()).getType().getParams()) {
                pair.getSecond().replaceValue(null);
            }
        }
    }

    private final void onLinkClick(String link) {
        this.mLinkClickLiveData.setValue(new LinkClickData(link, this.mMultiMarketing));
    }

    public final void consumeLinkClick() {
        this.mLinkClickLiveData.setValue(new LinkClickData("", this.mMultiMarketing));
    }

    public final void refreshReferralCode() {
        String referralCode = this.authorizationViewModel.getReferralCode();
        if (referralCode != null) {
            onReferralCodeCheckResponse(new LiveDataResult.Loading(false, null, 3, null));
            if (BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SignupViewModel$refreshReferralCode$1$1(this, referralCode, null), 3, null) != null) {
                return;
            }
        }
        this.mReferralCodeLiveData.setValue(null);
        Unit unit = Unit.INSTANCE;
    }

    public final void onReferralCodeCheckResponse(LiveDataResult<PromoState> response) {
        String str;
        Triple triple;
        String str2;
        String message;
        Triple triple2;
        Intrinsics.checkNotNullParameter(response, "response");
        MutableLiveData<ReferralCodeData> mutableLiveData = this.mReferralCodeLiveData;
        str = "";
        if (response instanceof LiveDataResult.Loading) {
            triple2 = new Triple(NotificationType.Loader.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17034getSignUpReferralNotificationLoadingTitleJxLJQgU(), new MfSParam[0]), "");
        } else {
            if (response instanceof LiveDataResult.Success) {
                PromoState promoState = (PromoState) ((LiveDataResult.Success) response).getData();
                if (promoState instanceof PromoState.NotValid) {
                    PromoState.NotValid notValid = (PromoState.NotValid) promoState;
                    triple = new Triple(NotificationType.Warning.INSTANCE, notValid.getTitle(), notValid.getMarkdown());
                    this.mReferralCode = null;
                } else {
                    if (!(promoState instanceof PromoState.Valid)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    PromoState.Valid valid = (PromoState.Valid) promoState;
                    int i = WhenMappings.$EnumSwitchMapping$1[valid.getType().ordinal()];
                    if (i == 1) {
                        triple = new Triple(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17036getSignUpReferralNotificationValidMgmTitleJxLJQgU(), new MfSParam(MfSParam.Key.Code.INSTANCE, valid.getCode())), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17035getSignUpReferralNotificationValidMgmMarkdownJxLJQgU(), new MfSParam(MfSParam.Key.Code.INSTANCE, valid.getCode())));
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        triple = new Triple(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17038getSignUpReferralNotificationValidOtherTitleJxLJQgU(), new MfSParam(MfSParam.Key.Code.INSTANCE, valid.getCode())), valid.getDescription());
                    }
                    this.mReferralCode = valid.getCode();
                }
            } else if (response instanceof LiveDataResult.ErrorException) {
                NotificationType.Error error = NotificationType.Error.INSTANCE;
                LiveDataResult.ErrorException errorException = (LiveDataResult.ErrorException) response;
                Throwable err = errorException.getErr();
                if (err == null || (str2 = err.getMessage()) == null) {
                    str2 = "";
                }
                Throwable err2 = errorException.getErr();
                if (err2 != null && (message = err2.getMessage()) != null) {
                    str = message;
                }
                triple = new Triple(error, str2, str);
                this.mReferralCode = null;
            } else {
                if (!(response instanceof LiveDataResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                NotificationType.Error error2 = NotificationType.Error.INSTANCE;
                LiveDataResult.Failure failure = (LiveDataResult.Failure) response;
                String message2 = failure.getErr().getCause().getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                String message3 = failure.getErr().getCause().getMessage();
                triple = new Triple(error2, message2, message3 != null ? message3 : "");
                this.mReferralCode = null;
            }
            triple2 = triple;
        }
        mutableLiveData.setValue(new ReferralCodeData((NotificationType) triple2.getFirst(), (String) triple2.getSecond(), (String) triple2.getThird()));
    }

    public final void clearReferralCode() {
        this.datamanager.clearReferralCode();
    }

    public static /* synthetic */ void signUp$default(SignupViewModel signupViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        signupViewModel.signUp(str, str2);
    }

    public final void signUp(String journey, String intent) {
        this.trackers.reset();
        this.featureProviders.reset();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SignupViewModel$signUp$1(this, journey, intent, null), 3, null);
    }

    public final void onSignUpResponse(LiveDataResult<List<Auth0Authenticator>> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (response instanceof LiveDataResult.Success) {
            this.preferencesManager.setJustSignedUp();
            clearReferralCode();
        } else if ((response instanceof LiveDataResult.Failure) && (((LiveDataResult.Failure) response).getErr() instanceof MfErrorEntity.AlreadyRegistered)) {
            this.mLastAlreadyRegisteredEmail = this.mEmail;
            checkEmail();
        }
        this.mSignUpLiveData.setValue(response);
    }

    public final boolean shouldPromptForPasscodeSetup() {
        return this.authorizationViewModel.shouldPromptForPasscodeSetup();
    }

    public final boolean shouldPromptForNotificationsPermission() {
        return this.authorizationViewModel.shouldPromptForNotificationsPermission();
    }

    public final boolean isMFASignupEnabled() {
        return FeatureProviders.INSTANCE.isEnabled(new Feature.MFASignupSmsEnrollment());
    }

    public static /* synthetic */ AppRoute.RouteTo getLandingRoute$default(SignupViewModel signupViewModel, String str, String str2, AppRoute.RouteTo routeTo, int i, Object obj) {
        if ((i & 4) != 0) {
            routeTo = new AppRoute.RouteToExplore(false, 1, null);
        }
        return signupViewModel.getLandingRoute(str, str2, routeTo);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x00b3. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x01ac. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x0254. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x027f  */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.moneyfarm.router.AppRoute$RouteTo] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AppRoute.RouteTo getLandingRoute(String intent, String journey, AppRoute.RouteTo defaultRouteTo) {
        ProductIntroType productIntroType;
        ProductIntroType productIntroType2;
        PlatformEntity platformEntity = this.datamanager.getPlatformEntity();
        Feature.OnboardingJourneyLanding.Journey parse = Feature.OnboardingJourneyLanding.Journey.INSTANCE.parse(journey, platformEntity);
        if (parse != null) {
            Feature.OnboardingJourneyLanding.Landing landing = (Feature.OnboardingJourneyLanding.Landing) FeatureProviders.INSTANCE.getBehaviourValueOrNull(new Feature.OnboardingJourneyLanding(Feature.OnboardingJourneyLanding.Intent.INSTANCE.parse(intent), parse), Reflection.getOrCreateKotlinClass(Feature.OnboardingJourneyLanding.Landing.class));
            int i = landing == null ? -1 : WhenMappings.$EnumSwitchMapping$3[landing.ordinal()];
            ?? r5 = 0;
            AppRoute.RouteToDiscoverXOProduct routeToDiscoverXOProduct = null;
            r5 = 0;
            AppRoute.RouteToExploreCustomHeader routeToExploreCustomHeader = null;
            if (i != -1) {
                int i2 = 1;
                if (i != 1) {
                    boolean z = false;
                    if (i == 2) {
                        r5 = new AppRoute.RouteToExplore(z, i2, r5);
                    } else if (i == 3) {
                        switch (WhenMappings.$EnumSwitchMapping$2[parse.ordinal()]) {
                            case 15:
                                routeToExploreCustomHeader = new AppRoute.RouteToExploreCustomHeader(new ExploreCustomHeaderRow(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13715getExplorePageJourneyHeroTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13714getExplorePageJourneyHeroSubtitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13717getExplorePageLiquiHeroTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13716getExplorePageLiquiHeroSubtitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13918getGenericOrJxLJQgU(), new MfSParam[0]), new UiModelCta(ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13712getExplorePageJourneyHeroCtaJxLJQgU(), new MfSParam[0]), new ExploreViewModel.ExploreAction.NavigateToLiquidityPlusStories(platformEntity)), new UiModelCta(ButtonSimple.Style.Secondary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13713getExplorePageJourneyHeroSecondaryCtaJxLJQgU(), new MfSParam[0]), ExploreViewModel.ExploreAction.NavigateToExplore.INSTANCE), com.moneyfarm.R.drawable.interest_illustration_liquidity_plus));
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
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 16:
                            case 17:
                                r5 = routeToExploreCustomHeader;
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    } else if (i == 4) {
                        switch (WhenMappings.$EnumSwitchMapping$2[parse.ordinal()]) {
                            case 1:
                                r5 = new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ManagedPortfolios);
                                break;
                            case 2:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA, null, null, null, 14, null);
                                break;
                            case 3:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA, null, null, null, 14, null);
                                break;
                            case 4:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_CASH, null, null, null, 14, null);
                                break;
                            case 5:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.JISA, null, null, null, 14, null);
                                break;
                            case 6:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.PIP, null, null, null, 14, null);
                                break;
                            case 7:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, null, null, null, 14, null);
                                break;
                            case 8:
                                r5 = new AppRoute.RouteToProductList(AppRoute.RouteToProductList.Variant.ShareInvesting);
                                break;
                            case 9:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_XO, null, null, null, 14, null);
                                break;
                            case 10:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_ADVICE_AND_EXECUTION, null, null, null, 14, null);
                                break;
                            case 11:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.GIA_XO, null, null, null, 14, null);
                                break;
                            case 12:
                                r5 = new AppRoute.RouteToNewProductIntroPage(ProductIntroType.ISA_XO, null, null, null, 14, null);
                                break;
                            case 13:
                                r5 = new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.FindCheckAndTransfer);
                                break;
                            case 14:
                            case 15:
                            case 16:
                                break;
                            case 17:
                                r5 = new AppRoute.RouteToRecurringPlan(ProductEntity.GiaExecutionOnly.getKey());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        int i3 = WhenMappings.$EnumSwitchMapping$2[parse.ordinal()];
                        if (i3 == 9) {
                            routeToDiscoverXOProduct = new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Gia, null, null, 2, null);
                        } else if (i3 == 17) {
                            routeToDiscoverXOProduct = new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Gia, null, XODiscoveryRootArgs.LaunchMode.RecurringPlanInstrumentSelection.INSTANCE, 2, null);
                        } else if (i3 == 11) {
                            routeToDiscoverXOProduct = new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Gia, null, null, 2, null);
                        } else if (i3 == 12) {
                            routeToDiscoverXOProduct = new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Isa, null, null, 2, null);
                        }
                        r5 = routeToDiscoverXOProduct;
                    }
                } else {
                    switch (WhenMappings.$EnumSwitchMapping$2[parse.ordinal()]) {
                        case 1:
                        case 8:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                            productIntroType = null;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 2:
                            productIntroType2 = ProductIntroType.GIA;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 3:
                            productIntroType2 = ProductIntroType.ISA;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 4:
                            productIntroType2 = ProductIntroType.ISA_CASH;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 5:
                            productIntroType2 = ProductIntroType.JISA;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 6:
                            productIntroType2 = ProductIntroType.PIP;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 7:
                            productIntroType2 = ProductIntroType.SIPP;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 9:
                            productIntroType2 = ProductIntroType.GIA_XO;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 10:
                            productIntroType2 = ProductIntroType.GIA_ADVICE_AND_EXECUTION;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 11:
                            productIntroType2 = ProductIntroType.GIA_XO;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        case 12:
                            productIntroType2 = ProductIntroType.ISA_XO;
                            productIntroType = productIntroType2;
                            r5 = productIntroType != null ? new AppRoute.RouteToNewProductIntroPage(productIntroType, AppRoute.RouteToNewProductIntroPage.LaunchMode.ForceApplicationCreation, null, null, 12, null) : null;
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if (r5 != 0) {
                return r5;
            }
        }
        return defaultRouteTo;
    }

    public final boolean restartSignup() {
        if (this.signupDataPlatform == this.datamanager.getPlatformEntity()) {
            return false;
        }
        this.signupDataPlatform = this.datamanager.getPlatformEntity();
        this.restartSignupChannel.mo9388trySendJP2dKIU(Unit.INSTANCE);
        resetGuidedJourneyPreSignupRoute();
        return true;
    }

    public final PreSignupScreenUiModel getPreSignupStartData() {
        PreSignupEntryUiModel preSignupEntryUiModel;
        int i;
        int i2;
        HugeIcons icon;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17051getSignupDisambiguationJourneyPageTitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17050getSignupDisambiguationJourneyPageSubtitleJxLJQgU(), new MfSParam[0]);
        PreSignupEntryUiModel[] preSignupEntryUiModelArr = new PreSignupEntryUiModel[4];
        int i3 = WhenMappings.$EnumSwitchMapping$4[this.datamanager.getPlatformEntity().ordinal()];
        if (i3 == 1) {
            i = 2;
            i2 = 1;
            preSignupEntryUiModel = new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("coins-01"))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17043getSignupDisambiguationJourneyPageChoicesIsaCashTitleJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17042getSignupDisambiguationJourneyPageChoicesIsaCashSubtitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf(Companion.Tags.INSTANCE.m20869new()), SignUpAction.PreSignupStartToPreSignupIsaCash.INSTANCE);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            preSignupEntryUiModel = new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("calendar-add-01"))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17047xd31e1fcf(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17046x6d78034d(), new MfSParam[0]), CollectionsKt.listOf(Companion.Tags.INSTANCE.newInfo()), SignUpAction.PreSignupStartToPreSignupRecurringPlan.INSTANCE);
            i = 2;
            i2 = 1;
        }
        preSignupEntryUiModelArr[0] = preSignupEntryUiModel;
        preSignupEntryUiModelArr[i2] = new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("user-account"))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17041x31c109e9(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17040x5e00aaf3(), new MfSParam[0]), null, SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE, 8, null);
        preSignupEntryUiModelArr[i] = new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(HugeIcons.INSTANCE.getIcon("preference-horizontal"))), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17049x7d35eff9(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17048x56a14ae3(), new MfSParam[0]), null, SignUpAction.PreSignupStartToPreSignupShareInvesting.INSTANCE, 8, null);
        int i4 = WhenMappings.$EnumSwitchMapping$4[this.datamanager.getPlatformEntity().ordinal()];
        if (i4 == i2) {
            icon = HugeIcons.INSTANCE.getIcon("telegram");
        } else {
            if (i4 != i) {
                throw new NoWhenBranchMatchedException();
            }
            icon = HugeIcons.INSTANCE.getIcon("hourglass");
        }
        preSignupEntryUiModelArr[3] = new PreSignupEntryUiModel(Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(icon)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17045getSignupDisambiguationJourneyPageChoicesPensionTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17044getSignupDisambiguationJourneyPageChoicesPensionSubtitleJxLJQgU(), new MfSParam[0]), null, SignUpAction.PreSignupStartToPreSignupPension.INSTANCE, 8, null);
        return new PreSignupScreenUiModel(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, CollectionsKt.listOfNotNull((Object[]) preSignupEntryUiModelArr), CollectionsKt.listOf(getPreSignupGuidedJourneyEntryPoint(SignUpAction.PreSignupStartToPreSignupGuidedJourney.INSTANCE)));
    }

    public final PreSignupScreenUiModel getPreSignupManagedData() {
        return new PreSignupScreenUiModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17051getSignupDisambiguationJourneyPageTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17050getSignupDisambiguationJourneyPageSubtitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new PreSignupEntryUiModel[]{new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.product_illustration_isa_small)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13304xb1facb1e(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13303x29fa10c2(), new MfSParam[0]), CollectionsKt.listOf(Companion.Tags.INSTANCE.taxEfficiency()), SignUpAction.PreSignupManagedToIsa.INSTANCE), new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.product_illustration_pension_small)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13312x84be3071(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13311x9a82ebd5(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new Tag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.retirement()}), SignUpAction.PreSignupManagedToSipp.INSTANCE), new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.product_illustration_jisa_small)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13306x8058d0da(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13305x9213d97e(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new Tag[]{Companion.Tags.INSTANCE.taxEfficiency(), Companion.Tags.INSTANCE.succession()}), SignUpAction.PreSignupManagedToJisa.INSTANCE), new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.product_illustration_gia_small)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13302x6c44e8d6(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13301x9ef5047a(), new MfSParam[0]), CollectionsKt.listOf(Companion.Tags.INSTANCE.unlimitedContribution()), SignUpAction.PreSignupManagedToGia.INSTANCE)}), CollectionsKt.listOf(getPreSignupGuidedJourneyEntryPoint(SignUpAction.PreSignupManagedToPreSignupGuidedJourney.INSTANCE)));
    }

    public final PreSignupScreenUiModel getPreSignupShareInvestingData() {
        return new PreSignupScreenUiModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17051getSignupDisambiguationJourneyPageTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17050getSignupDisambiguationJourneyPageSubtitleJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new PreSignupEntryUiModel[]{new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.product_illustration_isa_small)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13316getCreatePortfolioPortfolioChoiceShareInvestingISATitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13315x474ccecc(), new MfSParam[0]), CollectionsKt.listOf(Companion.Tags.INSTANCE.taxEfficiency()), SignUpAction.PreSignupShareInvestingToIsa.INSTANCE), new PreSignupEntryUiModel(Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(com.moneyfarm.R.drawable.product_illustration_gia_small)), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13314getCreatePortfolioPortfolioChoiceShareInvestingGIATitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13313xbc47c284(), new MfSParam[0]), CollectionsKt.listOf(Companion.Tags.INSTANCE.unlimitedContribution()), SignUpAction.PreSignupShareInvestingToGia.INSTANCE)}), CollectionsKt.listOf(getPreSignupGuidedJourneyEntryPoint(SignUpAction.PreSignupShareInvestingToPreSignupGuidedJourney.INSTANCE)));
    }

    public final void onAction(UiModelCta.Action action) {
        ActionWrapper actionWrapper;
        ActionWrapper actionWrapper2;
        ActionWrapper actionWrapper3;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(action instanceof SignUpAction)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        PlatformEntity platformEntity = this.datamanager.getPlatformEntity();
        SignUpAction signUpAction = (SignUpAction) action;
        if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupStartToPreSignupManaged.INSTANCE)) {
            int i = WhenMappings.$EnumSwitchMapping$4[platformEntity.ordinal()];
            if (i == 1) {
                actionWrapper3 = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupManagedGB(), null, null, 6, null);
                actionWrapper = actionWrapper3;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                actionWrapper = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupManagedIT(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisGia.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            }
        } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupStartToPreSignupShareInvesting.INSTANCE)) {
            int i2 = WhenMappings.$EnumSwitchMapping$4[platformEntity.ordinal()];
            if (i2 == 1) {
                actionWrapper3 = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupShareInvestingGB(), null, null, 6, null);
                actionWrapper = actionWrapper3;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                actionWrapper = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupShareInvestingIT(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.XoCt.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            }
        } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupStartToPreSignupPension.INSTANCE)) {
            int i3 = WhenMappings.$EnumSwitchMapping$4[platformEntity.ordinal()];
            if (i3 == 1) {
                actionWrapper3 = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupPensionGB(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.Fct.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
                actionWrapper = actionWrapper3;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                actionWrapper = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupPensionIT(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisPip.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            }
        } else {
            if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupStartToPreSignupIsaCash.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupIsaCash(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisIsaCash.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupStartToPreSignupGuidedJourney.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(null, null, new GuidedJourneyType.GetStarted(platformEntity), 3, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupStartToPreSignupRecurringPlan.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupGuidedJourneyOut(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.XoCtPac.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupManagedToIsa.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupManagedFragmentDirections.actionPreSignupManagedToIsa(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisIsa.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupManagedToSipp.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupManagedFragmentDirections.actionPreSignupManagedToSipp(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisSipp.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupManagedToJisa.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupManagedFragmentDirections.actionPreSignupManagedToJisa(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisJisa.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupManagedToGia.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupManagedFragmentDirections.actionPreSignupManagedToGia(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.DisGia.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupManagedToPreSignupGuidedJourney.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(null, null, new GuidedJourneyType.GetStarted(platformEntity), 3, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupShareInvestingToIsa.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupShareInvestingFragmentDirections.actionPreSignupShareInvestingToIsa(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.XoIsa.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else if (Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupShareInvestingToGia.INSTANCE)) {
                actionWrapper2 = new ActionWrapper(PreSignupShareInvestingFragmentDirections.actionPreSignupShareInvestingToGia(), new PreSignupData(Feature.OnboardingJourneyLanding.Journey.XoGia.getKey(), Feature.OnboardingJourneyLanding.Intent.Relaxed.getKey()), null, 4, null);
            } else {
                if (!Intrinsics.areEqual(signUpAction, SignUpAction.PreSignupShareInvestingToPreSignupGuidedJourney.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                actionWrapper = new ActionWrapper(null, null, new GuidedJourneyType.GetStarted(platformEntity), 3, null);
            }
            actionWrapper = actionWrapper2;
        }
        NavDirections navigation = actionWrapper.getNavigation();
        PreSignupData data = actionWrapper.getData();
        GuidedJourneyType guidedJourney = actionWrapper.getGuidedJourney();
        if (data != null) {
            ChannelResult.m24457boximpl(this.preSignupDataChannel.mo9388trySendJP2dKIU(data));
        }
        if (navigation != null) {
            ChannelResult.m24457boximpl(this.preSignupNavigationChannel.mo9388trySendJP2dKIU(navigation));
        }
        if (guidedJourney != null) {
            ChannelResult.m24457boximpl(this.preSignupGuidedJourneyChannel.mo9388trySendJP2dKIU(guidedJourney));
        }
    }

    public final void handleGuidedJourneyPreSignupRoute(AppRoute.RouteTo routeTo, PreSignupGuidedJourneyProducer producer) {
        NavDirections actionPreSignupShareInvestingToPreSignupGuidedJourneyOut;
        Intrinsics.checkNotNullParameter(routeTo, "routeTo");
        Intrinsics.checkNotNullParameter(producer, "producer");
        this.preSignupRoute = routeTo;
        Channel<NavDirections> channel = this.preSignupNavigationChannel;
        if (Intrinsics.areEqual(producer, PreSignupGuidedJourneyProducer.PreSignupStart.INSTANCE)) {
            actionPreSignupShareInvestingToPreSignupGuidedJourneyOut = PreSignupStartFragmentDirections.actionPreSignupStartToPreSignupGuidedJourneyOut();
        } else if (Intrinsics.areEqual(producer, PreSignupGuidedJourneyProducer.PreSignupManaged.INSTANCE)) {
            actionPreSignupShareInvestingToPreSignupGuidedJourneyOut = PreSignupManagedFragmentDirections.actionPreSignupManagedToPreSignupGuidedJourneyOut();
        } else {
            if (!Intrinsics.areEqual(producer, PreSignupGuidedJourneyProducer.PreSignupShareInvesting.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            actionPreSignupShareInvestingToPreSignupGuidedJourneyOut = PreSignupShareInvestingFragmentDirections.actionPreSignupShareInvestingToPreSignupGuidedJourneyOut();
        }
        Intrinsics.checkNotNull(actionPreSignupShareInvestingToPreSignupGuidedJourneyOut);
        channel.mo9388trySendJP2dKIU(actionPreSignupShareInvestingToPreSignupGuidedJourneyOut);
    }

    /* renamed from: getGuidedJourneyPreSignupRoute, reason: from getter */
    public final AppRoute.RouteTo getPreSignupRoute() {
        return this.preSignupRoute;
    }

    public final void resetGuidedJourneyPreSignupRoute() {
        this.preSignupRoute = null;
    }

    private final PreSignupAlertUiModel getPreSignupGuidedJourneyEntryPoint(SignUpAction action) {
        return new PreSignupAlertUiModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12808getAccountSelectionGuidedJourneyTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12807getAccountSelectionGuidedJourneyTextJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12806getAccountSelectionGuidedJourneyLinkJxLJQgU(), new MfSParam[0]), new AlertStyle.Tip(null, 1, null), action);
    }

    /* compiled from: SignupViewModel.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000e\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0082\u0001\u000e\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "PreSignupStartToPreSignupManaged", "PreSignupStartToPreSignupShareInvesting", "PreSignupStartToPreSignupPension", "PreSignupStartToPreSignupIsaCash", "PreSignupStartToPreSignupRecurringPlan", "PreSignupStartToPreSignupGuidedJourney", "PreSignupManagedToIsa", "PreSignupManagedToSipp", "PreSignupManagedToJisa", "PreSignupManagedToGia", "PreSignupManagedToPreSignupGuidedJourney", "PreSignupShareInvestingToIsa", "PreSignupShareInvestingToGia", "PreSignupShareInvestingToPreSignupGuidedJourney", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToGia;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToIsa;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToJisa;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToPreSignupGuidedJourney;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToSipp;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupShareInvestingToGia;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupShareInvestingToIsa;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupShareInvestingToPreSignupGuidedJourney;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupGuidedJourney;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupIsaCash;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupManaged;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupPension;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupRecurringPlan;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupShareInvesting;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public interface SignUpAction extends UiModelCta.Action {

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupManaged;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStartToPreSignupManaged implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupStartToPreSignupManaged INSTANCE = new PreSignupStartToPreSignupManaged();
            public static final Parcelable.Creator<PreSignupStartToPreSignupManaged> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupStartToPreSignupManaged> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupManaged createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupStartToPreSignupManaged.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupManaged[] newArray(int i) {
                    return new PreSignupStartToPreSignupManaged[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStartToPreSignupManaged)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1800901079;
            }

            public String toString() {
                return "PreSignupStartToPreSignupManaged";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupStartToPreSignupManaged() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupShareInvesting;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStartToPreSignupShareInvesting implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupStartToPreSignupShareInvesting INSTANCE = new PreSignupStartToPreSignupShareInvesting();
            public static final Parcelable.Creator<PreSignupStartToPreSignupShareInvesting> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupStartToPreSignupShareInvesting> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupShareInvesting createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupStartToPreSignupShareInvesting.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupShareInvesting[] newArray(int i) {
                    return new PreSignupStartToPreSignupShareInvesting[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStartToPreSignupShareInvesting)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 375571684;
            }

            public String toString() {
                return "PreSignupStartToPreSignupShareInvesting";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupStartToPreSignupShareInvesting() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupPension;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStartToPreSignupPension implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupStartToPreSignupPension INSTANCE = new PreSignupStartToPreSignupPension();
            public static final Parcelable.Creator<PreSignupStartToPreSignupPension> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupStartToPreSignupPension> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupPension createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupStartToPreSignupPension.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupPension[] newArray(int i) {
                    return new PreSignupStartToPreSignupPension[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStartToPreSignupPension)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 976665048;
            }

            public String toString() {
                return "PreSignupStartToPreSignupPension";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupStartToPreSignupPension() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupIsaCash;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStartToPreSignupIsaCash implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupStartToPreSignupIsaCash INSTANCE = new PreSignupStartToPreSignupIsaCash();
            public static final Parcelable.Creator<PreSignupStartToPreSignupIsaCash> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupStartToPreSignupIsaCash> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupIsaCash createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupStartToPreSignupIsaCash.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupIsaCash[] newArray(int i) {
                    return new PreSignupStartToPreSignupIsaCash[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStartToPreSignupIsaCash)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -553528620;
            }

            public String toString() {
                return "PreSignupStartToPreSignupIsaCash";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupStartToPreSignupIsaCash() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupRecurringPlan;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStartToPreSignupRecurringPlan implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupStartToPreSignupRecurringPlan INSTANCE = new PreSignupStartToPreSignupRecurringPlan();
            public static final Parcelable.Creator<PreSignupStartToPreSignupRecurringPlan> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupStartToPreSignupRecurringPlan> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupRecurringPlan createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupStartToPreSignupRecurringPlan.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupRecurringPlan[] newArray(int i) {
                    return new PreSignupStartToPreSignupRecurringPlan[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStartToPreSignupRecurringPlan)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1012791632;
            }

            public String toString() {
                return "PreSignupStartToPreSignupRecurringPlan";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupStartToPreSignupRecurringPlan() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupStartToPreSignupGuidedJourney;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupStartToPreSignupGuidedJourney implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupStartToPreSignupGuidedJourney INSTANCE = new PreSignupStartToPreSignupGuidedJourney();
            public static final Parcelable.Creator<PreSignupStartToPreSignupGuidedJourney> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupStartToPreSignupGuidedJourney> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupGuidedJourney createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupStartToPreSignupGuidedJourney.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupStartToPreSignupGuidedJourney[] newArray(int i) {
                    return new PreSignupStartToPreSignupGuidedJourney[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupStartToPreSignupGuidedJourney)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1468719934;
            }

            public String toString() {
                return "PreSignupStartToPreSignupGuidedJourney";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupStartToPreSignupGuidedJourney() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToIsa;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupManagedToIsa implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupManagedToIsa INSTANCE = new PreSignupManagedToIsa();
            public static final Parcelable.Creator<PreSignupManagedToIsa> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupManagedToIsa> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToIsa createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupManagedToIsa.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToIsa[] newArray(int i) {
                    return new PreSignupManagedToIsa[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupManagedToIsa)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 769736853;
            }

            public String toString() {
                return "PreSignupManagedToIsa";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupManagedToIsa() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToSipp;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupManagedToSipp implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupManagedToSipp INSTANCE = new PreSignupManagedToSipp();
            public static final Parcelable.Creator<PreSignupManagedToSipp> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupManagedToSipp> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToSipp createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupManagedToSipp.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToSipp[] newArray(int i) {
                    return new PreSignupManagedToSipp[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupManagedToSipp)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1907672456;
            }

            public String toString() {
                return "PreSignupManagedToSipp";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupManagedToSipp() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToJisa;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupManagedToJisa implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupManagedToJisa INSTANCE = new PreSignupManagedToJisa();
            public static final Parcelable.Creator<PreSignupManagedToJisa> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupManagedToJisa> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToJisa createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupManagedToJisa.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToJisa[] newArray(int i) {
                    return new PreSignupManagedToJisa[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupManagedToJisa)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1907940497;
            }

            public String toString() {
                return "PreSignupManagedToJisa";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupManagedToJisa() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToGia;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupManagedToGia implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupManagedToGia INSTANCE = new PreSignupManagedToGia();
            public static final Parcelable.Creator<PreSignupManagedToGia> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupManagedToGia> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToGia createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupManagedToGia.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToGia[] newArray(int i) {
                    return new PreSignupManagedToGia[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupManagedToGia)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 769734621;
            }

            public String toString() {
                return "PreSignupManagedToGia";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupManagedToGia() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupManagedToPreSignupGuidedJourney;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupManagedToPreSignupGuidedJourney implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupManagedToPreSignupGuidedJourney INSTANCE = new PreSignupManagedToPreSignupGuidedJourney();
            public static final Parcelable.Creator<PreSignupManagedToPreSignupGuidedJourney> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupManagedToPreSignupGuidedJourney> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToPreSignupGuidedJourney createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupManagedToPreSignupGuidedJourney.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupManagedToPreSignupGuidedJourney[] newArray(int i) {
                    return new PreSignupManagedToPreSignupGuidedJourney[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupManagedToPreSignupGuidedJourney)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 2128568063;
            }

            public String toString() {
                return "PreSignupManagedToPreSignupGuidedJourney";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupManagedToPreSignupGuidedJourney() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupShareInvestingToIsa;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupShareInvestingToIsa implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupShareInvestingToIsa INSTANCE = new PreSignupShareInvestingToIsa();
            public static final Parcelable.Creator<PreSignupShareInvestingToIsa> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupShareInvestingToIsa> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupShareInvestingToIsa createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupShareInvestingToIsa.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupShareInvestingToIsa[] newArray(int i) {
                    return new PreSignupShareInvestingToIsa[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupShareInvestingToIsa)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -318933514;
            }

            public String toString() {
                return "PreSignupShareInvestingToIsa";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupShareInvestingToIsa() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupShareInvestingToGia;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupShareInvestingToGia implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupShareInvestingToGia INSTANCE = new PreSignupShareInvestingToGia();
            public static final Parcelable.Creator<PreSignupShareInvestingToGia> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupShareInvestingToGia> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupShareInvestingToGia createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupShareInvestingToGia.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupShareInvestingToGia[] newArray(int i) {
                    return new PreSignupShareInvestingToGia[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupShareInvestingToGia)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -318935746;
            }

            public String toString() {
                return "PreSignupShareInvestingToGia";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupShareInvestingToGia() {
            }
        }

        /* compiled from: SignupViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction$PreSignupShareInvestingToPreSignupGuidedJourney;", "Lcom/moneyfarm/sections/signup/SignupViewModel$SignUpAction;", "<init>", "()V", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class PreSignupShareInvestingToPreSignupGuidedJourney implements SignUpAction {
            public static final int $stable = 0;
            public static final PreSignupShareInvestingToPreSignupGuidedJourney INSTANCE = new PreSignupShareInvestingToPreSignupGuidedJourney();
            public static final Parcelable.Creator<PreSignupShareInvestingToPreSignupGuidedJourney> CREATOR = new Creator();

            /* compiled from: SignupViewModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Creator implements Parcelable.Creator<PreSignupShareInvestingToPreSignupGuidedJourney> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupShareInvestingToPreSignupGuidedJourney createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    parcel.readInt();
                    return PreSignupShareInvestingToPreSignupGuidedJourney.INSTANCE;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final PreSignupShareInvestingToPreSignupGuidedJourney[] newArray(int i) {
                    return new PreSignupShareInvestingToPreSignupGuidedJourney[i];
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PreSignupShareInvestingToPreSignupGuidedJourney)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 402080766;
            }

            public String toString() {
                return "PreSignupShareInvestingToPreSignupGuidedJourney";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(1);
            }

            private PreSignupShareInvestingToPreSignupGuidedJourney() {
            }
        }
    }
}

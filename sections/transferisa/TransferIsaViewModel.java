package com.moneyfarm.sections.transferisa;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingLoggerKt;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.iceteck.silicompressorr.FileUtils;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.transferisa.composables.TransferIsaConfirmationUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaPreviousYearContributionUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaProviderPickerUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaRecapUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaReferenceUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSelectProviderUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignedDocumentUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaTotalValueUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaTransferTypeUiState;
import com.moneyfarm.sections.transferisa.composables.TransferIsaYtdContributionUiState;
import com.salesforce.marketingcloud.push.g;
import io.sentry.protocol.Message;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: TransferIsaViewModel.kt */
@Metadata(d1 = {"\u0000\u0091\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0003\b\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ¯\u00022\u00020\u0001:\u0004®\u0002¯\u0002B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0083\u0002\u001a\u00030ö\u0001J\u0018\u0010\u0084\u0002\u001a\u00030ö\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011J\b\u0010\u0085\u0002\u001a\u00030ö\u0001J\u0011\u0010\u0088\u0002\u001a\u00030ö\u00012\u0007\u0010\u0089\u0002\u001a\u00020\u0011J\u0012\u0010\u008a\u0002\u001a\u00030ö\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0013\u0010\u008b\u0002\u001a\u00030ö\u00012\t\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u008d\u0002\u001a\u00030ö\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u0010\u0010\u008e\u0002\u001a\u00030ö\u00012\u0006\u0010 \u001a\u00020!J\u0010\u0010\u008f\u0002\u001a\u00030ö\u00012\u0006\u0010$\u001a\u00020%J\u0013\u0010\u0090\u0002\u001a\u00030ö\u00012\t\u0010\u0091\u0002\u001a\u0004\u0018\u00010\u001dJ\u0011\u0010\u0092\u0002\u001a\u00030ö\u00012\u0007\u0010\u0093\u0002\u001a\u00020-J\u0013\u0010\u0094\u0002\u001a\u00030ö\u00012\t\u0010\u0091\u0002\u001a\u0004\u0018\u00010\u001dJ\b\u0010\u0095\u0002\u001a\u00030ö\u0001J\b\u0010\u0096\u0002\u001a\u00030ö\u0001J\u001a\u0010\u0097\u0002\u001a\u00030ö\u00012\u0007\u0010\u0098\u0002\u001a\u00020\u00112\u0007\u0010\u0099\u0002\u001a\u00020!J\b\u0010\u009a\u0002\u001a\u00030ö\u0001J\b\u0010\u009b\u0002\u001a\u00030ö\u0001J\u0012\u0010\u009c\u0002\u001a\u00030ö\u00012\b\u0010\u009d\u0002\u001a\u00030\u009e\u0002J\u0012\u0010\u009f\u0002\u001a\u00030ö\u00012\b\u0010\u009d\u0002\u001a\u00030\u009e\u0002J\u0012\u0010 \u0002\u001a\u00030ö\u00012\b\u0010¡\u0002\u001a\u00030¢\u0002J\u0011\u0010£\u0002\u001a\n\u0012\u0005\u0012\u00030¥\u00020¤\u0002H\u0002J\t\u0010¦\u0002\u001a\u00020!H\u0002J\u0011\u0010§\u0002\u001a\n\u0012\u0005\u0012\u00030¨\u00020¤\u0002H\u0002J\u0011\u0010©\u0002\u001a\n\u0012\u0005\u0012\u00030ª\u00020¤\u0002H\u0002J\u0011\u0010«\u0002\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010%H\u0002J\u001a\u0010¬\u0002\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00112\u0007\u0010\u00ad\u0002\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0016\u0010(\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001fR\u0016\u0010*\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001fR\u0016\u0010,\u001a\u0004\u0018\u00010-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u0004\u0018\u00010\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0013R\u000e\u00102\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b4\u0010\u0013R\u0014\u00105\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0013R\u0014\u00107\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010\u0013R\u0014\u00109\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0013R\u0014\u0010;\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0013R\u0014\u0010=\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0013R\u0014\u0010?\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0013R\u0014\u0010A\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0013R\u0014\u0010C\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0013R\u0014\u0010E\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u0013R\u0014\u0010G\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0013R\u0014\u0010I\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u0013R\u0014\u0010K\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0013R\u0014\u0010M\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010\u0013R\u0014\u0010O\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0013R\u0014\u0010Q\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010\u0013R\u0014\u0010S\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010\u0013R\u0014\u0010U\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010\u0013R\u0014\u0010W\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010\u0013R\u0014\u0010Y\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010\u0013R\u0014\u0010[\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010\u0013R\u0014\u0010]\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010\u0013R\u0014\u0010_\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b`\u0010\u0013R\u0014\u0010a\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u0010\u0013R\u0014\u0010c\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010\u0013R\u0014\u0010e\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010\u0013R\u0014\u0010g\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010\u0013R\u0014\u0010i\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u0013R\u0014\u0010k\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u0013R\u0014\u0010m\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010\u0013R\u0014\u0010o\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0013R\u0014\u0010q\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010\u0013R\u0014\u0010s\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0013R\u0014\u0010u\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0013R\u0014\u0010w\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010\u0013R\u0014\u0010y\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010\u0013R\u0014\u0010{\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u0013R\u0014\u0010}\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u0013R\u0015\u0010\u007f\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0013R\u0016\u0010\u0081\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010\u0013R\u0016\u0010\u0083\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010\u0013R\u0016\u0010\u0085\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010\u0013R\u0016\u0010\u0087\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010\u0013R\u0016\u0010\u0089\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0013R\u0016\u0010\u008b\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0013R\u0016\u0010\u008d\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010\u0013R\u0016\u0010\u008f\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010\u0013R\u0016\u0010\u0091\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010\u0013R\u0016\u0010\u0093\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010\u0013R\u0016\u0010\u0095\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010\u0013R\u0016\u0010\u0097\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010\u0013R\u0016\u0010\u0099\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010\u0013R\u0016\u0010\u009b\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010\u0013R\u0016\u0010\u009d\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010\u0013R\u0016\u0010\u009f\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b \u0001\u0010\u0013R\u0016\u0010¡\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¢\u0001\u0010\u0013R\u0016\u0010£\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010\u0013R\u0016\u0010¥\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010\u0013R\u0016\u0010§\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¨\u0001\u0010\u0013R\u0016\u0010©\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bª\u0001\u0010\u0013R\u0016\u0010«\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010\u0013R\u0016\u0010\u00ad\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b®\u0001\u0010\u0013R\u0016\u0010¯\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b°\u0001\u0010\u0013R\u0016\u0010±\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b²\u0001\u0010\u0013R\u0016\u0010³\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010\u0013R\u0016\u0010µ\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010\u0013R\u0016\u0010·\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010\u0013R\u0016\u0010¹\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010\u0013R\u0016\u0010»\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010\u0013R\u0016\u0010½\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010\u0013R\u0016\u0010¿\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010\u0013R\u0016\u0010Á\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÂ\u0001\u0010\u0013R\u0016\u0010Ã\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010\u0013R\u0014\u0010Å\u0001\u001a\u00020!8F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010Æ\u0001R\u0014\u0010Ç\u0001\u001a\u00020!8F¢\u0006\b\u001a\u0006\bÈ\u0001\u0010Æ\u0001R\u001e\u0010É\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ì\u00010Ë\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010Í\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ì\u00010Ë\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u0017\u0010Ñ\u0001\u001a\n\u0012\u0005\u0012\u00030Ò\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Ó\u0001\u001a\n\u0012\u0005\u0012\u00030Ò\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bÔ\u0001\u0010Ð\u0001R\u0017\u0010Õ\u0001\u001a\n\u0012\u0005\u0012\u00030Ö\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010×\u0001\u001a\n\u0012\u0005\u0012\u00030Ö\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bØ\u0001\u0010Ð\u0001R\u0017\u0010Ù\u0001\u001a\n\u0012\u0005\u0012\u00030Ú\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Û\u0001\u001a\n\u0012\u0005\u0012\u00030Ú\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bÜ\u0001\u0010Ð\u0001R\u0017\u0010Ý\u0001\u001a\n\u0012\u0005\u0012\u00030Þ\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030Þ\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bà\u0001\u0010Ð\u0001R\u0017\u0010á\u0001\u001a\n\u0012\u0005\u0012\u00030â\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010ã\u0001\u001a\n\u0012\u0005\u0012\u00030â\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bä\u0001\u0010Ð\u0001R\u0017\u0010å\u0001\u001a\n\u0012\u0005\u0012\u00030æ\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030æ\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bè\u0001\u0010Ð\u0001R\u0017\u0010é\u0001\u001a\n\u0012\u0005\u0012\u00030ê\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030ê\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bì\u0001\u0010Ð\u0001R\u001c\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030î\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bï\u0001\u0010Ð\u0001R\u0017\u0010ð\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010ò\u0001\u001a\n\u0012\u0005\u0012\u00030ñ\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bó\u0001\u0010Ð\u0001R\u0017\u0010ô\u0001\u001a\n\u0012\u0005\u0012\u00030ö\u00010õ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010÷\u0001\u001a\n\u0012\u0005\u0012\u00030ö\u00010ø\u0001¢\u0006\n\n\u0000\u001a\u0006\bù\u0001\u0010ú\u0001R\u001e\u0010û\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ü\u00010Ë\u00010Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010ý\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030ü\u00010Ë\u00010Î\u0001¢\u0006\n\n\u0000\u001a\u0006\bþ\u0001\u0010Ð\u0001R\u0017\u0010ÿ\u0001\u001a\n\u0012\u0005\u0012\u00030\u0080\u00020Ê\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0081\u0002\u001a\n\u0012\u0005\u0012\u00030\u0080\u00020Î\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0082\u0002\u0010Ð\u0001R\u0012\u0010\u0086\u0002\u001a\u0005\u0018\u00010\u0087\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006°\u0002"}, d2 = {"Lcom/moneyfarm/sections/transferisa/TransferIsaViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "transferIsaRepository", "Lcom/moneyfarm/domain/repository/TransferIsaRepository;", "userSignatureRepository", "Lcom/moneyfarm/domain/repository/UserSignatureRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/TransferIsaRepository;Lcom/moneyfarm/domain/repository/UserSignatureRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "portfolioName", "getPortfolioName", "provider", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "getProvider", "()Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", TypedValues.Custom.S_REFERENCE, "getReference", TransferOnlyRoute.ARG_TOTAL_VALUE, "Ljava/math/BigDecimal;", "getTotalValue", "()Ljava/math/BigDecimal;", "transferFull", "", "getTransferFull", "()Ljava/lang/Boolean;", "transferType", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "getTransferType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaSourceEntity$AccountDetails$Type;", "ytdContribution", "getYtdContribution", "previousYearContribution", "getPreviousYearContribution", "previousYearContributionType", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "getPreviousYearContributionType", "()Lcom/moneyfarm/domain/entities/transferisa/TransferIsaTransferDetailsEntity$PartialTransferDetails$PreviousYearContributionToTransfer$Type;", "documentKey", "getDocumentKey", "keysPrefix", "title", "getTitle", "selectPortfolioHeadingTitle", "getSelectPortfolioHeadingTitle", "selectPortfolioHeadingMarkdown", "getSelectPortfolioHeadingMarkdown", "selectPortfolioTitle", "getSelectPortfolioTitle", "selectPortfolioCtaLabel", "getSelectPortfolioCtaLabel", "selectProviderHeadingTitle", "getSelectProviderHeadingTitle", "selectProviderPickerPlaceholder", "getSelectProviderPickerPlaceholder", "selectProviderSkipLabel", "getSelectProviderSkipLabel", "selectProviderCtaLabel", "getSelectProviderCtaLabel", "providerPickerQueryPlaceholder", "getProviderPickerQueryPlaceholder", "providerPickerErrorTitle", "getProviderPickerErrorTitle", "providerPickerErrorText", "getProviderPickerErrorText", "providerPickerErrorRetry", "getProviderPickerErrorRetry", "referenceHeadingTitle", "getReferenceHeadingTitle", "referenceCtaLabel", "getReferenceCtaLabel", "totalValueHeadingTitle", "getTotalValueHeadingTitle", "totalValueTransferFullLabel", "getTotalValueTransferFullLabel", "totalValueCtaLabel", "getTotalValueCtaLabel", "transferTypeHeadingTitle", "getTransferTypeHeadingTitle", "transferTypeStocksAndShares", "getTransferTypeStocksAndShares", "transferTypeCash", "getTransferTypeCash", "transferTypeCtaLabel", "getTransferTypeCtaLabel", "ytdContributionHeadingTitle", "getYtdContributionHeadingTitle", "ytdContributionHeadingMarkdown", "getYtdContributionHeadingMarkdown", "ytdContributionTitle", "getYtdContributionTitle", "ytdContributionSubtitle", "getYtdContributionSubtitle", "ytdContributionAlertPartial", "getYtdContributionAlertPartial", "ytdContributionError", "getYtdContributionError", "ytdContributionCtaLabel", "getYtdContributionCtaLabel", "previousYearContributionHeadingTitle", "getPreviousYearContributionHeadingTitle", "previousYearContributionTransferFull", "getPreviousYearContributionTransferFull", "previousYearContributionTransferPart", "getPreviousYearContributionTransferPart", "previousYearContributionAmountTitle", "getPreviousYearContributionAmountTitle", "previousYearContributionInputFooter", "getPreviousYearContributionInputFooter", "previousYearContributionCtaLabel", "getPreviousYearContributionCtaLabel", "recapHeadingTitle", "getRecapHeadingTitle", "recapProviderLabel", "getRecapProviderLabel", "recapProviderNotListed", "getRecapProviderNotListed", "recapReferenceLabel", "getRecapReferenceLabel", "recapTotalValueLabel", "getRecapTotalValueLabel", "recapTotalTransfer", "getRecapTotalTransfer", "recapYtdContributionLabel", "getRecapYtdContributionLabel", "recapPreviousYearContributionLabel", "getRecapPreviousYearContributionLabel", "recapTransferTypeLabel", "getRecapTransferTypeLabel", "recapPortfolioDestinationLabel", "getRecapPortfolioDestinationLabel", "recapCtaEditLabel", "getRecapCtaEditLabel", "recapCtaLabel", "getRecapCtaLabel", "signatureHeadingTitle", "getSignatureHeadingTitle", "signatureHeadingSubtitle", "getSignatureHeadingSubtitle", "signatureDescription", "getSignatureDescription", "signatureFooter", "getSignatureFooter", "signatureAlertInfoMessage", "getSignatureAlertInfoMessage", "signatureAlertErrorTooSmallTitle", "getSignatureAlertErrorTooSmallTitle", "signatureAlertErrorTooSmallMessage", "getSignatureAlertErrorTooSmallMessage", "signatureAlertErrorPostSignatureTitle", "getSignatureAlertErrorPostSignatureTitle", "signatureAlertErrorPostSignatureMessage", "getSignatureAlertErrorPostSignatureMessage", "signatureAlertErrorPostTransferTitle", "getSignatureAlertErrorPostTransferTitle", "signatureAlertErrorPostTransferMessage", "getSignatureAlertErrorPostTransferMessage", "signaturePlaceholderTitle", "getSignaturePlaceholderTitle", "signaturePlaceholderSubtitle", "getSignaturePlaceholderSubtitle", "signaturePlaceholderCtaLabel", "getSignaturePlaceholderCtaLabel", "signatureSignCtaContinueLabel", "getSignatureSignCtaContinueLabel", "signatureSignCtaClearLabel", "getSignatureSignCtaClearLabel", "signatureAlreadySignedHeadingTitle", "getSignatureAlreadySignedHeadingTitle", "signatureAlreadySignedHeadingSubtitle", "getSignatureAlreadySignedHeadingSubtitle", "signatureAlreadySignedCtaLabel", "getSignatureAlreadySignedCtaLabel", "signedDocumentHeadingTitle", "getSignedDocumentHeadingTitle", "signedDocumentHeadingSubtitle", "getSignedDocumentHeadingSubtitle", "signedDocumentCtaDownloadLabel", "getSignedDocumentCtaDownloadLabel", "signedDocumentCtaLabel", "getSignedDocumentCtaLabel", "confirmationHeadingTitle", "getConfirmationHeadingTitle", "confirmationHeadingSubtitle", "getConfirmationHeadingSubtitle", "confirmationCtaLabel", "getConfirmationCtaLabel", "isFullTransferSelected", "()Z", "hasDocumentId", "getHasDocumentId", "_selectPortfolioFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState;", "selectPortfolioFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSelectPortfolioFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_selectProviderFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectProviderUiState;", "selectProviderFlow", "getSelectProviderFlow", "_providerPickerFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaProviderPickerUiState;", "providerPickerFlow", "getProviderPickerFlow", "_referenceFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaReferenceUiState;", "referenceFlow", "getReferenceFlow", "_totalValueFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTotalValueUiState;", "totalValueFlow", "getTotalValueFlow", "_transferTypeFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState;", "transferTypeFlow", "getTransferTypeFlow", "_ytdContributionFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaYtdContributionUiState;", "ytdContributionFlow", "getYtdContributionFlow", "_previousYearContributionFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState;", "previousYearContributionFlow", "getPreviousYearContributionFlow", "recapFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaRecapUiState;", "getRecapFlow", "_signatureFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignatureUiState;", "signatureFlow", "getSignatureFlow", "transferCompletedChannel", "Lkotlinx/coroutines/channels/Channel;", "", "transferCompletedFlow", "Lkotlinx/coroutines/flow/Flow;", "getTransferCompletedFlow", "()Lkotlinx/coroutines/flow/Flow;", "_signedDocumentFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSignedDocumentUiState;", "signedDocumentFlow", "getSignedDocumentFlow", "_confirmationFlow", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaConfirmationUiState;", "confirmationFlow", "getConfirmationFlow", "fetchPortfolios", "onPortfolioSelected", "fetchProviders", "fetchJob", "Lkotlinx/coroutines/Job;", "onProvidersPickerQueryChanged", "query", "onProviderSelected", "onReferenceValue", "referenceValue", "onTotalValue", "onTransferFull", "onTransferType", "onYtdContribution", "contributionValue", "onPreviousYearContributionType", "contributionType", "onPreviousYearContribution", "fetchSignature", "onSign", "onSignatureChanged", "signature", "signatureTooSmall", "onPostSignature", "onPostTransfer", "fetchDocument", "context", "Landroid/content/Context;", "onDownloadDocument", "onTrackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "transferTypes", "", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaTransferTypeUiState$Type;", "previousYearCtaEnabled", "previousYearContributionTypes", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaPreviousYearContributionUiState$Entry;", "recapEntries", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaRecapUiState$Entry;", "transferTypeLabel", "documentFilename", "extension", PagingLoggerKt.LOG_TAG, "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaViewModel extends ViewModel {
    public static final long FETCH_PROVIDERS_DEBOUNCE_DELAY = 500;
    private static final BigDecimal MAX_YTD_CONTRIBUTION;
    public static final String PARAM_DOCUMENT_ID = "PARAM_DOCUMENT_ID";
    public static final String PARAM_PORTFOLIO_NAME = "PARAM_PORTFOLIO_NAME";
    public static final String PARAM_PREVIOUS_YEAR_CONTRIBUTION = "PARAM_PREVIOUS_YEAR_CONTRIBUTION";
    public static final String PARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE = "PARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE";
    public static final String PARAM_PROVIDER = "PARAM_PROVIDER";
    public static final String PARAM_REFERENCE = "PARAM_REFERENCE";
    public static final String PARAM_TOTAL_VALUE = "PARAM_TOTAL_VALUE";
    public static final String PARAM_TRANSFER_FULL = "PARAM_TRANSFER_FULL";
    public static final String PARAM_TRANSFER_TYPE = "PARAM_TRANSFER_TYPE";
    public static final String PARAM_YTD_CONTRIBUTION = "PARAM_YTD_CONTRIBUTION";
    private static final int PROVIDERS_QUERY_MIN_LENGTH = 3;
    private final MutableStateFlow<TransferIsaConfirmationUiState> _confirmationFlow;
    private final MutableStateFlow<TransferIsaPreviousYearContributionUiState> _previousYearContributionFlow;
    private final MutableStateFlow<TransferIsaProviderPickerUiState> _providerPickerFlow;
    private final MutableStateFlow<TransferIsaReferenceUiState> _referenceFlow;
    private final MutableStateFlow<LiveDataResult<TransferIsaSelectPortfolioUiState>> _selectPortfolioFlow;
    private final MutableStateFlow<TransferIsaSelectProviderUiState> _selectProviderFlow;
    private final MutableStateFlow<TransferIsaSignatureUiState> _signatureFlow;
    private final MutableStateFlow<LiveDataResult<TransferIsaSignedDocumentUiState>> _signedDocumentFlow;
    private final MutableStateFlow<TransferIsaTotalValueUiState> _totalValueFlow;
    private final MutableStateFlow<TransferIsaTransferTypeUiState> _transferTypeFlow;
    private final MutableStateFlow<TransferIsaYtdContributionUiState> _ytdContributionFlow;
    private final StateFlow<TransferIsaConfirmationUiState> confirmationFlow;
    private final Datamanager datamanager;
    private Job fetchJob;
    private final String keysPrefix;
    private final StateFlow<TransferIsaPreviousYearContributionUiState> previousYearContributionFlow;
    private final StateFlow<TransferIsaProviderPickerUiState> providerPickerFlow;
    private final StateFlow<TransferIsaRecapUiState> recapFlow;
    private final StateFlow<TransferIsaReferenceUiState> referenceFlow;
    private final SavedStateHandle savedStateHandle;
    private final StateFlow<LiveDataResult<TransferIsaSelectPortfolioUiState>> selectPortfolioFlow;
    private final StateFlow<TransferIsaSelectProviderUiState> selectProviderFlow;
    private final StateFlow<TransferIsaSignatureUiState> signatureFlow;
    private final StateFlow<LiveDataResult<TransferIsaSignedDocumentUiState>> signedDocumentFlow;
    private final StateFlow<TransferIsaTotalValueUiState> totalValueFlow;
    private final Trackers trackers;
    private final Channel<Unit> transferCompletedChannel;
    private final Flow<Unit> transferCompletedFlow;
    private final TransferIsaRepository transferIsaRepository;
    private final StateFlow<TransferIsaTransferTypeUiState> transferTypeFlow;
    private final UserDataSource userDataSource;
    private final UserSignatureRepository userSignatureRepository;
    private final StateFlow<TransferIsaYtdContributionUiState> ytdContributionFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TransferIsaViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransferIsaSourceEntity.AccountDetails.Type.values().length];
            try {
                iArr[TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransferIsaSourceEntity.AccountDetails.Type.Cash.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TransferIsaViewModel(SavedStateHandle savedStateHandle, UserDataSource userDataSource, Datamanager datamanager, TransferIsaRepository transferIsaRepository, UserSignatureRepository userSignatureRepository, Trackers trackers) {
        boolean z;
        boolean z2;
        String name;
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(transferIsaRepository, "transferIsaRepository");
        Intrinsics.checkNotNullParameter(userSignatureRepository, "userSignatureRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.savedStateHandle = savedStateHandle;
        this.userDataSource = userDataSource;
        this.datamanager = datamanager;
        this.transferIsaRepository = transferIsaRepository;
        this.userSignatureRepository = userSignatureRepository;
        this.trackers = trackers;
        this.keysPrefix = "transferIsa.transferIsa";
        MutableStateFlow<LiveDataResult<TransferIsaSelectPortfolioUiState>> MutableStateFlow = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this._selectPortfolioFlow = MutableStateFlow;
        this.selectPortfolioFlow = FlowKt.asStateFlow(MutableStateFlow);
        String selectProviderHeadingTitle = getSelectProviderHeadingTitle();
        ProviderEntity provider = getProvider();
        MutableStateFlow<TransferIsaSelectProviderUiState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new TransferIsaSelectProviderUiState(selectProviderHeadingTitle, (provider == null || (name = provider.getName()) == null) ? getSelectProviderPickerPlaceholder() : name, getSelectProviderSkipLabel(), getSelectProviderCtaLabel(), getProvider() != null));
        this._selectProviderFlow = MutableStateFlow2;
        this.selectProviderFlow = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<TransferIsaProviderPickerUiState> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new TransferIsaProviderPickerUiState(getProviderPickerQueryPlaceholder(), "", getProviderPickerErrorTitle(), getProviderPickerErrorText(), getProviderPickerErrorRetry(), new Pager(INSTANCE.getPagingConfig(), 0, new Function0() { // from class: com.moneyfarm.sections.transferisa.TransferIsaViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagingSource _providerPickerFlow$lambda$0;
                _providerPickerFlow$lambda$0 = TransferIsaViewModel._providerPickerFlow$lambda$0(TransferIsaViewModel.this);
                return _providerPickerFlow$lambda$0;
            }
        }).getFlow()));
        this._providerPickerFlow = MutableStateFlow3;
        this.providerPickerFlow = FlowKt.asStateFlow(MutableStateFlow3);
        String referenceHeadingTitle = getReferenceHeadingTitle();
        String reference = getReference();
        reference = reference == null ? "" : reference;
        String referenceCtaLabel = getReferenceCtaLabel();
        String reference2 = getReference();
        MutableStateFlow<TransferIsaReferenceUiState> MutableStateFlow4 = StateFlowKt.MutableStateFlow(new TransferIsaReferenceUiState(referenceHeadingTitle, reference, referenceCtaLabel, !(reference2 == null || StringsKt.isBlank(reference2))));
        this._referenceFlow = MutableStateFlow4;
        this.referenceFlow = FlowKt.asStateFlow(MutableStateFlow4);
        String totalValueHeadingTitle = getTotalValueHeadingTitle();
        BigDecimal totalValue = getTotalValue();
        BigDecimal bigDecimal = totalValue == null ? BigDecimal.ZERO : totalValue;
        Intrinsics.checkNotNull(bigDecimal);
        String totalValueTransferFullLabel = getTotalValueTransferFullLabel();
        Boolean transferFull = getTransferFull();
        MutableStateFlow<TransferIsaTotalValueUiState> MutableStateFlow5 = StateFlowKt.MutableStateFlow(new TransferIsaTotalValueUiState(totalValueHeadingTitle, bigDecimal, totalValueTransferFullLabel, transferFull != null ? transferFull.booleanValue() : true, getTotalValueCtaLabel(), getTotalValue() != null));
        this._totalValueFlow = MutableStateFlow5;
        this.totalValueFlow = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow<TransferIsaTransferTypeUiState> MutableStateFlow6 = StateFlowKt.MutableStateFlow(new TransferIsaTransferTypeUiState(getTransferTypeHeadingTitle(), getTransferTypeCtaLabel(), transferTypes()));
        this._transferTypeFlow = MutableStateFlow6;
        this.transferTypeFlow = FlowKt.asStateFlow(MutableStateFlow6);
        String ytdContributionHeadingTitle = getYtdContributionHeadingTitle();
        String ytdContributionHeadingMarkdown = getYtdContributionHeadingMarkdown();
        String ytdContributionTitle = getYtdContributionTitle();
        String ytdContributionSubtitle = getYtdContributionSubtitle();
        String ytdContributionError = getYtdContributionError();
        BigDecimal ytdContribution = getYtdContribution();
        BigDecimal bigDecimal2 = ytdContribution == null ? BigDecimal.ZERO : ytdContribution;
        Intrinsics.checkNotNull(bigDecimal2);
        BigDecimal ytdContribution2 = getYtdContribution();
        if (ytdContribution2 != null) {
            z = ytdContribution2.compareTo(MAX_YTD_CONTRIBUTION) > 0;
        } else {
            z = false;
        }
        String ytdContributionCtaLabel = getYtdContributionCtaLabel();
        BigDecimal ytdContribution3 = getYtdContribution();
        if (ytdContribution3 != null) {
            z2 = ytdContribution3.compareTo(MAX_YTD_CONTRIBUTION) <= 0;
        } else {
            z2 = false;
        }
        MutableStateFlow<TransferIsaYtdContributionUiState> MutableStateFlow7 = StateFlowKt.MutableStateFlow(new TransferIsaYtdContributionUiState(ytdContributionHeadingTitle, ytdContributionHeadingMarkdown, ytdContributionTitle, ytdContributionSubtitle, ytdContributionError, null, bigDecimal2, z, ytdContributionCtaLabel, z2));
        this._ytdContributionFlow = MutableStateFlow7;
        this.ytdContributionFlow = FlowKt.asStateFlow(MutableStateFlow7);
        String previousYearContributionHeadingTitle = getPreviousYearContributionHeadingTitle();
        String previousYearContributionAmountTitle = getPreviousYearContributionAmountTitle();
        String previousYearContributionCtaLabel = getPreviousYearContributionCtaLabel();
        boolean previousYearCtaEnabled = previousYearCtaEnabled();
        List<TransferIsaPreviousYearContributionUiState.Entry> previousYearContributionTypes = previousYearContributionTypes();
        BigDecimal previousYearContribution = getPreviousYearContribution();
        BigDecimal bigDecimal3 = previousYearContribution == null ? BigDecimal.ZERO : previousYearContribution;
        Intrinsics.checkNotNull(bigDecimal3);
        MutableStateFlow<TransferIsaPreviousYearContributionUiState> MutableStateFlow8 = StateFlowKt.MutableStateFlow(new TransferIsaPreviousYearContributionUiState(previousYearContributionHeadingTitle, previousYearContributionAmountTitle, previousYearContributionCtaLabel, previousYearCtaEnabled, previousYearContributionTypes, bigDecimal3, null));
        this._previousYearContributionFlow = MutableStateFlow8;
        this.previousYearContributionFlow = FlowKt.asStateFlow(MutableStateFlow8);
        final Flow[] flowArr = {MutableStateFlow, MutableStateFlow2, MutableStateFlow4, MutableStateFlow5, MutableStateFlow6, MutableStateFlow7, MutableStateFlow8};
        this.recapFlow = FlowKt.stateIn(new Flow<TransferIsaRecapUiState>() { // from class: com.moneyfarm.sections.transferisa.TransferIsaViewModel$special$$inlined$combine$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super TransferIsaRecapUiState> flowCollector, Continuation continuation) {
                Flow[] flowArr2 = flowArr;
                final Flow[] flowArr3 = flowArr;
                Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new Function0<Object[]>() { // from class: com.moneyfarm.sections.transferisa.TransferIsaViewModel$special$$inlined$combine$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object[] invoke() {
                        return new Object[flowArr3.length];
                    }
                }, new AnonymousClass3(null, this), continuation);
                return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
            }

            /* compiled from: Zip.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$special$$inlined$combine$1$3", f = "TransferIsaViewModel.kt", i = {0, 0}, l = {234}, m = "invokeSuspend", n = {"$this$combineInternal", g.h}, s = {"L$0", "L$1"})
            /* renamed from: com.moneyfarm.sections.transferisa.TransferIsaViewModel$special$$inlined$combine$1$3, reason: invalid class name */
            /* loaded from: classes11.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super TransferIsaRecapUiState>, Object[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;
                final /* synthetic */ TransferIsaViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(Continuation continuation, TransferIsaViewModel transferIsaViewModel) {
                    super(3, continuation);
                    this.this$0 = transferIsaViewModel;
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super TransferIsaRecapUiState> flowCollector, Object[] objArr, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0);
                    anonymousClass3.L$0 = flowCollector;
                    anonymousClass3.L$1 = objArr;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    String recapHeadingTitle;
                    String recapCtaEditLabel;
                    String recapCtaLabel;
                    List recapEntries;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        recapHeadingTitle = this.this$0.getRecapHeadingTitle();
                        recapCtaEditLabel = this.this$0.getRecapCtaEditLabel();
                        recapCtaLabel = this.this$0.getRecapCtaLabel();
                        recapEntries = this.this$0.recapEntries();
                        TransferIsaRecapUiState transferIsaRecapUiState = new TransferIsaRecapUiState(recapHeadingTitle, recapCtaEditLabel, recapCtaLabel, recapEntries);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                        this.label = 1;
                        if (flowCollector.emit(transferIsaRecapUiState, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), new TransferIsaRecapUiState(getRecapHeadingTitle(), getRecapCtaEditLabel(), getRecapCtaLabel(), recapEntries()));
        MutableStateFlow<TransferIsaSignatureUiState> MutableStateFlow9 = StateFlowKt.MutableStateFlow(new TransferIsaSignatureUiState("", "", "", new TransferIsaSignatureUiState.AlertData(null, null, AlertStyle.Info.INSTANCE), TransferIsaSignatureUiState.InternalState.Idle.INSTANCE, false, false, 96, null));
        this._signatureFlow = MutableStateFlow9;
        this.signatureFlow = FlowKt.asStateFlow(MutableStateFlow9);
        Channel<Unit> Channel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        this.transferCompletedChannel = Channel$default;
        this.transferCompletedFlow = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<LiveDataResult<TransferIsaSignedDocumentUiState>> MutableStateFlow10 = StateFlowKt.MutableStateFlow(new LiveDataResult.Loading(false, null, 3, null));
        this._signedDocumentFlow = MutableStateFlow10;
        this.signedDocumentFlow = FlowKt.asStateFlow(MutableStateFlow10);
        MutableStateFlow<TransferIsaConfirmationUiState> MutableStateFlow11 = StateFlowKt.MutableStateFlow(new TransferIsaConfirmationUiState(getConfirmationHeadingTitle(), getConfirmationHeadingSubtitle(), getConfirmationCtaLabel()));
        this._confirmationFlow = MutableStateFlow11;
        this.confirmationFlow = FlowKt.asStateFlow(MutableStateFlow11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getPortfolioId() {
        return (String) this.savedStateHandle.get("PARAM_PORTFOLIO_ID");
    }

    private final String getPortfolioName() {
        return (String) this.savedStateHandle.get(PARAM_PORTFOLIO_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProviderEntity getProvider() {
        return (ProviderEntity) this.savedStateHandle.get(PARAM_PROVIDER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getReference() {
        return (String) this.savedStateHandle.get(PARAM_REFERENCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal getTotalValue() {
        return (BigDecimal) this.savedStateHandle.get(PARAM_TOTAL_VALUE);
    }

    private final Boolean getTransferFull() {
        return (Boolean) this.savedStateHandle.get(PARAM_TRANSFER_FULL);
    }

    private final TransferIsaSourceEntity.AccountDetails.Type getTransferType() {
        return (TransferIsaSourceEntity.AccountDetails.Type) this.savedStateHandle.get(PARAM_TRANSFER_TYPE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal getYtdContribution() {
        return (BigDecimal) this.savedStateHandle.get(PARAM_YTD_CONTRIBUTION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BigDecimal getPreviousYearContribution() {
        return (BigDecimal) this.savedStateHandle.get(PARAM_PREVIOUS_YEAR_CONTRIBUTION);
    }

    private final TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type getPreviousYearContributionType() {
        return (TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type) this.savedStateHandle.get(PARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE);
    }

    private final String getDocumentKey() {
        return (String) this.savedStateHandle.get(PARAM_DOCUMENT_ID);
    }

    public final String getTitle() {
        return MfS.INSTANCE.smithers("transferIsa.flows.transfer.title", new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSelectPortfolioHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".stepHeader.title", new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSelectPortfolioHeadingMarkdown() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".stepHeader.markdown", new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSelectPortfolioTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".transferToPtfId.title", new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSelectPortfolioCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getSelectProviderHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".providerId.title", new MfSParam[0]);
    }

    private final String getSelectProviderPickerPlaceholder() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".providerId.placeholder", new MfSParam[0]);
    }

    private final String getSelectProviderSkipLabel() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".providerNotListed.markdown", new MfSParam[0]);
    }

    private final String getSelectProviderCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getProviderPickerQueryPlaceholder() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13923getGenericSearchJxLJQgU(), new MfSParam[0]);
    }

    private final String getProviderPickerErrorTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17481getTransferIsaProviderListErrorTitleJxLJQgU(), new MfSParam[0]);
    }

    private final String getProviderPickerErrorText() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17480getTransferIsaProviderListErrorMessageJxLJQgU(), new MfSParam[0]);
    }

    private final String getProviderPickerErrorRetry() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13911getGenericCtaRetryJxLJQgU(), new MfSParam[0]);
    }

    private final String getReferenceHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".reference.title", new MfSParam[0]);
    }

    private final String getReferenceCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getTotalValueHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".totalIsaValue.title", new MfSParam[0]);
    }

    private final String getTotalValueTransferFullLabel() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".transferFullIsa.markdown", new MfSParam[0]);
    }

    private final String getTotalValueCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getTransferTypeHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".typeIsaTransfer.title", new MfSParam[0]);
    }

    private final String getTransferTypeStocksAndShares() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".typeIsaTransfer.stocksAndShares", new MfSParam[0]);
    }

    private final String getTransferTypeCash() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".typeIsaTransfer.cash", new MfSParam[0]);
    }

    private final String getTransferTypeCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getYtdContributionHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".currentTaxYear.title", new MfSParam[0]);
    }

    private final String getYtdContributionHeadingMarkdown() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".currentTaxYear.markdown", new MfSParam[0]);
    }

    private final String getYtdContributionTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".thisYearContribution.title", new MfSParam[0]);
    }

    private final String getYtdContributionSubtitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".thisYearContribution.subtitle", new MfSParam[0]);
    }

    private final String getYtdContributionAlertPartial() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".thisYearContribution.alert.partial", new MfSParam[0]);
    }

    private final String getYtdContributionError() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17628getWizardCommonHighAmountJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, MAX_YTD_CONTRIBUTION, false, null, 6, null)));
    }

    private final String getYtdContributionCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getPreviousYearContributionHeadingTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".transferAllPastYears.title", new MfSParam[0]);
    }

    private final String getPreviousYearContributionTransferFull() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".transferAllPastYears.true", new MfSParam[0]);
    }

    private final String getPreviousYearContributionTransferPart() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".transferAllPastYears.false", new MfSParam[0]);
    }

    private final String getPreviousYearContributionAmountTitle() {
        return MfS.INSTANCE.smithers(this.keysPrefix + ".pastYearsContribution.title", new MfSParam[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001a, code lost:
    
        if (r0 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getPreviousYearContributionInputFooter() {
        BigDecimal bigDecimal;
        BigDecimal ytdContribution = getYtdContribution();
        if (ytdContribution != null) {
            BigDecimal previousYearContribution = getPreviousYearContribution();
            if (previousYearContribution == null) {
                previousYearContribution = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(previousYearContribution);
            bigDecimal = ytdContribution.add(previousYearContribution);
            Intrinsics.checkNotNullExpressionValue(bigDecimal, "add(...)");
        }
        bigDecimal = BigDecimal.ZERO;
        BigDecimal bigDecimal2 = bigDecimal;
        return MfS.INSTANCE.smithers(this.keysPrefix + ".pastYearsContribution.input.footer", new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal2, false, null, 6, null)));
    }

    private final String getPreviousYearContributionCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRecapHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17489getTransferIsaRecapTitleJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapProviderLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17485getTransferIsaRecapProviderLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapProviderNotListed() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17486getTransferIsaRecapProviderNotListedJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapReferenceLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17487getTransferIsaRecapReferenceLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapTotalValueLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17491getTransferIsaRecapTotalValueLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapTotalTransfer() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17490getTransferIsaRecapTotalTransferLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapYtdContributionLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17488getTransferIsaRecapThisYearContributionLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapPreviousYearContributionLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17483getTransferIsaRecapPastYearsContributionLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapTransferTypeLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17492getTransferIsaRecapTypeIsaTransferLabelJxLJQgU(), new MfSParam[0]);
    }

    private final String getRecapPortfolioDestinationLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17484getTransferIsaRecapPortfolioDestinationLabelJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRecapCtaEditLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17482getTransferIsaRecapCtaEditJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRecapCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17513getTransferIsaSignTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureHeadingSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17512getTransferIsaSignSubtitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureDescription() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17508getTransferIsaSignDescriptionJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureFooter() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17500getTransferIsaSignCaptionJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlertInfoMessage() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17499getTransferIsaSignAlertInfoMessageJxLJQgU(), new MfSParam[0]);
    }

    private final String getSignatureAlertErrorTooSmallTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17496getTransferIsaSignAlertErrorInvalidTitleJxLJQgU(), new MfSParam[0]);
    }

    private final String getSignatureAlertErrorTooSmallMessage() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17495getTransferIsaSignAlertErrorInvalidMessageJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlertErrorPostSignatureTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17494getTransferIsaSignAlertErrorGenericTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlertErrorPostSignatureMessage() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17493getTransferIsaSignAlertErrorGenericMessageJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlertErrorPostTransferTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17502getTransferIsaSignConfirmAlertErrorTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlertErrorPostTransferMessage() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17501getTransferIsaSignConfirmAlertErrorMessageJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignaturePlaceholderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17511getTransferIsaSignPlaceholderTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignaturePlaceholderSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17510getTransferIsaSignPlaceholderSubtitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignaturePlaceholderCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17509getTransferIsaSignPlaceholderCtaJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureSignCtaContinueLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17507getTransferIsaSignCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getSignatureSignCtaClearLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17506getTransferIsaSignCtaClearJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlreadySignedHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17505getTransferIsaSignConfirmTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlreadySignedHeadingSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17504getTransferIsaSignConfirmSubtitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignatureAlreadySignedCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17503getTransferIsaSignConfirmCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignedDocumentHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17479getTransferIsaDocumentTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignedDocumentHeadingSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17478getTransferIsaDocumentSubtitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignedDocumentCtaDownloadLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13626getDocumentReaderCtaDownloadJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSignedDocumentCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13900getGenericCtaContinueJxLJQgU(), new MfSParam[0]);
    }

    private final String getConfirmationHeadingTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17477getTransferIsaConfirmedTitleJxLJQgU(), new MfSParam[0]);
    }

    private final String getConfirmationHeadingSubtitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17476getTransferIsaConfirmedSubtitleJxLJQgU(), new MfSParam[0]);
    }

    private final String getConfirmationCtaLabel() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13903getGenericCtaDoneJxLJQgU(), new MfSParam[0]);
    }

    public final boolean isFullTransferSelected() {
        Boolean transferFull = getTransferFull();
        if (transferFull != null) {
            return transferFull.booleanValue();
        }
        return true;
    }

    public final boolean getHasDocumentId() {
        String documentKey = getDocumentKey();
        return !(documentKey == null || StringsKt.isBlank(documentKey));
    }

    public final StateFlow<LiveDataResult<TransferIsaSelectPortfolioUiState>> getSelectPortfolioFlow() {
        return this.selectPortfolioFlow;
    }

    public final StateFlow<TransferIsaSelectProviderUiState> getSelectProviderFlow() {
        return this.selectProviderFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource _providerPickerFlow$lambda$0(TransferIsaViewModel transferIsaViewModel) {
        return new Paging("", transferIsaViewModel.transferIsaRepository);
    }

    public final StateFlow<TransferIsaProviderPickerUiState> getProviderPickerFlow() {
        return this.providerPickerFlow;
    }

    public final StateFlow<TransferIsaReferenceUiState> getReferenceFlow() {
        return this.referenceFlow;
    }

    public final StateFlow<TransferIsaTotalValueUiState> getTotalValueFlow() {
        return this.totalValueFlow;
    }

    public final StateFlow<TransferIsaTransferTypeUiState> getTransferTypeFlow() {
        return this.transferTypeFlow;
    }

    public final StateFlow<TransferIsaYtdContributionUiState> getYtdContributionFlow() {
        return this.ytdContributionFlow;
    }

    public final StateFlow<TransferIsaPreviousYearContributionUiState> getPreviousYearContributionFlow() {
        return this.previousYearContributionFlow;
    }

    public final StateFlow<TransferIsaRecapUiState> getRecapFlow() {
        return this.recapFlow;
    }

    public final StateFlow<TransferIsaSignatureUiState> getSignatureFlow() {
        return this.signatureFlow;
    }

    public final Flow<Unit> getTransferCompletedFlow() {
        return this.transferCompletedFlow;
    }

    public final StateFlow<LiveDataResult<TransferIsaSignedDocumentUiState>> getSignedDocumentFlow() {
        return this.signedDocumentFlow;
    }

    public final StateFlow<TransferIsaConfirmationUiState> getConfirmationFlow() {
        return this.confirmationFlow;
    }

    public final void fetchPortfolios() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferIsaViewModel$fetchPortfolios$1(this, null), 3, null);
    }

    public final void onPortfolioSelected(String portfolioId, String portfolioName) {
        LiveDataResult<TransferIsaSelectPortfolioUiState> value;
        LiveDataResult.Success success;
        Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
        Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
        this.savedStateHandle.set("PARAM_PORTFOLIO_ID", portfolioId);
        this.savedStateHandle.set(PARAM_PORTFOLIO_NAME, portfolioName);
        MutableStateFlow<LiveDataResult<TransferIsaSelectPortfolioUiState>> mutableStateFlow = this._selectPortfolioFlow;
        do {
            value = mutableStateFlow.getValue();
            success = value;
            if (success instanceof LiveDataResult.Success) {
                LiveDataResult.Success success2 = (LiveDataResult.Success) success;
                TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState = (TransferIsaSelectPortfolioUiState) success2.getData();
                List<TransferIsaSelectPortfolioUiState.Portfolio> portfolios = ((TransferIsaSelectPortfolioUiState) success2.getData()).getPortfolios();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(portfolios, 10));
                for (TransferIsaSelectPortfolioUiState.Portfolio portfolio : portfolios) {
                    arrayList.add(TransferIsaSelectPortfolioUiState.Portfolio.copy$default(portfolio, null, null, Intrinsics.areEqual(portfolio.getId(), portfolioId), 3, null));
                }
                success = new LiveDataResult.Success(TransferIsaSelectPortfolioUiState.copy$default(transferIsaSelectPortfolioUiState, null, null, null, null, arrayList, 15, null));
            }
        } while (!mutableStateFlow.compareAndSet(value, success));
    }

    public final void fetchProviders() {
        TransferIsaProviderPickerUiState value;
        MutableStateFlow<TransferIsaProviderPickerUiState> mutableStateFlow = this._providerPickerFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaProviderPickerUiState.copy$default(value, null, null, null, null, null, new Pager(INSTANCE.getPagingConfig(), 0, new Function0() { // from class: com.moneyfarm.sections.transferisa.TransferIsaViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagingSource fetchProviders$lambda$7$lambda$6;
                fetchProviders$lambda$7$lambda$6 = TransferIsaViewModel.fetchProviders$lambda$7$lambda$6(TransferIsaViewModel.this);
                return fetchProviders$lambda$7$lambda$6;
            }
        }).getFlow(), 31, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource fetchProviders$lambda$7$lambda$6(TransferIsaViewModel transferIsaViewModel) {
        return new Paging(transferIsaViewModel.providerPickerFlow.getValue().getQueryValue(), transferIsaViewModel.transferIsaRepository);
    }

    public final void onProvidersPickerQueryChanged(String query) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(query, "query");
        boolean z = this.providerPickerFlow.getValue().getQueryValue().length() >= 3 || query.length() >= 3;
        MutableStateFlow<TransferIsaProviderPickerUiState> mutableStateFlow = this._providerPickerFlow;
        while (true) {
            TransferIsaProviderPickerUiState value = mutableStateFlow.getValue();
            String str = query;
            if (mutableStateFlow.compareAndSet(value, TransferIsaProviderPickerUiState.copy$default(value, null, str, null, null, null, null, 61, null))) {
                break;
            } else {
                query = str;
            }
        }
        if (z) {
            Job job = this.fetchJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferIsaViewModel$onProvidersPickerQueryChanged$2(this, null), 3, null);
            this.fetchJob = launch$default;
        }
    }

    public final void onProviderSelected(ProviderEntity provider) {
        TransferIsaSelectProviderUiState value;
        TransferIsaSelectProviderUiState transferIsaSelectProviderUiState;
        String selectProviderPickerPlaceholder;
        this.savedStateHandle.set(PARAM_PROVIDER, provider);
        MutableStateFlow<TransferIsaSelectProviderUiState> mutableStateFlow = this._selectProviderFlow;
        do {
            value = mutableStateFlow.getValue();
            transferIsaSelectProviderUiState = value;
            if (provider == null || (selectProviderPickerPlaceholder = provider.getName()) == null) {
                selectProviderPickerPlaceholder = getSelectProviderPickerPlaceholder();
            }
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaSelectProviderUiState.copy$default(transferIsaSelectProviderUiState, null, selectProviderPickerPlaceholder, null, null, provider != null, 13, null)));
    }

    public final void onReferenceValue(String referenceValue) {
        TransferIsaReferenceUiState value;
        String str;
        this.savedStateHandle.set(PARAM_REFERENCE, referenceValue);
        MutableStateFlow<TransferIsaReferenceUiState> mutableStateFlow = this._referenceFlow;
        do {
            value = mutableStateFlow.getValue();
            str = referenceValue;
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaReferenceUiState.copy$default(value, null, referenceValue == null ? "" : referenceValue, null, !(str == null || StringsKt.isBlank(str)), 5, null)));
    }

    public final void onTotalValue(BigDecimal totalValue) {
        TransferIsaTotalValueUiState value;
        TransferIsaTotalValueUiState transferIsaTotalValueUiState;
        BigDecimal bigDecimal;
        this.savedStateHandle.set(PARAM_TOTAL_VALUE, totalValue);
        MutableStateFlow<TransferIsaTotalValueUiState> mutableStateFlow = this._totalValueFlow;
        do {
            value = mutableStateFlow.getValue();
            transferIsaTotalValueUiState = value;
            bigDecimal = totalValue == null ? BigDecimal.ZERO : totalValue;
            Intrinsics.checkNotNull(bigDecimal);
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaTotalValueUiState.copy$default(transferIsaTotalValueUiState, null, bigDecimal, null, false, null, totalValue != null, 29, null)));
    }

    public final void onTransferFull(boolean transferFull) {
        TransferIsaTotalValueUiState value;
        TransferIsaYtdContributionUiState value2;
        TransferIsaYtdContributionUiState transferIsaYtdContributionUiState;
        String ytdContributionAlertPartial;
        this.savedStateHandle.set(PARAM_TRANSFER_FULL, Boolean.valueOf(transferFull));
        MutableStateFlow<TransferIsaTotalValueUiState> mutableStateFlow = this._totalValueFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaTotalValueUiState.copy$default(value, null, null, null, transferFull, null, false, 55, null)));
        MutableStateFlow<TransferIsaYtdContributionUiState> mutableStateFlow2 = this._ytdContributionFlow;
        do {
            value2 = mutableStateFlow2.getValue();
            transferIsaYtdContributionUiState = value2;
            ytdContributionAlertPartial = getYtdContributionAlertPartial();
            if (transferFull) {
                ytdContributionAlertPartial = null;
            }
        } while (!mutableStateFlow2.compareAndSet(value2, TransferIsaYtdContributionUiState.copy$default(transferIsaYtdContributionUiState, null, null, null, null, null, ytdContributionAlertPartial, null, false, null, false, 991, null)));
    }

    public final void onTransferType(TransferIsaSourceEntity.AccountDetails.Type transferType) {
        TransferIsaTransferTypeUiState value;
        Intrinsics.checkNotNullParameter(transferType, "transferType");
        this.savedStateHandle.set(PARAM_TRANSFER_TYPE, transferType);
        MutableStateFlow<TransferIsaTransferTypeUiState> mutableStateFlow = this._transferTypeFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaTransferTypeUiState.copy$default(value, null, null, transferTypes(), 3, null)));
    }

    public final void onYtdContribution(BigDecimal contributionValue) {
        TransferIsaYtdContributionUiState value;
        TransferIsaYtdContributionUiState transferIsaYtdContributionUiState;
        BigDecimal bigDecimal;
        this.savedStateHandle.set(PARAM_YTD_CONTRIBUTION, contributionValue);
        MutableStateFlow<TransferIsaYtdContributionUiState> mutableStateFlow = this._ytdContributionFlow;
        do {
            value = mutableStateFlow.getValue();
            transferIsaYtdContributionUiState = value;
            bigDecimal = contributionValue == null ? BigDecimal.ZERO : contributionValue;
            Intrinsics.checkNotNull(bigDecimal);
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaYtdContributionUiState.copy$default(transferIsaYtdContributionUiState, null, null, null, null, null, null, bigDecimal, contributionValue != null && contributionValue.compareTo(MAX_YTD_CONTRIBUTION) > 0, null, contributionValue != null && contributionValue.compareTo(MAX_YTD_CONTRIBUTION) <= 0, 319, null)));
    }

    public final void onPreviousYearContributionType(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type contributionType) {
        TransferIsaPreviousYearContributionUiState value;
        Intrinsics.checkNotNullParameter(contributionType, "contributionType");
        this.savedStateHandle.set(PARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE, contributionType);
        MutableStateFlow<TransferIsaPreviousYearContributionUiState> mutableStateFlow = this._previousYearContributionFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaPreviousYearContributionUiState.copy$default(value, null, null, null, previousYearCtaEnabled(), previousYearContributionTypes(), null, null, 103, null)));
    }

    public final void onPreviousYearContribution(BigDecimal contributionValue) {
        TransferIsaPreviousYearContributionUiState value;
        TransferIsaPreviousYearContributionUiState transferIsaPreviousYearContributionUiState;
        boolean previousYearCtaEnabled;
        BigDecimal bigDecimal;
        this.savedStateHandle.set(PARAM_PREVIOUS_YEAR_CONTRIBUTION, contributionValue);
        MutableStateFlow<TransferIsaPreviousYearContributionUiState> mutableStateFlow = this._previousYearContributionFlow;
        do {
            value = mutableStateFlow.getValue();
            transferIsaPreviousYearContributionUiState = value;
            previousYearCtaEnabled = previousYearCtaEnabled();
            BigDecimal previousYearContribution = getPreviousYearContribution();
            if (previousYearContribution == null) {
                previousYearContribution = BigDecimal.ZERO;
            }
            bigDecimal = previousYearContribution;
            Intrinsics.checkNotNull(bigDecimal);
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaPreviousYearContributionUiState.copy$default(transferIsaPreviousYearContributionUiState, null, null, null, previousYearCtaEnabled, null, bigDecimal, getPreviousYearContributionInputFooter(), 23, null)));
    }

    public final void fetchSignature() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferIsaViewModel$fetchSignature$1(this, null), 3, null);
    }

    public final void onSign() {
        TransferIsaSignatureUiState value;
        MutableStateFlow<TransferIsaSignatureUiState> mutableStateFlow = this._signatureFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaSignatureUiState.copy$default(value, getSignatureHeadingTitle(), getSignatureHeadingSubtitle(), getSignatureDescription(), new TransferIsaSignatureUiState.AlertData(null, getSignatureAlertInfoMessage(), AlertStyle.Info.INSTANCE), new TransferIsaSignatureUiState.InternalState.AddSignature("", false, HugeIcons.INSTANCE.getIcon("square-lock-01"), getSignatureFooter(), getSignatureSignCtaContinueLabel(), false, null), false, false, 96, null)));
    }

    public final void onSignatureChanged(String signature, boolean signatureTooSmall) {
        TransferIsaSignatureUiState.AlertData alertData;
        String signature2 = signature;
        Intrinsics.checkNotNullParameter(signature2, "signature");
        MutableStateFlow<TransferIsaSignatureUiState> mutableStateFlow = this._signatureFlow;
        while (true) {
            TransferIsaSignatureUiState value = mutableStateFlow.getValue();
            TransferIsaSignatureUiState transferIsaSignatureUiState = value;
            if (signatureTooSmall) {
                alertData = new TransferIsaSignatureUiState.AlertData(getSignatureAlertErrorTooSmallTitle(), getSignatureAlertErrorTooSmallMessage(), AlertStyle.Warning.INSTANCE);
            } else {
                alertData = new TransferIsaSignatureUiState.AlertData(null, getSignatureAlertInfoMessage(), AlertStyle.Info.INSTANCE);
            }
            if (mutableStateFlow.compareAndSet(value, TransferIsaSignatureUiState.copy$default(transferIsaSignatureUiState, null, null, null, alertData, new TransferIsaSignatureUiState.InternalState.AddSignature(signature2, signatureTooSmall, HugeIcons.INSTANCE.getIcon("square-lock-01"), getSignatureFooter(), getSignatureSignCtaContinueLabel(), !signatureTooSmall && signature2.length() > 0, signature2.length() == 0 ? null : getSignatureSignCtaClearLabel()), false, false, 103, null))) {
                return;
            } else {
                signature2 = signature;
            }
        }
    }

    public final void onPostSignature() {
        String signature;
        TransferIsaSignatureUiState.InternalState internalState = this.signatureFlow.getValue().getInternalState();
        TransferIsaSignatureUiState.InternalState.AddSignature addSignature = internalState instanceof TransferIsaSignatureUiState.InternalState.AddSignature ? (TransferIsaSignatureUiState.InternalState.AddSignature) internalState : null;
        if (addSignature == null || (signature = addSignature.getSignature()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferIsaViewModel$onPostSignature$1(this, signature, null), 3, null);
    }

    public final void onPostTransfer() {
        UserSignatureEntity signature;
        TransferIsaSourceEntity.AccountDetails.Type transferType;
        TransferIsaSignatureUiState.InternalState internalState = this.signatureFlow.getValue().getInternalState();
        TransferIsaSignatureUiState.InternalState.AlreadySigned alreadySigned = internalState instanceof TransferIsaSignatureUiState.InternalState.AlreadySigned ? (TransferIsaSignatureUiState.InternalState.AlreadySigned) internalState : null;
        if (alreadySigned == null || (signature = alreadySigned.getSignature()) == null || (transferType = getTransferType()) == null) {
            return;
        }
        if (!isFullTransferSelected()) {
            TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type previousYearContributionType = getPreviousYearContributionType();
            r2 = CollectionsKt.contains(SetsKt.setOf((Object[]) new TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type[]{TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total, TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial}), previousYearContributionType) ? previousYearContributionType : null;
            if (r2 == null) {
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferIsaViewModel$onPostTransfer$1(this, signature, transferType, r2, null), 3, null);
    }

    public final void fetchDocument(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String documentKey = getDocumentKey();
        if (documentKey == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferIsaViewModel$fetchDocument$1(this, documentKey, context, null), 3, null);
    }

    public final void onDownloadDocument(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String documentKey = getDocumentKey();
        if (documentKey == null) {
            return;
        }
        CommonUtils.INSTANCE.download(context, "https://api.moneyfarm.com/v0/documents/" + documentKey + "/file", documentFilename(documentKey, "pdf"));
    }

    public final void onTrackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.trackers.trackEvent(event);
    }

    private final List<TransferIsaTransferTypeUiState.Type> transferTypes() {
        TransferIsaTransferTypeUiState.Type[] typeArr = new TransferIsaTransferTypeUiState.Type[2];
        typeArr[0] = new TransferIsaTransferTypeUiState.Type(TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares, getTransferTypeStocksAndShares(), getTransferType() == TransferIsaSourceEntity.AccountDetails.Type.StocksAndShares);
        typeArr[1] = new TransferIsaTransferTypeUiState.Type(TransferIsaSourceEntity.AccountDetails.Type.Cash, getTransferTypeCash(), getTransferType() == TransferIsaSourceEntity.AccountDetails.Type.Cash);
        return CollectionsKt.listOf((Object[]) typeArr);
    }

    private final boolean previousYearCtaEnabled() {
        return getPreviousYearContributionType() == TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total || getPreviousYearContribution() != null;
    }

    private final List<TransferIsaPreviousYearContributionUiState.Entry> previousYearContributionTypes() {
        TransferIsaPreviousYearContributionUiState.Entry[] entryArr = new TransferIsaPreviousYearContributionUiState.Entry[2];
        entryArr[0] = new TransferIsaPreviousYearContributionUiState.Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total, getPreviousYearContributionTransferFull(), getPreviousYearContributionType() == TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total, false);
        entryArr[1] = new TransferIsaPreviousYearContributionUiState.Entry(TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial, getPreviousYearContributionTransferPart(), getPreviousYearContributionType() == TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial, true);
        return CollectionsKt.listOf((Object[]) entryArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TransferIsaRecapUiState.Entry> recapEntries() {
        String recapProviderNotListed;
        List createListBuilder = CollectionsKt.createListBuilder();
        String recapProviderLabel = getRecapProviderLabel();
        ProviderEntity provider = getProvider();
        if (provider == null || (recapProviderNotListed = provider.getName()) == null) {
            recapProviderNotListed = getRecapProviderNotListed();
        }
        createListBuilder.add(new TransferIsaRecapUiState.Entry(recapProviderLabel, recapProviderNotListed));
        String reference = getReference();
        if (reference != null) {
            createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapReferenceLabel(), reference));
        }
        BigDecimal totalValue = getTotalValue();
        if (totalValue != null) {
            createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapTotalValueLabel(), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, totalValue, false, null, 6, null)));
        }
        BigDecimal ytdContribution = getYtdContribution();
        if (ytdContribution != null) {
            createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapYtdContributionLabel(), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, ytdContribution, false, null, 6, null)));
        }
        BigDecimal previousYearContribution = getPreviousYearContribution();
        if (previousYearContribution != null) {
            if (isFullTransferSelected() || getPreviousYearContributionType() == TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Total) {
                previousYearContribution = null;
            }
            BigDecimal bigDecimal = previousYearContribution;
            if (bigDecimal != null) {
                createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapPreviousYearContributionLabel(), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, bigDecimal, false, null, 6, null)));
            }
        }
        if (!isFullTransferSelected() && getPreviousYearContributionType() == TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial) {
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            BigDecimal previousYearContribution2 = getPreviousYearContribution();
            if (previousYearContribution2 == null) {
                previousYearContribution2 = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(previousYearContribution2);
            BigDecimal ytdContribution2 = getYtdContribution();
            if (ytdContribution2 == null) {
                ytdContribution2 = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(ytdContribution2);
            BigDecimal add = previousYearContribution2.add(ytdContribution2);
            Intrinsics.checkNotNullExpressionValue(add, "add(...)");
            createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapTotalTransfer(), MfStringUtils.formatAmount$default(mfStringUtils, add, false, null, 6, null)));
        }
        String transferTypeLabel = transferTypeLabel(getTransferType());
        if (transferTypeLabel != null) {
            createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapTransferTypeLabel(), transferTypeLabel));
        }
        String portfolioName = getPortfolioName();
        if (portfolioName != null) {
            createListBuilder.add(new TransferIsaRecapUiState.Entry(getRecapPortfolioDestinationLabel(), portfolioName));
        }
        return CollectionsKt.build(createListBuilder);
    }

    private final String transferTypeLabel(TransferIsaSourceEntity.AccountDetails.Type type) {
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return getTransferTypeStocksAndShares();
        }
        if (i != 2) {
            return null;
        }
        return getTransferTypeCash();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String documentFilename(String documentKey, String extension) {
        return "isaTransfer_" + documentKey + FileUtils.HIDDEN_PREFIX + extension;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TransferIsaViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0002\u0010\rJ(\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/transferisa/TransferIsaViewModel$Paging;", "Landroidx/paging/PagingSource;", "", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "searchQuery", "", "transferIsaRepository", "Lcom/moneyfarm/domain/repository/TransferIsaRepository;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/repository/TransferIsaRepository;)V", "getRefreshKey", "state", "Landroidx/paging/PagingState;", "(Landroidx/paging/PagingState;)Ljava/lang/Integer;", "load", "Landroidx/paging/PagingSource$LoadResult;", Message.JsonKeys.PARAMS, "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/PagingSource$LoadParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Paging extends PagingSource<Integer, ProviderEntity> {
        private final String searchQuery;
        private final TransferIsaRepository transferIsaRepository;

        public Paging(String searchQuery, TransferIsaRepository transferIsaRepository) {
            Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
            Intrinsics.checkNotNullParameter(transferIsaRepository, "transferIsaRepository");
            this.searchQuery = searchQuery;
            this.transferIsaRepository = transferIsaRepository;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.paging.PagingSource
        /* renamed from: getRefreshKey */
        public Integer getRefreshKey2(PagingState<Integer, ProviderEntity> state) {
            Integer nextKey;
            int intValue;
            Integer prevKey;
            Intrinsics.checkNotNullParameter(state, "state");
            Integer anchorPosition = state.getAnchorPosition();
            if (anchorPosition != null) {
                PagingSource.LoadResult.Page<Integer, ProviderEntity> closestPageToPosition = state.closestPageToPosition(anchorPosition.intValue());
                if (closestPageToPosition != null && (prevKey = closestPageToPosition.getPrevKey()) != null) {
                    intValue = prevKey.intValue() + 1;
                } else if (closestPageToPosition != null && (nextKey = closestPageToPosition.getNextKey()) != null) {
                    intValue = nextKey.intValue() - 1;
                }
                return Integer.valueOf(intValue);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // androidx.paging.PagingSource
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object load(PagingSource.LoadParams<Integer> loadParams, Continuation<? super PagingSource.LoadResult<Integer, ProviderEntity>> continuation) {
            TransferIsaViewModel$Paging$load$1 transferIsaViewModel$Paging$load$1;
            int i;
            int i2;
            Either either;
            if (continuation instanceof TransferIsaViewModel$Paging$load$1) {
                transferIsaViewModel$Paging$load$1 = (TransferIsaViewModel$Paging$load$1) continuation;
                if ((transferIsaViewModel$Paging$load$1.label & Integer.MIN_VALUE) != 0) {
                    transferIsaViewModel$Paging$load$1.label -= Integer.MIN_VALUE;
                    Object obj = transferIsaViewModel$Paging$load$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = transferIsaViewModel$Paging$load$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        Integer key = loadParams.getKey();
                        int intValue = key != null ? key.intValue() : 0;
                        TransferIsaRepository transferIsaRepository = this.transferIsaRepository;
                        Integer boxInt = Boxing.boxInt(intValue);
                        Integer boxInt2 = Boxing.boxInt(loadParams.getLoadSize());
                        String str = this.searchQuery;
                        transferIsaViewModel$Paging$load$1.L$0 = SpillingKt.nullOutSpilledVariable(loadParams);
                        transferIsaViewModel$Paging$load$1.I$0 = intValue;
                        transferIsaViewModel$Paging$load$1.label = 1;
                        Object providers = transferIsaRepository.getProviders(boxInt, boxInt2, str, transferIsaViewModel$Paging$load$1);
                        if (providers == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        int i3 = intValue;
                        obj = providers;
                        i2 = i3;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i2 = transferIsaViewModel$Paging$load$1.I$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    either = (Either) obj;
                    if (!(either instanceof Either.Right)) {
                        PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getValue();
                        return new PagingSource.LoadResult.Page(paginateEntity.getItems(), null, paginateEntity.getItems().isEmpty() ? null : Boxing.boxInt(i2 + 1));
                    }
                    if (either instanceof Either.Left) {
                        return new PagingSource.LoadResult.Error(((MfErrorEntity) ((Either.Left) either).getValue()).getCause());
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
            transferIsaViewModel$Paging$load$1 = new TransferIsaViewModel$Paging$load$1(this, continuation);
            Object obj2 = transferIsaViewModel$Paging$load$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = transferIsaViewModel$Paging$load$1.label;
            if (i != 0) {
            }
            either = (Either) obj2;
            if (!(either instanceof Either.Right)) {
            }
        }
    }

    /* compiled from: TransferIsaViewModel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0003R\u0016\u0010\u0015\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0016\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00058\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0003R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u00020!8\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\"\u0010\u0003R\u0014\u0010#\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/transferisa/TransferIsaViewModel$Companion;", "", "<init>", "()V", TransferIsaViewModel.PARAM_PORTFOLIO_NAME, "", "getPARAM_PORTFOLIO_NAME$annotations", TransferIsaViewModel.PARAM_PROVIDER, "getPARAM_PROVIDER$annotations", TransferIsaViewModel.PARAM_REFERENCE, "getPARAM_REFERENCE$annotations", TransferIsaViewModel.PARAM_TOTAL_VALUE, "getPARAM_TOTAL_VALUE$annotations", TransferIsaViewModel.PARAM_TRANSFER_FULL, "getPARAM_TRANSFER_FULL$annotations", TransferIsaViewModel.PARAM_TRANSFER_TYPE, "getPARAM_TRANSFER_TYPE$annotations", TransferIsaViewModel.PARAM_YTD_CONTRIBUTION, "getPARAM_YTD_CONTRIBUTION$annotations", TransferIsaViewModel.PARAM_PREVIOUS_YEAR_CONTRIBUTION, "getPARAM_PREVIOUS_YEAR_CONTRIBUTION$annotations", TransferIsaViewModel.PARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE, "getPARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE$annotations", TransferIsaViewModel.PARAM_DOCUMENT_ID, "getPARAM_DOCUMENT_ID$annotations", "PROVIDERS_QUERY_MIN_LENGTH", "", "MAX_YTD_CONTRIBUTION", "Ljava/math/BigDecimal;", "getMAX_YTD_CONTRIBUTION$annotations", "getMAX_YTD_CONTRIBUTION", "()Ljava/math/BigDecimal;", "FETCH_PROVIDERS_DEBOUNCE_DELAY", "", "getFETCH_PROVIDERS_DEBOUNCE_DELAY$annotations", "pagingConfig", "Landroidx/paging/PagingConfig;", "getPagingConfig", "()Landroidx/paging/PagingConfig;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getFETCH_PROVIDERS_DEBOUNCE_DELAY$annotations() {
        }

        public static /* synthetic */ void getMAX_YTD_CONTRIBUTION$annotations() {
        }

        public static /* synthetic */ void getPARAM_DOCUMENT_ID$annotations() {
        }

        public static /* synthetic */ void getPARAM_PORTFOLIO_NAME$annotations() {
        }

        public static /* synthetic */ void getPARAM_PREVIOUS_YEAR_CONTRIBUTION$annotations() {
        }

        public static /* synthetic */ void getPARAM_PREVIOUS_YEAR_CONTRIBUTION_TYPE$annotations() {
        }

        public static /* synthetic */ void getPARAM_PROVIDER$annotations() {
        }

        public static /* synthetic */ void getPARAM_REFERENCE$annotations() {
        }

        public static /* synthetic */ void getPARAM_TOTAL_VALUE$annotations() {
        }

        public static /* synthetic */ void getPARAM_TRANSFER_FULL$annotations() {
        }

        public static /* synthetic */ void getPARAM_TRANSFER_TYPE$annotations() {
        }

        public static /* synthetic */ void getPARAM_YTD_CONTRIBUTION$annotations() {
        }

        private Companion() {
        }

        public final BigDecimal getMAX_YTD_CONTRIBUTION() {
            return TransferIsaViewModel.MAX_YTD_CONTRIBUTION;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PagingConfig getPagingConfig() {
            return new PagingConfig(20, 5, false, 20, 0, 0, 52, null);
        }
    }

    static {
        BigDecimal valueOf = BigDecimal.valueOf(20000.0d);
        Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
        MAX_YTD_CONTRIBUTION = valueOf;
    }
}

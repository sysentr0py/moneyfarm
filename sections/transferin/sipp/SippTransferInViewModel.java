package com.moneyfarm.sections.transferin.sipp;

import android.net.Uri;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.interactors.common.DownloadFileUseCase;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.ds.composables.BottomSheetStyle;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.pension.add.screens.ReviewScreenKt;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.ui.common.ComposeBottomSheetCollector;
import io.sentry.SentryLockReason;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: SippTransferInViewModel.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u000512345B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010$\u001a\u00020\u001dH\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010)\u001a\u00020\u001dH\u0016J\b\u0010*\u001a\u00020\u001dH\u0007J\u0018\u0010+\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010,\u001a\u00020'H\u0016J\u0018\u0010-\u001a\u00020\u001d*\u00060.j\u0002`/2\u0006\u00100\u001a\u00020'H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00110\nX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00110\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR \u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00120\u00110\nX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00120\u00110\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\r8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000fR\u001c\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00110\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00110\r8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000f¨\u00066"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel;", "Lcom/moneyfarm/MfViewModel;", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInDelegate;", "sippRepository", "Lcom/moneyfarm/domain/repository/SippRepository;", "downloadFileUseCase", "Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;", "<init>", "(Lcom/moneyfarm/domain/repository/SippRepository;Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;)V", "mPlaceHolderLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/ds/composables/EmptyStateData;", "placeHolderLiveData", "Landroidx/lifecycle/LiveData;", "getPlaceHolderLiveData", "()Landroidx/lifecycle/LiveData;", "mSippTransfersLiveData", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "sippTransfersLiveData", "getSippTransfersLiveData", "mSubmittedTransfersLiveEvent", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferSubmittedItemUI;", "submittedTransfersLiveEvent", "getSubmittedTransfersLiveEvent", "mCheckStoragePermissionLiveData", "Lcom/hadilq/liveevent/LiveEvent;", "Lkotlin/Function0;", "", "checkStoragePermissionLiveData", "getCheckStoragePermissionLiveData", "mOpenPdfUriLiveEvent", "Landroid/net/Uri;", "openPdfUriLiveEvent", "getOpenPdfUriLiveEvent", "getSippTransfersDraft", "showSippTransferDeletingConfirm", "id", "", "cancelSippTransfer", "submitSippTransfers", "onAddSIPPTransfer", "downloadTransferInPdf", "pdfUrl", "appendNewLine", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "value", "AbsSippTransferUI", "SippTransferTextUI", "SippTransferItemUI", "SippTransferSubmittedItemUI", "SippTransferAddNewUI", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SippTransferInViewModel extends MfViewModel implements SippTransferInDelegate {
    public static final int $stable = 8;
    private final DownloadFileUseCase downloadFileUseCase;
    private final LiveEvent<Function0<Unit>> mCheckStoragePermissionLiveData;
    private final LiveEvent<LiveDataResult<Uri>> mOpenPdfUriLiveEvent;
    private final MutableLiveData<EmptyStateData> mPlaceHolderLiveData;
    private final MutableLiveData<LiveDataResult<List<AbsSippTransferUI>>> mSippTransfersLiveData;
    private final MutableLiveData<LiveDataResult<List<SippTransferSubmittedItemUI>>> mSubmittedTransfersLiveEvent;
    private final SippRepository sippRepository;

    public SippTransferInViewModel(SippRepository sippRepository, DownloadFileUseCase downloadFileUseCase) {
        Intrinsics.checkNotNullParameter(sippRepository, "sippRepository");
        Intrinsics.checkNotNullParameter(downloadFileUseCase, "downloadFileUseCase");
        this.sippRepository = sippRepository;
        this.downloadFileUseCase = downloadFileUseCase;
        this.mPlaceHolderLiveData = new MutableLiveData<>();
        this.mSippTransfersLiveData = new MutableLiveData<>();
        this.mSubmittedTransfersLiveEvent = new MutableLiveData<>();
        this.mCheckStoragePermissionLiveData = new LiveEvent<>();
        this.mOpenPdfUriLiveEvent = new LiveEvent<>();
    }

    public final LiveData<EmptyStateData> getPlaceHolderLiveData() {
        return this.mPlaceHolderLiveData;
    }

    public final LiveData<LiveDataResult<List<AbsSippTransferUI>>> getSippTransfersLiveData() {
        return this.mSippTransfersLiveData;
    }

    public final LiveData<LiveDataResult<List<SippTransferSubmittedItemUI>>> getSubmittedTransfersLiveEvent() {
        return this.mSubmittedTransfersLiveEvent;
    }

    public final LiveData<Function0<Unit>> getCheckStoragePermissionLiveData() {
        return this.mCheckStoragePermissionLiveData;
    }

    public final LiveData<LiveDataResult<Uri>> getOpenPdfUriLiveEvent() {
        return this.mOpenPdfUriLiveEvent;
    }

    @Override // com.moneyfarm.sections.transferin.sipp.SippTransferInDelegate
    public void getSippTransfersDraft() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippTransferInViewModel$getSippTransfersDraft$1(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showSippTransferDeletingConfirm(final String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BottomSheetStyle bottomSheetStyle = null;
        showComposeBottomSheet(new ComposeBottomSheetCollector.UIContent(bottomSheetStyle, ComposableLambdaKt.composableLambdaInstance(2130641795, true, new Function2() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit showSippTransferDeletingConfirm$lambda$4;
                showSippTransferDeletingConfirm$lambda$4 = SippTransferInViewModel.showSippTransferDeletingConfirm$lambda$4(SippTransferInViewModel.this, id, (Composer) obj, ((Integer) obj2).intValue());
                return showSippTransferDeletingConfirm$lambda$4;
            }
        }), 1, 0 == true ? 1 : 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSippTransferDeletingConfirm$lambda$4(final SippTransferInViewModel sippTransferInViewModel, final String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C138@7589L131,142@7761L80,133@7043L820:SippTransferInViewModel.kt#ssd7d3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2130641795, i, -1, "com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel.showSippTransferDeletingConfirm.<anonymous> (SippTransferInViewModel.kt:133)");
            }
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14646getPensionTransferFindCheckTransferPageReviewDeleteTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14645x320ba59e(), new MfSParam[0]);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14644x14f783ff(), new MfSParam[0]);
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14643xdad72267(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -1152616890, "CC(remember):SippTransferInViewModel.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(sippTransferInViewModel) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit showSippTransferDeletingConfirm$lambda$4$lambda$1$lambda$0;
                        showSippTransferDeletingConfirm$lambda$4$lambda$1$lambda$0 = SippTransferInViewModel.showSippTransferDeletingConfirm$lambda$4$lambda$1$lambda$0(SippTransferInViewModel.this, str);
                        return showSippTransferDeletingConfirm$lambda$4$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1152611437, "CC(remember):SippTransferInViewModel.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(sippTransferInViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit showSippTransferDeletingConfirm$lambda$4$lambda$3$lambda$2;
                        showSippTransferDeletingConfirm$lambda$4$lambda$3$lambda$2 = SippTransferInViewModel.showSippTransferDeletingConfirm$lambda$4$lambda$3$lambda$2(SippTransferInViewModel.this);
                        return showSippTransferDeletingConfirm$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ReviewScreenKt.ConfirmationBottomSheet(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, function0, (Function0) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSippTransferDeletingConfirm$lambda$4$lambda$1$lambda$0(SippTransferInViewModel sippTransferInViewModel, String str) {
        sippTransferInViewModel.cancelSippTransfer(str);
        sippTransferInViewModel.hideComposeBottomSheet();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showSippTransferDeletingConfirm$lambda$4$lambda$3$lambda$2(SippTransferInViewModel sippTransferInViewModel) {
        sippTransferInViewModel.hideComposeBottomSheet();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.transferin.sipp.SippTransferInDelegate
    public void cancelSippTransfer(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippTransferInViewModel$cancelSippTransfer$1(this, id, null), 3, null);
    }

    @Override // com.moneyfarm.sections.transferin.sipp.SippTransferInDelegate
    public void submitSippTransfers() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippTransferInViewModel$submitSippTransfers$1(this, null), 3, null);
    }

    public final void onAddSIPPTransfer() {
        getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToTransferSipp());
    }

    @Override // com.moneyfarm.sections.transferin.sipp.SippTransferInDelegate
    public void downloadTransferInPdf(final String id, final String pdfUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pdfUrl, "pdfUrl");
        this.mCheckStoragePermissionLiveData.postValue(new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit downloadTransferInPdf$lambda$5;
                downloadTransferInPdf$lambda$5 = SippTransferInViewModel.downloadTransferInPdf$lambda$5(SippTransferInViewModel.this, pdfUrl, id);
                return downloadTransferInPdf$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit downloadTransferInPdf$lambda$5(SippTransferInViewModel sippTransferInViewModel, String str, String str2) {
        sippTransferInViewModel.mOpenPdfUriLiveEvent.postValue(new LiveDataResult.Loading(false, null, 3, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(sippTransferInViewModel), null, null, new SippTransferInViewModel$downloadTransferInPdf$1$1(sippTransferInViewModel, str, str2, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void appendNewLine(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append(StringUtils.LF);
        }
        sb.append(str);
    }

    /* compiled from: SippTransferInViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class AbsSippTransferUI {
        public static final int $stable = 0;
        private final String id;

        public AbsSippTransferUI(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }

    /* compiled from: SippTransferInViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferTextUI;", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "title", "", "markdown", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SippTransferTextUI extends AbsSippTransferUI {
        public static final int $stable = 0;
        private final String markdown;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SippTransferTextUI(String title, String markdown) {
            super("header-text");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            this.title = title;
            this.markdown = markdown;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: SippTransferInViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferItemUI;", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "id", "", TransferOnlyRoute.ARG_PROVIDER_NAME, SentryLockReason.JsonKeys.ADDRESS, TypedValues.Custom.S_REFERENCE, "transferredValue", "cta", "Lcom/moneyfarm/MfViewModel$ButtonCtaUI;", "warningText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/MfViewModel$ButtonCtaUI;Ljava/lang/String;)V", "getProviderName", "()Ljava/lang/String;", "getAddress", "getReference", "getTransferredValue", "getCta", "()Lcom/moneyfarm/MfViewModel$ButtonCtaUI;", "getWarningText", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SippTransferItemUI extends AbsSippTransferUI {
        public static final int $stable = 8;
        private final String address;
        private final MfViewModel.ButtonCtaUI cta;
        private final String providerName;
        private final String reference;
        private final String transferredValue;
        private final String warningText;

        public /* synthetic */ SippTransferItemUI(String str, String str2, String str3, String str4, String str5, MfViewModel.ButtonCtaUI buttonCtaUI, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, str5, buttonCtaUI, (i & 64) != 0 ? null : str6);
        }

        public final String getAddress() {
            return this.address;
        }

        public final MfViewModel.ButtonCtaUI getCta() {
            return this.cta;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final String getReference() {
            return this.reference;
        }

        public final String getTransferredValue() {
            return this.transferredValue;
        }

        public final String getWarningText() {
            return this.warningText;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SippTransferItemUI(String id, String providerName, String address, String reference, String transferredValue, MfViewModel.ButtonCtaUI cta, String str) {
            super(id);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(reference, "reference");
            Intrinsics.checkNotNullParameter(transferredValue, "transferredValue");
            Intrinsics.checkNotNullParameter(cta, "cta");
            this.providerName = providerName;
            this.address = address;
            this.reference = reference;
            this.transferredValue = transferredValue;
            this.cta = cta;
            this.warningText = str;
        }
    }

    /* compiled from: SippTransferInViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferSubmittedItemUI;", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "id", "", TransferOnlyRoute.ARG_PROVIDER_NAME, "sippDocumentLink", "onClickEvent", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getProviderName", "()Ljava/lang/String;", "getSippDocumentLink", "getOnClickEvent", "()Lkotlin/jvm/functions/Function0;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SippTransferSubmittedItemUI extends AbsSippTransferUI {
        public static final int $stable = 0;
        private final Function0<Unit> onClickEvent;
        private final String providerName;
        private final String sippDocumentLink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SippTransferSubmittedItemUI(String id, String providerName, String str, Function0<Unit> function0) {
            super(id);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            this.providerName = providerName;
            this.sippDocumentLink = str;
            this.onClickEvent = function0;
        }

        public final Function0<Unit> getOnClickEvent() {
            return this.onClickEvent;
        }

        public final String getProviderName() {
            return this.providerName;
        }

        public final String getSippDocumentLink() {
            return this.sippDocumentLink;
        }
    }

    /* compiled from: SippTransferInViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$SippTransferAddNewUI;", "Lcom/moneyfarm/sections/transferin/sipp/SippTransferInViewModel$AbsSippTransferUI;", "label", "", "callback", "Landroid/view/View$OnClickListener;", "<init>", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "getLabel", "()Ljava/lang/String;", "getCallback", "()Landroid/view/View$OnClickListener;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class SippTransferAddNewUI extends AbsSippTransferUI {
        public static final int $stable = 8;
        private final View.OnClickListener callback;
        private final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SippTransferAddNewUI(String label, View.OnClickListener callback) {
            super("add-button");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.label = label;
            this.callback = callback;
        }

        public final View.OnClickListener getCallback() {
            return this.callback;
        }

        public final String getLabel() {
            return this.label;
        }
    }
}

package com.moneyfarm.core.interactors.common;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.interactors.AbsUseCase;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* compiled from: DownloadFileUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase;", "Lcom/moneyfarm/core/interactors/AbsUseCase;", "Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase$Input;", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/content/Context;Lcom/moneyfarm/core/Datamanager;)V", "execute", "input", "(Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Input", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DownloadFileUseCase extends AbsUseCase<Input, Uri> {
    public static final int $stable = 8;
    private final Context context;
    private final Datamanager dataManager;

    public DownloadFileUseCase(Context context, Datamanager dataManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        this.context = context;
        this.dataManager = dataManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    @Override // com.moneyfarm.core.interactors.AbsUseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object execute(Input input, Continuation<? super Uri> continuation) {
        DownloadFileUseCase$execute$1 downloadFileUseCase$execute$1;
        int i;
        File file;
        ResponseBody responseBody;
        if (continuation instanceof DownloadFileUseCase$execute$1) {
            downloadFileUseCase$execute$1 = (DownloadFileUseCase$execute$1) continuation;
            if ((downloadFileUseCase$execute$1.label & Integer.MIN_VALUE) != 0) {
                downloadFileUseCase$execute$1.label -= Integer.MIN_VALUE;
                DownloadFileUseCase$execute$1 downloadFileUseCase$execute$12 = downloadFileUseCase$execute$1;
                Object obj = downloadFileUseCase$execute$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = downloadFileUseCase$execute$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!PermissionUtils.INSTANCE.canWriteExternalStorage(this.context)) {
                        return null;
                    }
                    File publicDownloadsDirFile = CommonUtils.INSTANCE.getPublicDownloadsDirFile(this.context, input.getFileName());
                    Datamanager datamanager = this.dataManager;
                    String url = input.getUrl();
                    downloadFileUseCase$execute$12.L$0 = SpillingKt.nullOutSpilledVariable(input);
                    downloadFileUseCase$execute$12.L$1 = publicDownloadsDirFile;
                    downloadFileUseCase$execute$12.label = 1;
                    Object genericGET$default = Datamanager.genericGET$default(datamanager, (Activity) null, (Map) null, url, downloadFileUseCase$execute$12, 2, (Object) null);
                    if (genericGET$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = genericGET$default;
                    file = publicDownloadsDirFile;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    file = (File) downloadFileUseCase$execute$12.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                responseBody = (ResponseBody) obj;
                if (responseBody != null) {
                    CommonUtils.INSTANCE.writeFile(file, responseBody.byteStream());
                    if (file.exists()) {
                        return isNotAttached.getFileProviderUri(this.context, file);
                    }
                }
                return null;
            }
        }
        downloadFileUseCase$execute$1 = new DownloadFileUseCase$execute$1(this, continuation);
        DownloadFileUseCase$execute$1 downloadFileUseCase$execute$122 = downloadFileUseCase$execute$1;
        Object obj2 = downloadFileUseCase$execute$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = downloadFileUseCase$execute$122.label;
        if (i != 0) {
        }
        responseBody = (ResponseBody) obj2;
        if (responseBody != null) {
        }
        return null;
    }

    /* compiled from: DownloadFileUseCase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/core/interactors/common/DownloadFileUseCase$Input;", "", "url", "", "fileName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getFileName", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Input {
        public static final int $stable = 0;
        private final String fileName;
        private final String url;

        public static /* synthetic */ Input copy$default(Input input, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = input.url;
            }
            if ((i & 2) != 0) {
                str2 = input.fileName;
            }
            return input.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        public final Input copy(String url, String fileName) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return new Input(url, fileName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.areEqual(this.url, input.url) && Intrinsics.areEqual(this.fileName, input.fileName);
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.fileName.hashCode();
        }

        public String toString() {
            return "Input(url=" + this.url + ", fileName=" + this.fileName + ")";
        }

        public Input(String url, String fileName) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.url = url;
            this.fileName = fileName;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getUrl() {
            return this.url;
        }
    }
}
